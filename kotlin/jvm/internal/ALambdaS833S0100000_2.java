package kotlin.jvm.internal;

import X.AnonymousClass0253;
import X.C04A0;
import X.C04IU;
import X.C04IW;
import X.C04J2;
import X.C04MP;
import X.C04Q9;
import X.C04WB;
import X.C04YG;
import X.C053U;
import X.C054C;
import X.C05BW;
import X.C05CR;
import X.C05DS;
import X.C05H6;
import X.C05IM;
import X.C05K0;
import X.C05L1;
import X.C05L3;
import X.C05M1;
import X.C05NM;
import X.C05RP;
import X.C05VW;
import X.C061V;
import X.C067R;
import X.C06W1;
import X.C0BC0;
import X.C0M88;
import X.C0VB8;
import X.C0X1W;
import X.C0XNL;
import X.C1116204Ib;
import X.C1117104Ik;
import X.C1120404Jr;
import X.C1131204Nv;
import X.C1131504Ny;
import X.C1131604Nz;
import X.C1132404Oh;
import X.C1139804Rd;
import X.C1141104Rq;
import X.C1161304Zk;
import X.C1237204lz;
import X.C1239704mO;
import X.C1251604oJ;
import X.C1262204q1;
import X.C1279004sj;
import X.C1295300jhd;
import X.C1311360k7X;
import X.C13442057t;
import X.C1372205In;
import X.C1373205Ix;
import X.C1377005Kj;
import X.C1379405Lh;
import X.C1379505Li;
import X.C1381405Mb;
import X.C1389190m94;
import X.C1389205Pb;
import X.C1396460mKn;
import X.C1402205Ub;
import X.C1403605Up;
import X.C1412505Ya;
import X.C1412605Yb;
import X.C1417205Zv;
import X.C1433905cc;
import X.C1438930nRI;
import X.C1440830nUM;
import X.C1445300nbZ;
import X.C1445390nbi;
import X.C1454105fs;
import X.C1455105g2;
import X.C1455405g5;
import X.C1466205hp;
import X.C1494105mK;
import X.C1499105n8;
import X.C1501005nR;
import X.C1512305pG;
import X.C1512405pH;
import X.C1585050rEy;
import X.C1588720rKt;
import X.C16027069e;
import X.C160T;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1699130uCy;
import X.C1720800ulv;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1812460x9l;
import X.C1832830xgc;
import X.C19313810aT;
import X.C1987907jm;
import X.C19MD;
import X.C19UD;
import X.C1G4J;
import X.C23587095y;
import X.C2359291HGy;
import X.C271460Adh;
import X.C274780Aj3;
import X.C276370Alc;
import X.C535501w6;
import X.C598790NTu;
import X.C598810NTw;
import X.C612510NtW;
import X.C693502gU;
import X.C756090TeW;
import X.C797450V9w;
import X.C817760Vvn;
import X.C826900WPd;
import X.C849320XDj;
import X.C849740XEz;
import X.C850710XIs;
import X.C855730Xaq;
import X.C894610YwS;
import X.C904080ZRz;
import X.C921690Zz2;
import X.C938603ev;
import X.HandlerC1439105dS;
import X.HandlerC1439305dU;
import X.InterfaceC1162204Zt;
import X.InterfaceC1216840hf5;
import X.InterfaceC1250704oA;
import X.InterfaceC1466620o9x;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC1950507dk;
import X.InterfaceC272480AfL;
import X.InterfaceC707370Ri8;
import X.ViewOnClickListenerC1352705Ba;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS531S0100000_2;
import Y.ACListenerS564S0100000_44;
import Y.AObjectS142S0100000_2;
import Y.AObjectS8S0000100_22;
import Y.ASListenerS0S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.gamecp.business.comment.CommentExpandableTextView;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorFullscreenDialog;
import com.bytedance.android.gamecp.common.ui.ExpandableTextView;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.live.broadcast.anchorshow.AddAnchorShowDialog;
import com.bytedance.android.live.broadcast.anchorshow.AnchorShowFlowController;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.ui.CategoryViewHolder;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryEditFragment;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySearchFragment;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategorySelectFragment;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.broadcast.dialog.PreviewCommonBlockDialog;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.view.ReplayConfirmDialog;
import com.bytedance.android.live.broadcast.widget.PreviewBeautyWidget;
import com.bytedance.android.live.broadcast.widget.PreviewConfirmReplayWidget;
import com.bytedance.android.live.broadcast.widget.PreviewStickerWidget;
import com.bytedance.android.live.broadcastgame.effectgame.base.ResourceLoadingController;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import com.bytedance.android.live.common.keyboard.MeasureLinearLayout;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.sticker.ui.RecommendKeywordView;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.ktv.common.search.view.CommonHotWordHistoryView;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSwitchSceneFragment;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorDialog;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorDialogDetail;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.castscreen.views.TokenLoginDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.end.vs.AudienceEndFragmentForVs;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.room.AbsRoomEngine;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.AbsSessionEngine;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceControlDialogLandscape;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.setting.ParticipateHourRankSettingItem;
import com.bytedance.android.livesdk.chatroom.viewmodule.ClearScreenMsgFoldWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarStatObserver;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem;
import com.bytedance.android.livesdk.feedback.LiveRoomFeedbackWidget;
import com.bytedance.android.livesdk.feedback.service.FeedbackCommonObserver;
import com.bytedance.android.livesdk.feedback.service.FeedbackWithMessageService;
import com.bytedance.android.livesdk.feedback.service.InnerFeedbackConfig;
import com.bytedance.android.livesdk.feedback.service.InnerFeedbackWithMessageConfig;
import com.bytedance.android.livesdk.feedback.service.PreviewFeedbackConfig;
import com.bytedance.android.livesdk.interactivity.comment.input.OGCFixedCommentAdapter;
import com.bytedance.android.livesdk.interactivity.comment.input.OGCFixedCommentViewHolder;
import com.bytedance.android.livesdk.interactivity.pin.ui.PinAndQARemoveDialog;
import com.bytedance.android.livesdk.interactivity.textmessage.model.AudioChatTextMessage;
import com.bytedance.android.livesdk.livecommerce.cutprice.CutPriceFragment;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemGuideModule;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.PromotionCardGuideView;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.performance.biz.LiveMessageWithPerf;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog;
import com.bytedance.android.livesdk.room.LiveSessionStateManager;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import com.bytedance.android.livesdk.room.state.LiveSessionState;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdk.widget.MaxHeightScrollView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.Channel21VH;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.viewholder.legou.Channel31VH;
import com.bytedance.android.shopping.store.search.presenter.ShopSearchResultTopBarPresenter;
import com.bytedance.android.ug.legacy.material.AuctionAdsActivity;
import com.bytedance.android.window.shop.home.presenter.AbsECWindowPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowCroppedStyleRootPresenterV2;
import com.bytedance.android.window.shop.home.presenter.ECWindowDialogStyleRootPresenter;
import com.bytedance.android.window.shop.home.presenter.ECWindowRootPresenter;
import com.bytedance.android.window.shop.search.presenter.WindowSearchResultTopBarPresenter;
import com.bytedance.android.window.shop.secondary.presenter.ECWindowSecondaryHeadPresenter;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.gamecp.cloudgame_impl.view.AntiAddictionDialog;
import com.bytedance.gamecp.cloudgame_impl.view.PackageItemView;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hunter.view.HunterCommonTitleBar;
import com.bytedance.ies.ugc.aweme.interest.base.InterestBaseFragment;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.popup.LuckyCatPopupFragment;
import com.bytedance.ug.sdk.luckydog.task.activation.view.BaseLuckyActivationDialog;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.tabs.TabLayout;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.minigame.merge.miniapp.business.rank.RankRightTipDialog;
import com.minigame.merge.miniapp.business.rank.RankServiceImpl;
import com.minigame.merge.miniapp.document.AppbrandOpenDocumentActivity;
import com.minigame.merge.miniapp.livecast.view.LiveCastFailDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.onekey.ui.OneKeyLoginBottomView;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.base.component.TTChangeUsernameDialog;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListFragmentV2;
import com.ss.android.ugc.aweme.cjpay.helper.CJPluginEnsureHelper;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentPublishPermissionDialogV2;
import com.ss.android.ugc.aweme.cmtmanager.qpresenter.CmtSearchAndSelectPresenter;
import com.ss.android.ugc.aweme.comment.ui.GifEmojiDetailActivity;
import com.ss.android.ugc.aweme.comment.ui.common.CommentCommonSettingsDialog;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.CommerceChallengeNestedLayout;
import com.ss.android.ugc.aweme.common.ui.SettingControlItemDialog;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.EditSelectVideoModule;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserPasswordV3Fragment;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog;
import com.ss.android.ugc.aweme.contact.ui.ContactGuildFragment;
import com.ss.android.ugc.aweme.detailpage.base.components.title.BaseTitlePresenter;
import com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneAuthDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment;
import com.ss.android.ugc.aweme.familiar.friends_story.vm.StoryFragmentViewModel;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseVideos2FavoritesPanel;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderHorizontalAdapter;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.AlienCardTemplateBottomTipsView;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.OfflineDownloadCenterActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.adapter.DownloadingAdapter;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.BaseFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadedFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadingFragment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.following.group.FollowGroupSelectActivity;
import com.ss.android.ugc.aweme.following.group.groupDialog.GroupAdapter;
import com.ss.android.ugc.aweme.following.group.groupDialog.ProfileAddGroupDialog;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupSelectViewModel;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailBottomSheet;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailItemHolder;
import com.ss.android.ugc.aweme.following.ui.FollowingCleanActivity;
import com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingCleanViewModel;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dialog.EditFastReplyDialogActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.edit.EditFastReplyViewModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.view.ActionBarCountDownTextView;
import com.ss.android.ugc.aweme.im.business.group.view.BaseRoundCornerBottomSheetDialog;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainActivity;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuMainFragment;
import com.ss.android.ugc.aweme.im.business.menusettingpage.IMChatMenuViewModel;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment;
import com.ss.android.ugc.aweme.im.format.albumchoose.FormatAwemeChooseFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumDetailActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumDetailFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.servicegroup.ChooseMemberLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.view.WorkAroundAvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.ImPictureMsgMockFragment;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.PictureMockViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.adapter.OperationBannerAdapter;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.NewOtherGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.OtherFansGroupPromptViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseRoundCornerBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.module.session.view.ColdLaunchGuideDialog;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.widget.OriginMediaView;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.AddKeyWordReplyActivity;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchSettingActivity;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.activity.TestCreateDelGroupActivity;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.activity.TestSendMsgActivity;
import com.ss.android.ugc.aweme.im.test.test_pressure.view.fragment.RelationSelectFragment;
import com.ss.android.ugc.aweme.im.widget.BottomSheetNestedLayoutV2;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget;
import com.ss.android.ugc.aweme.live_ad.landing_page.LiveAdPlayableLandingPageDialogFragment;
import com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.LandscapeSplitMixTabPresenter;
import com.ss.android.ugc.aweme.longvideo.LongVideoDownloadButton;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMateEditText;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.notification.general.more.NotificationMoreDialog;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.mixed.VideoMixedView;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewVideoPageScene;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoPlayDetailPageFragment;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectAdapter;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectFragment;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectSearchFragment;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.UserSelectSceneConfig;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseSupplementaryFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.profile.viewmodel.EnterpriseSupplementaryViewModel;
import com.ss.android.ugc.aweme.profile.viewmodel.SCENE;
import com.ss.android.ugc.aweme.qrcode.aigc.ui.QRCodePreviewCardView;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.sandbox.dialog.UnbindRemindDialog;
import com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchResultMainFragment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.setting.theme.ThemeSwitchActivity;
import com.ss.android.ugc.aweme.setting.theme.guide.LightThemeGuideDialogFragment;
import com.ss.android.ugc.aweme.setting.ui.ManageVideoChapterActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushCheckDialog;
import com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog;
import com.ss.android.ugc.aweme.share.improve.ui.ShareBottomListDialog;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.NoviceGuideScene;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeActivity;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeAdapter;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeListFragment;
import com.ss.android.ugc.aweme.shortvideo.exclude.ui.ExcludeSearchFragment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingConnectHistoryDialog;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.PreviewTimeConfigPresenter;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.relation.privatetab.ProfileTabBottomFloatBtn;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.pagerview.CustomTagContainerView;
import com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailItemHolder;
import com.ss.android.ugc.aweme.teen.profile.editprofile.TeenProfileCompletedPopActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.TeenProfileCompletedPopActivityV2;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateScene;
import com.ss.android.ugc.aweme.tools.infini.cover.change.CoverChangeThumbsScene;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.previewtabs.InfiniPreviewPageTabsScene;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.navigation.UnifyEditorTopNavigationScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.view.DMTBottomListDialog;
import com.ss.android.ugc.aweme.views.BottomSheetNestedLayout;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoAddAllCard;
import com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoRecHeaderCard;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import com.ss.android.ugc.aweme.widget.FamiliarBottomListDialog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.dynamic.ui.DynamicRecordGestureLayout;
import com.ss.android.ugc.gamora.editor.cover.title.widget.RecTitleView;
import com.ss.android.ugc.gamora.editor.image.ui.BottomMultipleChoiceDialog;
import com.ss.android.ugc.gamora.editor.image.ui.BottomSingleChoiceDialog;
import com.ss.android.ugc.playerkit.feedback.VideoItemAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.visitor.impl.ui.view.VisitorProfileFragment;
import com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity;
import com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayControlPlugin;
import com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow;
import com.tt.miniapp.page.beforeunload.CustomContentDialog;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ALambdaS833S0100000_2 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1116204Ib c1116204Ib, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1116204Ib;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1117104Ik c1117104Ik, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1117104Ik;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1131204Nv c1131204Nv, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1131204Nv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1161304Zk c1161304Zk, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1161304Zk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1239704mO c1239704mO, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1239704mO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C13442057t c13442057t, int i) {
        super(0);
        this.$t = i;
        this.l0 = c13442057t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ViewOnClickListenerC1352705Ba viewOnClickListenerC1352705Ba, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewOnClickListenerC1352705Ba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C05DS c05ds, int i) {
        super(0);
        this.$t = i;
        this.l0 = c05ds;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C05K0 c05k0, int i) {
        super(0);
        this.$t = i;
        this.l0 = c05k0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C05L1 c05l1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c05l1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1389205Pb c1389205Pb, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1389205Pb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C05RP c05rp, int i) {
        super(0);
        this.$t = i;
        this.l0 = c05rp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1402205Ub c1402205Ub, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1402205Ub;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1412505Ya c1412505Ya, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1412505Ya;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1454105fs c1454105fs, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1454105fs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1455105g2 c1455105g2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1455105g2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1466205hp c1466205hp, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1466205hp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(InterfaceC1950507dk interfaceC1950507dk, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1950507dk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C797450V9w c797450V9w, int i) {
        super(0);
        this.$t = i;
        this.l0 = c797450V9w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1311360k7X c1311360k7X, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1311360k7X;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1396460mKn c1396460mKn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1396460mKn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1445300nbZ c1445300nbZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1445300nbZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1585050rEy c1585050rEy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1585050rEy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1588720rKt c1588720rKt, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1588720rKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1812460x9l c1812460x9l, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1812460x9l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C19313810aT c19313810aT, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19313810aT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C160T c160t, int i) {
        super(0);
        this.$t = i;
        this.l0 = c160t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C19MD c19md, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19md;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AlertDialog alertDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = alertDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DialogInterface dialogInterface, int i) {
        super(0);
        this.$t = i;
        this.l0 = dialogInterface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS833S0100000_2(Task task, Task<List<Aweme>> task2) {
        super(0);
        this.$t = task2;
        this.l0 = task;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommentExpandableTextView commentExpandableTextView, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentExpandableTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommentReplyListView commentReplyListView, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentReplyListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommentEditorFullscreenDialog commentEditorFullscreenDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentEditorFullscreenDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ExpandableTextView expandableTextView, int i) {
        super(0);
        this.$t = i;
        this.l0 = expandableTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AddAnchorShowDialog addAnchorShowDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = addAnchorShowDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AnchorShowFlowController.AnchorShowFlowItem anchorShowFlowItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorShowFlowItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CategoryViewHolder categoryViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = categoryViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewCategoryDialog previewCategoryDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewCategoryDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewCategoryEditFragment previewCategoryEditFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewCategoryEditFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewCategorySearchFragment previewCategorySearchFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewCategorySearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewCategorySelectFragment previewCategorySelectFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewCategorySelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewCommonBlockDialog previewCommonBlockDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewCommonBlockDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewBeautyWidget previewBeautyWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewBeautyWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewConfirmReplayWidget previewConfirmReplayWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewConfirmReplayWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewStickerWidget previewStickerWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewStickerWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ResourceLoadingController.LoadingDialog loadingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = loadingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FullScreenOpenPanel fullScreenOpenPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = fullScreenOpenPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(HSImageView hSImageView, int i) {
        super(0);
        this.$t = i;
        this.l0 = hSImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RecommendKeywordView recommendKeywordView, int i) {
        super(0);
        this.$t = i;
        this.l0 = recommendKeywordView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(StickerSearchBox stickerSearchBox, int i) {
        super(0);
        this.$t = i;
        this.l0 = stickerSearchBox;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommonHotWordHistoryView commonHotWordHistoryView, int i) {
        super(0);
        this.$t = i;
        this.l0 = commonHotWordHistoryView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VideoTalkSwitchSceneFragment videoTalkSwitchSceneFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoTalkSwitchSceneFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AnchorPerfMonitorDialog anchorPerfMonitorDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorPerfMonitorDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AnchorPerfMonitorDialogDetail anchorPerfMonitorDialogDetail, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorPerfMonitorDialogDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TokenLoginDialogFragment tokenLoginDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = tokenLoginDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RoomContext roomContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = roomContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AudienceEndFragmentForVs audienceEndFragmentForVs, int i) {
        super(0);
        this.$t = i;
        this.l0 = audienceEndFragmentForVs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AbsRoomEngine absRoomEngine, int i) {
        super(0);
        this.$t = i;
        this.l0 = absRoomEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AbsSessionEngine absSessionEngine, int i) {
        super(0);
        this.$t = i;
        this.l0 = absSessionEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VrAudienceControlDialogLandscape vrAudienceControlDialogLandscape, int i) {
        super(0);
        this.$t = i;
        this.l0 = vrAudienceControlDialogLandscape;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AudienceResolutionPickerDialog audienceResolutionPickerDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = audienceResolutionPickerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ParticipateHourRankSettingItem participateHourRankSettingItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = participateHourRankSettingItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ClearScreenMsgFoldWidget clearScreenMsgFoldWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = clearScreenMsgFoldWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ToolbarStatObserver toolbarStatObserver, int i) {
        super(0);
        this.$t = i;
        this.l0 = toolbarStatObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PermissionGrantedItem.ReceiveGiftOpt receiveGiftOpt, int i) {
        super(0);
        this.$t = i;
        this.l0 = receiveGiftOpt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LiveRoomFeedbackWidget liveRoomFeedbackWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveRoomFeedbackWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(InnerFeedbackConfig innerFeedbackConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerFeedbackConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(InnerFeedbackWithMessageConfig innerFeedbackWithMessageConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerFeedbackWithMessageConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewFeedbackConfig previewFeedbackConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewFeedbackConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OGCFixedCommentAdapter oGCFixedCommentAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = oGCFixedCommentAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OGCFixedCommentViewHolder oGCFixedCommentViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = oGCFixedCommentViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PinAndQARemoveDialog pinAndQARemoveDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = pinAndQARemoveDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CutPriceFragment cutPriceFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = cutPriceFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ListItemGuideModule listItemGuideModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = listItemGuideModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PromotionCardGuideView promotionCardGuideView, int i) {
        super(0);
        this.$t = i;
        this.l0 = promotionCardGuideView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ParticipateSettingDialog participateSettingDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = participateSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(Channel21VH channel21VH, int i) {
        super(0);
        this.$t = i;
        this.l0 = channel21VH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(Channel31VH channel31VH, int i) {
        super(0);
        this.$t = i;
        this.l0 = channel31VH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ShopSearchResultTopBarPresenter shopSearchResultTopBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = shopSearchResultTopBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AuctionAdsActivity auctionAdsActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = auctionAdsActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AbsECWindowPresenter absECWindowPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = absECWindowPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ECWindowCroppedStyleRootPresenter eCWindowCroppedStyleRootPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowCroppedStyleRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ECWindowCroppedStyleRootPresenterV2 eCWindowCroppedStyleRootPresenterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowCroppedStyleRootPresenterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ECWindowDialogStyleRootPresenter eCWindowDialogStyleRootPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowDialogStyleRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ECWindowRootPresenter eCWindowRootPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowRootPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(WindowSearchResultTopBarPresenter windowSearchResultTopBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = windowSearchResultTopBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ECWindowSecondaryHeadPresenter eCWindowSecondaryHeadPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCWindowSecondaryHeadPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AvCallPanelContainer avCallPanelContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = avCallPanelContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DuxBasicPanel duxBasicPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxBasicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DuxTips duxTips, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxTips;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AntiAddictionDialog antiAddictionDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = antiAddictionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PackageItemView packageItemView, int i) {
        super(0);
        this.$t = i;
        this.l0 = packageItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(HunterCommonTitleBar hunterCommonTitleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = hunterCommonTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(InterestBaseFragment interestBaseFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = interestBaseFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(IMGuessFacialFragment iMGuessFacialFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(Keva keva, int i) {
        super(0);
        this.$t = i;
        this.l0 = keva;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LuckyCatPopupFragment luckyCatPopupFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyCatPopupFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseLuckyActivationDialog baseLuckyActivationDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseLuckyActivationDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RankServiceImpl rankServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = rankServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandOpenDocumentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseAccountFlowFragment baseAccountFlowFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OneKeyLoginBottomView oneKeyLoginBottomView, int i) {
        super(0);
        this.$t = i;
        this.l0 = oneKeyLoginBottomView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseSmsLoginInputSmsLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = smsLoginInputPhonePadDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TwoStepAuthListFragment twoStepAuthListFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = twoStepAuthListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FeedSearchAfterPushingPresenter feedSearchAfterPushingPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedSearchAfterPushingPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AVMediaChooseBaseFragment aVMediaChooseBaseFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = aVMediaChooseBaseFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TTChangeUsernameDialog tTChangeUsernameDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTChangeUsernameDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(NewMusicDiscoveryFragment newMusicDiscoveryFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = newMusicDiscoveryFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(MusicListFragmentV2 musicListFragmentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicListFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CJPluginEnsureHelper cJPluginEnsureHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = cJPluginEnsureHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(MomentPublishPermissionDialogV2 momentPublishPermissionDialogV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = momentPublishPermissionDialogV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CmtSearchAndSelectPresenter cmtSearchAndSelectPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = cmtSearchAndSelectPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(GifEmojiDetailActivity gifEmojiDetailActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = gifEmojiDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommentCommonSettingsDialog commentCommonSettingsDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentCommonSettingsDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommentNestedLayout commentNestedLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = commentNestedLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SettingControlItemDialog settingControlItemDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = settingControlItemDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(EditSelectVideoModule editSelectVideoModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = editSelectVideoModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TeenNewUserPasswordV3Fragment teenNewUserPasswordV3Fragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenNewUserPasswordV3Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(NewTeenGuideForNormalDialog newTeenGuideForNormalDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = newTeenGuideForNormalDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ContactGuildFragment contactGuildFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = contactGuildFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseTitlePresenter baseTitlePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseTitlePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(EnterpriseRequestPhoneAuthDialog enterpriseRequestPhoneAuthDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = enterpriseRequestPhoneAuthDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(StoryFlowFragment storyFlowFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = storyFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ChooseVideos2FavoritesPanel chooseVideos2FavoritesPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = chooseVideos2FavoritesPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AlienCardTemplateBottomTipsView alienCardTemplateBottomTipsView, int i) {
        super(0);
        this.$t = i;
        this.l0 = alienCardTemplateBottomTipsView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OfflineDownloadCenterActivity offlineDownloadCenterActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = offlineDownloadCenterActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DownloadingAdapter downloadingAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = downloadingAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseFragment baseFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DownloadedFragment downloadedFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = downloadedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DownloadingFragment downloadingFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = downloadingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ChapterListDialogFragment chapterListDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = chapterListDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FlashMobDetailBottomSheet flashMobDetailBottomSheet, int i) {
        super(0);
        this.$t = i;
        this.l0 = flashMobDetailBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FollowGroupSelectActivity followGroupSelectActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = followGroupSelectActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ProfileAddGroupDialog profileAddGroupDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = profileAddGroupDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(QuestionAnswerDetailBottomSheet questionAnswerDetailBottomSheet, int i) {
        super(0);
        this.$t = i;
        this.l0 = questionAnswerDetailBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(QuestionAnswerDetailItemHolder questionAnswerDetailItemHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = questionAnswerDetailItemHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FollowingCleanActivity followingCleanActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = followingCleanActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RedPacketActivity redPacketActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RedPacketActivityNewStyle redPacketActivityNewStyle, int i) {
        super(0);
        this.$t = i;
        this.l0 = redPacketActivityNewStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(EditFastReplyDialogActivity editFastReplyDialogActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = editFastReplyDialogActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ActionBarCountDownTextView actionBarCountDownTextView, int i) {
        super(0);
        this.$t = i;
        this.l0 = actionBarCountDownTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseRoundCornerBottomSheetDialog baseRoundCornerBottomSheetDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseRoundCornerBottomSheetDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(IMChatMenuMainActivity iMChatMenuMainActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMChatMenuMainActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(IMChatMenuMainFragment iMChatMenuMainFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMChatMenuMainFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(F2fGroupEnterFragment f2fGroupEnterFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = f2fGroupEnterFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FormatAwemeChooseFragment formatAwemeChooseFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = formatAwemeChooseFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SharedAlbumDetailActivity sharedAlbumDetailActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = sharedAlbumDetailActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ChooseMemberLimitFragment.InnerDialog innerDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(GroupEnterLimitActivity groupEnterLimitActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = groupEnterLimitActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMNewShootTogetherDetailDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ImPictureMsgMockFragment imPictureMsgMockFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = imPictureMsgMockFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OtherPublicGroupActivity otherPublicGroupActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = otherPublicGroupActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SelfFansGroupListFragment selfFansGroupListFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = selfFansGroupListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OperationBannerAdapter.OperationItemViewHolder operationItemViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = operationItemViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OperationBannerAdapter operationBannerAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = operationBannerAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(NewOtherGroupViewHolder newOtherGroupViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = newOtherGroupViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OtherFansGroupPromptViewHolder otherFansGroupPromptViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = otherFansGroupPromptViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BaseRoundCornerBottomSheetDialogFragment.InnerDialog innerDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = innerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(GroupSettingItem groupSettingItem, int i) {
        super(0);
        this.$t = i;
        this.l0 = groupSettingItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ColdLaunchGuideDialog coldLaunchGuideDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = coldLaunchGuideDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(OriginMediaView originMediaView, int i) {
        super(0);
        this.$t = i;
        this.l0 = originMediaView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AddKeyWordReplyActivity addKeyWordReplyActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = addKeyWordReplyActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(WorkBenchSettingActivity workBenchSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = workBenchSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TestCreateDelGroupActivity testCreateDelGroupActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = testCreateDelGroupActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TestSendMsgActivity testSendMsgActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = testSendMsgActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RelationSelectFragment relationSelectFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = relationSelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BottomSheetNestedLayoutV2 bottomSheetNestedLayoutV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomSheetNestedLayoutV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = soloKtvHeaderInfoWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LiveAdPlayableLandingPageDialogFragment liveAdPlayableLandingPageDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveAdPlayableLandingPageDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LandscapeSplitMixTabPresenter landscapeSplitMixTabPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = landscapeSplitMixTabPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LongVideoDownloadButton longVideoDownloadButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = longVideoDownloadButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(NotificationMoreDialog notificationMoreDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = notificationMoreDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewVideoPageScene previewVideoPageScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewVideoPageScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SeriesVideoPlayDetailPageFragment seriesVideoPlayDetailPageFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = seriesVideoPlayDetailPageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LivePoiDialogForAnchor livePoiDialogForAnchor, int i) {
        super(0);
        this.$t = i;
        this.l0 = livePoiDialogForAnchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PoiCommentActivity poiCommentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = poiCommentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PublishPermissionDialog publishPermissionDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = publishPermissionDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(UserSelectFragment userSelectFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = userSelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(UserSelectSearchFragment userSelectSearchFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = userSelectSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(EnterpriseSupplementaryFragment enterpriseSupplementaryFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = enterpriseSupplementaryFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ProfileEditEnterpriseVerifyInfoActivity profileEditEnterpriseVerifyInfoActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = profileEditEnterpriseVerifyInfoActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(QRCodePreviewCardView qRCodePreviewCardView, int i) {
        super(0);
        this.$t = i;
        this.l0 = qRCodePreviewCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FollowUserButton followUserButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = followUserButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(UnbindRemindDialog unbindRemindDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = unbindRemindDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SchoolVerifyDialogFragment schoolVerifyDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = schoolVerifyDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SearchAIInputEditBar searchAIInputEditBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = searchAIInputEditBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VisualSearchResultMainFragment visualSearchResultMainFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = visualSearchResultMainFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = aIGCUgcFusionToolsUIScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ThemeSwitchActivity themeSwitchActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = themeSwitchActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(LightThemeGuideDialogFragment lightThemeGuideDialogFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = lightThemeGuideDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ManageVideoChapterActivity manageVideoChapterActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = manageVideoChapterActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SettingBottomPushCheckDialog settingBottomPushCheckDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = settingBottomPushCheckDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(SettingBottomPushSwitchDialog settingBottomPushSwitchDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = settingBottomPushSwitchDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(com.ss.android.ugc.aweme.setting.ui.SettingControlItemDialog settingControlItemDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = settingControlItemDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ShareBottomListDialog shareBottomListDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = shareBottomListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CoCreatorEditActivity coCreatorEditActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = coCreatorEditActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(NoviceGuideScene noviceGuideScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = noviceGuideScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ExcludeActivity excludeActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = excludeActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ExcludeListFragment excludeListFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = excludeListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ExcludeSearchFragment excludeSearchFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = excludeSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PaymentInfoSettingActivity paymentInfoSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = paymentInfoSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PaymentSettingConnectHistoryDialog paymentSettingConnectHistoryDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = paymentSettingConnectHistoryDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(PreviewTimeConfigPresenter previewTimeConfigPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = previewTimeConfigPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ProfileTabBottomFloatBtn profileTabBottomFloatBtn, int i) {
        super(0);
        this.$t = i;
        this.l0 = profileTabBottomFloatBtn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CustomTagContainerView customTagContainerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = customTagContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FlashMobDetailItemHolder flashMobDetailItemHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = flashMobDetailItemHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TeenProfileCompletedPopActivity teenProfileCompletedPopActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenProfileCompletedPopActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(TeenProfileCompletedPopActivityV2 teenProfileCompletedPopActivityV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenProfileCompletedPopActivityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CoverEditOperateScene coverEditOperateScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = coverEditOperateScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CoverChangeThumbsScene coverChangeThumbsScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = coverChangeThumbsScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CoverTextRootScene coverTextRootScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = coverTextRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(InfiniPreviewPageTabsScene infiniPreviewPageTabsScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniPreviewPageTabsScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(InfiniEditTextPanelBottomAreaScene infiniEditTextPanelBottomAreaScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = infiniEditTextPanelBottomAreaScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(UnifyEditorTopNavigationScene unifyEditorTopNavigationScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = unifyEditorTopNavigationScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DMTBottomListDialog dMTBottomListDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = dMTBottomListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BottomSheetNestedLayout bottomSheetNestedLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomSheetNestedLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(WatchLaterFinishedActivity watchLaterFinishedActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = watchLaterFinishedActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(WatchLaterListActivity watchLaterListActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = watchLaterListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BasePanelFragment basePanelFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = basePanelFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(WatchLaterVideoAddAllCard watchLaterVideoAddAllCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = watchLaterVideoAddAllCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(WatchLaterVideoRecHeaderCard watchLaterVideoRecHeaderCard, int i) {
        super(0);
        this.$t = i;
        this.l0 = watchLaterVideoRecHeaderCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(FamiliarBottomListDialog familiarBottomListDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = familiarBottomListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(DynamicRecordGestureLayout dynamicRecordGestureLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = dynamicRecordGestureLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(RecTitleView recTitleView, int i) {
        super(0);
        this.$t = i;
        this.l0 = recTitleView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BottomMultipleChoiceDialog bottomMultipleChoiceDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomMultipleChoiceDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(BottomSingleChoiceDialog bottomSingleChoiceDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = bottomSingleChoiceDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VideoItemAdapter.VideoItemViewHolder videoItemViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoItemViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VisitorProfileFragment visitorProfileFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = visitorProfileFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity appbrandOpenDocumentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = appbrandOpenDocumentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VideoBgPlayWindow videoBgPlayWindow, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoBgPlayWindow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CustomContentDialog customContentDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = customContentDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS833S0100000_2(Function0 function0, Function0<? extends ArrayList<Room>> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS833S0100000_2(Function1 function1, Function1<? super Map<String, String>, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS833S0100000_2(Ref.ObjectRef objectRef, Ref.ObjectRef<List<C0BC0<C1161304Zk, ?>>> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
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
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            case 252:
                return invoke$252(this);
            case 253:
                return invoke$253(this);
            case 254:
                return invoke$254(this);
            case 255:
                return invoke$255(this);
            case 256:
                return invoke$256(this);
            case 257:
                return invoke$257(this);
            case 258:
                return invoke$258(this);
            case 259:
                return invoke$259(this);
            case 260:
                return invoke$260(this);
            case 261:
                return invoke$261(this);
            case 262:
                return invoke$262(this);
            case 263:
                return invoke$263(this);
            case 264:
                return invoke$264(this);
            case 265:
                return invoke$265(this);
            case 266:
                return invoke$266(this);
            case 267:
                return invoke$267(this);
            case 268:
                return invoke$268(this);
            case 269:
                return invoke$269(this);
            case 270:
                return invoke$270(this);
            case 271:
                return invoke$271(this);
            case 272:
                return invoke$272(this);
            case 273:
                return invoke$273(this);
            case 274:
                return invoke$274(this);
            case 275:
                return invoke$275(this);
            case 276:
                return invoke$276(this);
            case 277:
                return invoke$277(this);
            case 278:
                return invoke$278(this);
            case 279:
                return invoke$279(this);
            case 280:
                return invoke$280(this);
            case 281:
                return invoke$281(this);
            case 282:
                return invoke$282(this);
            case 283:
                return invoke$283(this);
            case 284:
                return invoke$284(this);
            case 285:
                return invoke$285(this);
            case 286:
                return invoke$286(this);
            case 287:
                return invoke$287(this);
            case 288:
                return invoke$288(this);
            case 289:
                return invoke$289(this);
            case 290:
                return invoke$290(this);
            case 291:
                return invoke$291(this);
            case 292:
                return invoke$292(this);
            case 293:
                return invoke$293(this);
            case 294:
                return invoke$294(this);
            case 295:
                return invoke$295(this);
            case 296:
                return invoke$296(this);
            case 297:
                return invoke$297(this);
            case 298:
                return invoke$298(this);
            case 299:
                return invoke$299(this);
            case 300:
                return invoke$300(this);
            case 301:
                return invoke$301(this);
            case 302:
                return invoke$302(this);
            case 303:
                return invoke$303(this);
            case 304:
                return invoke$304(this);
            case 305:
                return invoke$305(this);
            case 306:
                return invoke$306(this);
            case 307:
                return invoke$307(this);
            case 308:
                return invoke$308(this);
            case 309:
                return invoke$309(this);
            case 310:
                return invoke$310(this);
            case 311:
                return invoke$311(this);
            case 312:
                return invoke$312(this);
            case 313:
                return invoke$313(this);
            case 314:
                return invoke$314(this);
            case 315:
                return invoke$315(this);
            case 316:
                return invoke$316(this);
            case 317:
                return invoke$317(this);
            case 318:
                return invoke$318(this);
            case 319:
                return invoke$319(this);
            case 320:
                return invoke$320(this);
            case 321:
                return invoke$321(this);
            case 322:
                return invoke$322(this);
            case 323:
                return invoke$323(this);
            case 324:
                return invoke$324(this);
            case 325:
                return invoke$325(this);
            case 326:
                return invoke$326(this);
            case 327:
                return invoke$327(this);
            case 328:
                return invoke$328(this);
            case 329:
                return invoke$329(this);
            case 330:
                return invoke$330(this);
            case 331:
                return invoke$331(this);
            case 332:
                return invoke$332(this);
            case 333:
                return invoke$333(this);
            case 334:
                return invoke$334(this);
            case 335:
                return invoke$335(this);
            case 336:
                return invoke$336(this);
            case 337:
                return invoke$337(this);
            case 338:
                return invoke$338(this);
            case 339:
                return invoke$339(this);
            case 340:
                return invoke$340(this);
            case 341:
                return invoke$341(this);
            case 342:
                return invoke$342(this);
            case 343:
                return invoke$343(this);
            case 344:
                return invoke$344(this);
            case 345:
                return invoke$345(this);
            case 346:
                return invoke$346(this);
            case 347:
                return invoke$347(this);
            case 348:
                return invoke$348(this);
            case 349:
                return invoke$349(this);
            case 350:
                return invoke$350(this);
            case 351:
                return invoke$351(this);
            case 352:
                return invoke$352(this);
            case 353:
                return invoke$353(this);
            case 354:
                return invoke$354(this);
            case 355:
                return invoke$355(this);
            case 356:
                return invoke$356(this);
            case 357:
                return invoke$357(this);
            case 358:
                return invoke$358(this);
            case 359:
                return invoke$359(this);
            case 360:
                return invoke$360(this);
            case 361:
                return invoke$361(this);
            case 362:
                return invoke$362(this);
            case 363:
                return invoke$363(this);
            case 364:
                return invoke$364(this);
            case 365:
                return invoke$365(this);
            case 366:
                return invoke$366(this);
            case 367:
                return invoke$367(this);
            case 368:
                return invoke$368(this);
            case 369:
                return invoke$369(this);
            case 370:
                return invoke$370(this);
            case 371:
                return invoke$371(this);
            case 372:
                return invoke$372(this);
            case 373:
                return invoke$373(this);
            case 374:
                return invoke$374(this);
            case 375:
                return invoke$375(this);
            case 376:
                return invoke$376(this);
            case 377:
                return invoke$377(this);
            case 378:
                return invoke$378(this);
            case 379:
                return invoke$379(this);
            case 380:
                return invoke$380(this);
            case 381:
                return invoke$381(this);
            case 382:
                return invoke$382(this);
            case 383:
                return invoke$383(this);
            case 384:
                return invoke$384(this);
            case 385:
                return invoke$385(this);
            case 386:
                return invoke$386(this);
            case 387:
                return invoke$387(this);
            case 388:
                return invoke$388(this);
            case 389:
                return invoke$389(this);
            case 390:
                return invoke$390(this);
            case 391:
                return invoke$391(this);
            case 392:
                return invoke$392(this);
            case 393:
                return invoke$393(this);
            case 394:
                return invoke$394(this);
            case 395:
                return invoke$395(this);
            case 396:
                return invoke$396(this);
            case 397:
                return invoke$397(this);
            case 398:
                return invoke$398(this);
            case 399:
                return invoke$399(this);
            case 400:
                return invoke$400(this);
            case 401:
                return invoke$401(this);
            case 402:
                return invoke$402(this);
            case 403:
                return invoke$403(this);
            case 404:
                return invoke$404(this);
            case 405:
                return invoke$405(this);
            case 406:
                return invoke$406(this);
            case 407:
                return invoke$407(this);
            case 408:
                return invoke$408(this);
            case 409:
                return invoke$409(this);
            case 410:
                return invoke$410(this);
            case 411:
                return invoke$411(this);
            case 412:
                return invoke$412(this);
            case 413:
                return invoke$413(this);
            case 414:
                return invoke$414(this);
            case 415:
                return invoke$415(this);
            case 416:
                return invoke$416(this);
            case 417:
                return invoke$417(this);
            case 418:
                return invoke$418(this);
            case 419:
                return invoke$419(this);
            case 420:
                return invoke$420(this);
            case 421:
                return invoke$421(this);
            case 422:
                return invoke$422(this);
            case 423:
                return invoke$423(this);
            case 424:
                return invoke$424(this);
            case 425:
                return invoke$425(this);
            case 426:
                return invoke$426(this);
            case 427:
                return invoke$427(this);
            case 428:
                return invoke$428(this);
            case 429:
                return invoke$429(this);
            case 430:
                return invoke$430(this);
            case 431:
                return invoke$431(this);
            case 432:
                return invoke$432(this);
            case 433:
                return invoke$433(this);
            case 434:
                return invoke$434(this);
            case 435:
                return invoke$435(this);
            case 436:
                return invoke$436(this);
            case 437:
                return invoke$437(this);
            case 438:
                return invoke$438(this);
            case 439:
                return invoke$439(this);
            case 440:
                return invoke$440(this);
            case 441:
                return invoke$441(this);
            case 442:
                return invoke$442(this);
            case 443:
                return invoke$443(this);
            case 444:
                return invoke$444(this);
            case 445:
                return invoke$445(this);
            case 446:
                return invoke$446(this);
            case 447:
                return invoke$447(this);
            case 448:
                return invoke$448(this);
            case 449:
                return invoke$449(this);
            case 450:
                return invoke$450(this);
            case 451:
                return invoke$451(this);
            case 452:
                return invoke$452(this);
            case 453:
                return invoke$453(this);
            case 454:
                return invoke$454(this);
            case 455:
                return invoke$455(this);
            case 456:
                return invoke$456(this);
            case 457:
                return invoke$457(this);
            case 458:
                return invoke$458(this);
            case 459:
                return invoke$459(this);
            case 460:
                return invoke$460(this);
            case 461:
                return invoke$461(this);
            case 462:
                return invoke$462(this);
            case 463:
                return invoke$463(this);
            case 464:
                return invoke$464(this);
            case 465:
                return invoke$465(this);
            case 466:
                return invoke$466(this);
            case 467:
                return invoke$467(this);
            case 468:
                return invoke$468(this);
            case 469:
                return invoke$469(this);
            case 470:
                return invoke$470(this);
            case 471:
                return invoke$471(this);
            case 472:
                return invoke$472(this);
            case 473:
                return invoke$473(this);
            case 474:
                return invoke$474(this);
            case 475:
                return invoke$475(this);
            case 476:
                return invoke$476(this);
            case 477:
                return invoke$477(this);
            case 478:
                return invoke$478(this);
            case 479:
                return invoke$479(this);
            case 480:
                return invoke$480(this);
            case 481:
                return invoke$481(this);
            case 482:
                return invoke$482(this);
            case 483:
                return invoke$483(this);
            case 484:
                return invoke$484(this);
            case 485:
                return invoke$485(this);
            case 486:
                return invoke$486(this);
            case 487:
                return invoke$487(this);
            case 488:
                return invoke$488(this);
            case 489:
                return invoke$489(this);
            case 490:
                return invoke$490(this);
            case 491:
                return invoke$491(this);
            case 492:
                return invoke$492(this);
            case 493:
                return invoke$493(this);
            case 494:
                return invoke$494(this);
            case 495:
                return invoke$495(this);
            case 496:
                return invoke$496(this);
            case 497:
                return invoke$497(this);
            case 498:
                return invoke$498(this);
            case 499:
                return invoke$499(this);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this);
            case 501:
                return invoke$501(this);
            case 502:
                return invoke$502(this);
            case 503:
                return invoke$503(this);
            case com.vivo.push.BuildConfig.VERSION_CODE /* 504 */:
                return invoke$504(this);
            case 505:
                return invoke$505(this);
            case 506:
                return invoke$506(this);
            case 507:
                return invoke$507(this);
            case 508:
                return invoke$508(this);
            case 509:
                return invoke$509(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OGCFixedCommentViewHolder) aLambdaS833S0100000_2.l0).a, R.id.sh__res_0x7f0a7a3a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OGCFixedCommentViewHolder) aLambdaS833S0100000_2.l0).a, R.id.sh_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OGCFixedCommentViewHolder) aLambdaS833S0100000_2.l0).a, R.id.sh__res_0x7f0a7a3c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((OGCFixedCommentViewHolder) aLambdaS833S0100000_2.l0).a, R.id.sh__res_0x7f0a7a3d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Boolean.valueOf(((C1585050rEy) aLambdaS833S0100000_2.l0).s);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) ((PinAndQARemoveDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.tv_cancel);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) ((PinAndQARemoveDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._25t_res_0x7f0abd0e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) ((PinAndQARemoveDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._25x_res_0x7f0abd12);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final C1588720rKt c1588720rKt = (C1588720rKt) aLambdaS833S0100000_2.l0;
        return new View.OnLongClickListener() { // from class: X.052A
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C052A.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C052A c052a, View v) {
                boolean zLJJIJIL;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c052a.toString());
                        sb.append(',');
                        if (v == null) {
                            simpleName = null;
                        } else {
                            simpleName = v.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.vie.AudioTextMessageViewHolderV2$onLongClickListener$2$1", "com_bytedance_android_livesdk_interactivity_textmessage_viewholder_AudioTextMessageViewHolderV2$onLongClickListener$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c052a.getClass();
                Intrinsics.checkNotNullParameter(v, "v");
                Object tag = c1588720rKt.k.getTag(R.id._1d__res_0x7f0ab26b);
                if (tag instanceof AudioChatTextMessage) {
                    zLJJIJIL = ((AbstractC1587520rIx) tag).LJJIJIL(v.getContext());
                } else {
                    zLJJIJIL = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zLJJIJIL);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final CutPriceFragment cutPriceFragment = (CutPriceFragment) aLambdaS833S0100000_2.l0;
        return new Runnable() { // from class: X.04Ze
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    cutPriceFragment.dismiss();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.cutprice.CutPriceFragment$closeRunnable$2$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final ListItemGuideModule listItemGuideModule = (ListItemGuideModule) aLambdaS833S0100000_2.l0;
        return new Runnable() { // from class: X.04lV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                listItemGuideModule.LJIIL(false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final PromotionCardGuideView promotionCardGuideView = (PromotionCardGuideView) aLambdaS833S0100000_2.l0;
        return new Runnable() { // from class: X.04lW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                promotionCardGuideView.LJIIL(false);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((Channel21VH) aLambdaS833S0100000_2.l0).k2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((Channel31VH) aLambdaS833S0100000_2.l0).k2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((Channel31VH) aLambdaS833S0100000_2.l0).k2();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxTips) aLambdaS833S0100000_2.l0, R.id.m8c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxTips) aLambdaS833S0100000_2.l0, R.id.nf__res_0x7f0a5a76);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DuxTips) aLambdaS833S0100000_2.l0, R.id.tv_left);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((AntiAddictionDialog) aLambdaS833S0100000_2.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((PackageItemView) aLambdaS833S0100000_2.l0, R.id.m49);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((PackageItemView) aLambdaS833S0100000_2.l0, R.id.pi1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C1251604oJ) CommonUtilsKt.LJJIJ((Context) aLambdaS833S0100000_2.l0, C1251604oJ.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((HunterCommonTitleBar) aLambdaS833S0100000_2.l0, R.id.dxf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((HunterCommonTitleBar) aLambdaS833S0100000_2.l0, R.id.dw1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((HunterCommonTitleBar) aLambdaS833S0100000_2.l0, R.id.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Function0<Unit> function0 = ((C1466205hp) aLambdaS833S0100000_2.l0).j;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AppbrandOpenDocumentActivity appbrandOpenDocumentActivity = (AppbrandOpenDocumentActivity) aLambdaS833S0100000_2.l0;
        return new AppbrandOpenDocumentActivity.MoreActionDialog(appbrandOpenDocumentActivity, appbrandOpenDocumentActivity, R.style.mgl_i_dialog_open_doc_more);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxBasicPanel duxBasicPanel = ((C797450V9w) aLambdaS833S0100000_2.l0).Q;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DmtTextView) ((TTChangeUsernameDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.cfu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DmtTextView) ((TTChangeUsernameDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._1wh_res_0x7f0ab54c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (SmartImageView) ((TTChangeUsernameDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.mpv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) ((TTChangeUsernameDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.mpw);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DmtTextView) ((TTChangeUsernameDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._1wj_res_0x7f0ab54e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new MutableLiveData(Integer.valueOf(((MomentPublishPermissionDialogV2) aLambdaS833S0100000_2.l0).initialPermission));
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) ((CommentCommonSettingsDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.jqf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) ((SettingControlItemDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.jqf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final EditSelectVideoModule editSelectVideoModule = (EditSelectVideoModule) aLambdaS833S0100000_2.l0;
        return new TextView.OnEditorActionListener() { // from class: X.05ap
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                CharSequence text;
                if (i == 6) {
                    if (textView != null) {
                        text = textView.getText();
                    } else {
                        text = null;
                    }
                    if (text == null || StringsKt__StringsKt.isBlank(text)) {
                        return true;
                    }
                    editSelectVideoModule.LJIIJ();
                }
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxButton duxButton = ((C1455105g2) aLambdaS833S0100000_2.l0).d;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxButton duxButton = ((C1455105g2) aLambdaS833S0100000_2.l0).d;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final TeenNewUserPasswordV3Fragment teenNewUserPasswordV3Fragment = (TeenNewUserPasswordV3Fragment) aLambdaS833S0100000_2.l0;
        return new StyleController() { // from class: X.05fz
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context, FrameLayout parent) throws Throwable {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0a34, parent, false);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s45);
                if (textView != null) {
                    textView.setText(teenNewUserPasswordV3Fragment.f);
                }
                teenNewUserPasswordV3Fragment.g = new WeakReference<>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((DialogInterface) aLambdaS833S0100000_2.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxButton duxButton = ((C1454105fs) aLambdaS833S0100000_2.l0).f;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxButton duxButton = ((C1454105fs) aLambdaS833S0100000_2.l0).f;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxButton duxButton = ((C1454105fs) aLambdaS833S0100000_2.l0).f;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxButton duxButton = ((C1454105fs) aLambdaS833S0100000_2.l0).f;
        if (duxButton != null) {
            duxButton.endLoading();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((NewTeenGuideForNormalDialog) aLambdaS833S0100000_2.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxBasicPanel duxBasicPanel = (DuxBasicPanel) aLambdaS833S0100000_2.l0;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxBasicPanel duxBasicPanel = (DuxBasicPanel) aLambdaS833S0100000_2.l0;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((Keva) aLambdaS833S0100000_2.l0).storeBoolean("show_header_tip", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AlienCardTemplateBottomTipsView alienCardTemplateBottomTipsView = (AlienCardTemplateBottomTipsView) aLambdaS833S0100000_2.l0;
        return alienCardTemplateBottomTipsView.LIZ(alienCardTemplateBottomTipsView.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AlienCardTemplateBottomTipsView alienCardTemplateBottomTipsView = (AlienCardTemplateBottomTipsView) aLambdaS833S0100000_2.l0;
        return alienCardTemplateBottomTipsView.LIZ(alienCardTemplateBottomTipsView.d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatImageView) ((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.bj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AnchorShowFlowController.AnchorShowFlowItem) aLambdaS833S0100000_2.l0).LIZ, R.id.cep);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (FrameLayout) ((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.content_container);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) ((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.y6o);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) ((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).findViewById(R.id._0no_res_0x7f0aad8c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.fvk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.ge1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AnchorShowFlowController.AnchorShowFlowItem) aLambdaS833S0100000_2.l0).LIZ, R.id._1ob_res_0x7f0ab404);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.gfr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.gfu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.gfz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AnchorShowFlowController.AnchorShowFlowItem) aLambdaS833S0100000_2.l0).LIZ, R.id._1oc_res_0x7f0ab405);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new DmtStatusView((Context) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new GroupAdapter((ProfileAddGroupDialog) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new DmtStatusView((Context) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new C1445390nbi(CategoryScene.GAME, (PreviewCategoryDialog) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        ((EditFastReplyDialogActivity) aLambdaS833S0100000_2.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new AObjectS142S0100000_2((ActionBarCountDownTextView) aLambdaS833S0100000_2.l0, 78);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new C1445300nbZ(CategoryScene.VIDEO, (PreviewCategoryDialog) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1239704mO) aLambdaS833S0100000_2.l0, R.id._22j_res_0x7f0abc8b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C13442057t) aLambdaS833S0100000_2.l0, R.id._36j_res_0x7f0ac37d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C13442057t) aLambdaS833S0100000_2.l0, R.id._22j_res_0x7f0abc8b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1373205Ix c1373205Ix = new C1373205Ix();
        c1373205Ix.x = ((FormatAwemeChooseFragment) aLambdaS833S0100000_2.l0).e;
        return c1373205Ix;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((IMNewShootTogetherDetailDialog) aLambdaS833S0100000_2.l0).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((IMNewShootTogetherDetailDialog) aLambdaS833S0100000_2.l0).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((GroupSettingItem) aLambdaS833S0100000_2.l0, R.id.xy3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((GroupSettingItem) aLambdaS833S0100000_2.l0, R.id._2_x_res_0x7f0abddd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LinearLayout linearLayout = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJ;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ConstraintLayout) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.dq7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ConstraintLayout) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.e74);
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ConstraintLayout) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.rc8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (SwitchCompat) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.zoc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (SwitchCompat) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.zpw);
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (SwitchCompat) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.zqu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImTextTitleBar) ((WorkBenchSettingActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.title_bar);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (WorkAroundAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.ev6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (WorkAroundAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.ev6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.b8a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.ev7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 20.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((NotificationMoreDialog) aLambdaS833S0100000_2.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 16.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 20.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new ACListenerS40S0100000_2((VideoMixedView) aLambdaS833S0100000_2.l0, 3287);
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 16.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 6.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new ACListenerS40S0100000_2((PreviewCategorySelectFragment) aLambdaS833S0100000_2.l0, 173);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 8.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 432.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 352.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((LivePoiDialogForAnchor) aLambdaS833S0100000_2.l0).jumpToSelectPoiDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((LivePoiDialogForAnchor) aLambdaS833S0100000_2.l0).deletePoiImpl();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return View.inflate((Context) aLambdaS833S0100000_2.l0, R.layout.__res_0x7f0d2bb4, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity = ((EnterpriseSupplementaryFragment) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((QRCodePreviewCardView) aLambdaS833S0100000_2.l0, R.id._2r__res_0x7f0abaea);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((QRCodePreviewCardView) aLambdaS833S0100000_2.l0, R.id.gcz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1389205Pb) aLambdaS833S0100000_2.l0, R.id._279_res_0x7f0abd71);
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C1389205Pb) aLambdaS833S0100000_2.l0, R.id._27__res_0x7f0abd74);
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return C535501w6.LIZ(((SchoolVerifyDialogFragment) aLambdaS833S0100000_2.l0).getActivity());
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (RecyclerView.Adapter) ((AIGCUgcFusionToolsUIScene) aLambdaS833S0100000_2.l0).f12240X.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((ThemeSwitchActivity) aLambdaS833S0100000_2.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1402205Ub) aLambdaS833S0100000_2.l0).b, R.id.d1i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1402205Ub) aLambdaS833S0100000_2.l0).b, R.id.d1j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C05DS) aLambdaS833S0100000_2.l0, R.id.mpc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1412505Ya) aLambdaS833S0100000_2.l0).b, R.id.d1c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return C23587095y.LIZIZ((PreviewTimeConfigPresenter) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf((int) UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 60.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C05DS) aLambdaS833S0100000_2.l0, R.id._192_res_0x7f0ab769);
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ProfileTabBottomFloatBtn) aLambdaS833S0100000_2.l0, R.id.nds);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((ProfileTabBottomFloatBtn) aLambdaS833S0100000_2.l0, R.id._205_res_0x7f0abc51);
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final Function1 function1 = (Function1) aLambdaS833S0100000_2.l0;
        return new InterfaceC707370Ri8() { // from class: X.04Wt
            @Override // X.InterfaceC707370Ri8
            public final void LIZIZ(String str, boolean z) {
            }

            @Override // X.InterfaceC707370Ri8
            public final void LIZJ(String str, boolean z) {
            }

            @Override // X.InterfaceC707370Ri8
            public final void LIZ(Map<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                function1.invoke(params);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C05DS) aLambdaS833S0100000_2.l0, R.id._196_res_0x7f0ab76d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new DmtStatusView((Context) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return AnimationUtils.loadAnimation((TeenProfileCompletedPopActivity) aLambdaS833S0100000_2.l0, R.anim.__res_0x7f0102f4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return AnimationUtils.loadAnimation((TeenProfileCompletedPopActivity) aLambdaS833S0100000_2.l0, R.anim.__res_0x7f0102f6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return AnimationUtils.loadAnimation((TeenProfileCompletedPopActivity) aLambdaS833S0100000_2.l0, R.anim.__res_0x7f0102f5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return AnimationUtils.loadAnimation((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0, R.anim.__res_0x7f0102f4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return AnimationUtils.loadAnimation((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0, R.anim.__res_0x7f0102f6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return AnimationUtils.loadAnimation((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0, R.anim.__res_0x7f0102f5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((C05DS) aLambdaS833S0100000_2.l0, R.id._26n_res_0x7f0abd30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new C1377005Kj((CoverChangeThumbsScene) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((C05L1) aLambdaS833S0100000_2.l0).a.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((InterfaceC1950507dk) aLambdaS833S0100000_2.l0).dismissDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.ve__res_0x7f0a8ca1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.ve__res_0x7f0a8ca0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS833S0100000_2.l0, R.id.vfb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DMTBottomListDialog dMTBottomListDialog = (DMTBottomListDialog) aLambdaS833S0100000_2.l0;
        C756090TeW c756090TeW = dMTBottomListDialog.lastItemInfo;
        if (c756090TeW != null) {
            dMTBottomListDialog.onItemClickListener.invoke(c756090TeW);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DMTBottomListDialog dMTBottomListDialog = (DMTBottomListDialog) aLambdaS833S0100000_2.l0;
        C756090TeW c756090TeW = dMTBottomListDialog.lastItemInfo;
        if (c756090TeW != null) {
            dMTBottomListDialog.onItemClickListener.invoke(c756090TeW);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxImageView) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.bj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.c2d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.gd2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatImageView) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.gcr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.qg4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.yyh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatTextView) ((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.y6o);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatTextView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id._4h_res_0x7f0a0518);
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxImageView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.bj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (FrameLayout) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.a2g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxTextView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.b5a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxCheckBox) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.b4__res_0x7f0a11db);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.b5e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxTextView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.b5f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        PreviewStickerWidget previewStickerWidget = (PreviewStickerWidget) aLambdaS833S0100000_2.l0;
        KProperty<Object>[] kPropertyArr = PreviewStickerWidget.H;
        previewStickerWidget.Bh("live_take_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.c2d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.fvm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.f_9_res_0x7f0a2c8f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (LinearLayout) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.gd2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatImageView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.gcr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.qg4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.yyh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return ((ResourceLoadingController.LoadingDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._0_p_res_0x7f0ab165);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AppCompatTextView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.y6o);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxTextView) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id.vz6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (DuxButton) ((WatchLaterListActivity) aLambdaS833S0100000_2.l0).findViewById(R.id._489_res_0x7f0aca38);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (CircleProgressView) ((ResourceLoadingController.LoadingDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._0_q_res_0x7f0ab166);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Function0<Unit> retryAction = ((RecTitleView) aLambdaS833S0100000_2.l0).getRetryAction();
        if (retryAction != null) {
            retryAction.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((BottomMultipleChoiceDialog) aLambdaS833S0100000_2.l0).changeCheckEvent();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        BottomSingleChoiceDialog bottomSingleChoiceDialog = (BottomSingleChoiceDialog) aLambdaS833S0100000_2.l0;
        return new C1262204q1(bottomSingleChoiceDialog.itemsData, bottomSingleChoiceDialog.onItemClickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) ((ResourceLoadingController.LoadingDialog) aLambdaS833S0100000_2.l0).findViewById(R.id._0_r_res_0x7f0ab167);
    }

    public static /* bridge */ /* synthetic */ Object invoke$502(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoItemAdapter.VideoItemViewHolder) aLambdaS833S0100000_2.l0).a, R.id.b3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$503(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoItemAdapter.VideoItemViewHolder) aLambdaS833S0100000_2.l0).a, R.id.nhz);
    }

    public static /* bridge */ /* synthetic */ Object invoke$507(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity appbrandOpenDocumentActivity = (com.tt.miniapp.base.file.document.AppbrandOpenDocumentActivity) aLambdaS833S0100000_2.l0;
        return new AppbrandOpenDocumentActivity.MoreActionDialog(appbrandOpenDocumentActivity, appbrandOpenDocumentActivity, R.style.microapp_m_OpenDocMoreActionDialog);
    }

    public static /* bridge */ /* synthetic */ Object invoke$508(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new VideoBgPlayControlPlugin((VideoBgPlayWindow) aLambdaS833S0100000_2.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((RecommendKeywordView) aLambdaS833S0100000_2.l0, R.id._2i9_res_0x7f0ab97d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((StickerSearchBox) aLambdaS833S0100000_2.l0, R.id.btn_clear);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((StickerSearchBox) aLambdaS833S0100000_2.l0, R.id.hhy);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((StickerSearchBox) aLambdaS833S0100000_2.l0, R.id.edit_text);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (WrapLineFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CommonHotWordHistoryView) aLambdaS833S0100000_2.l0, R.id.container);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CommonHotWordHistoryView) aLambdaS833S0100000_2.l0, R.id.title);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((VideoTalkSwitchSceneFragment) aLambdaS833S0100000_2.l0).FV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final HSImageView hSImageView = (HSImageView) aLambdaS833S0100000_2.l0;
        TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.04P0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HSImageView hSImageView2 = hSImageView;
                if (hSImageView2 != null) {
                    hSImageView2.setVisibility(8);
                }
                ViewParent parent = hSImageView.getParent();
                if (parent != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, hSImageView);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity = ((AudienceEndFragmentForVs) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final ClearScreenMsgFoldWidget clearScreenMsgFoldWidget = (ClearScreenMsgFoldWidget) aLambdaS833S0100000_2.l0;
        return new C067R<C061V>(clearScreenMsgFoldWidget) { // from class: X.067L
            @Override // X.C067R
            public final Class<? extends C067Q<C061V>> LIZIZ() {
                return C067M.class;
            }

            @Override // X.C067R
            public final boolean LIZ(C061V param) {
                Intrinsics.checkNotNullParameter(param, "param");
                String str = C1534205sn.LIZ;
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke BcmDevTool exp ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBcmConfig from cache error, throwable: ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        IRoom iRoomMiddlewareRoom;
        DataCenter dataCenter = ((OGCFixedCommentAdapter) aLambdaS833S0100000_2.l0).b;
        if (dataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        } else {
            iRoomMiddlewareRoom = null;
        }
        return SkinHelper.getChangeSkinImageModel(iRoomMiddlewareRoom, 24, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        IRoom iRoomMiddlewareRoom;
        DataCenter dataCenter = ((OGCFixedCommentAdapter) aLambdaS833S0100000_2.l0).b;
        if (dataCenter != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        } else {
            iRoomMiddlewareRoom = null;
        }
        return SkinHelper.getChangeSkinImageModel(iRoomMiddlewareRoom, 25, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((TextView) aLambdaS833S0100000_2.l0).setAlpha(1.0f);
        DialogUIHelper.INSTANCE.updateTitleView((TextView) aLambdaS833S0100000_2.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf(((CommentEditorFullscreenDialog) aLambdaS833S0100000_2.l0).getEditPanel().getTop() + ((CommentEditorFullscreenDialog) aLambdaS833S0100000_2.l0).getEditPanel().getLineHeight());
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求失败 onFailed ");
        Throwable th = (Throwable) aLambdaS833S0100000_2.l0;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求失败 e:");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((ExpandableTextView) aLambdaS833S0100000_2.l0).setMaxLines(UserPublishActiveness.INVALID_VALUE);
        ExpandableTextView expandableTextView = (ExpandableTextView) aLambdaS833S0100000_2.l0;
        expandableTextView.setExpandText(expandableTextView.getOriginText());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求失败 执行失败逻辑  e:");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribe throwable ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("自动领券异常  ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C598790NTu) ((ShopSearchResultTopBarPresenter) aLambdaS833S0100000_2.l0).getQContext().vmOfFragment(C598790NTu.class, ((ShopSearchResultTopBarPresenter) aLambdaS833S0100000_2.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string;
        Bundle extras = ((AuctionAdsActivity) aLambdaS833S0100000_2.l0).getIntent().getExtras();
        if (extras == null || (string = extras.getString("enter_from", "")) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5__res_0x7f0a055e);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C598810NTw) ((WindowSearchResultTopBarPresenter) aLambdaS833S0100000_2.l0).getQContext().vmOfFragment(C598810NTw.class, ((WindowSearchResultTopBarPresenter) aLambdaS833S0100000_2.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((C1812460x9l) aLambdaS833S0100000_2.l0).LIZJ.setVisibility(0);
        C1812460x9l c1812460x9l = (C1812460x9l) aLambdaS833S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1812460x9l.LIZJ, new ACListenerS40S0100000_2(c1812460x9l, 991));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = (Context) aLambdaS833S0100000_2.l0;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return Integer.valueOf(com.bytedance.bdp.bdpbase.util.UIUtils.getBottomNavBarHeight((Activity) context));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5__res_0x7f0a0560);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchSync catch error:");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6a_res_0x7f0a0561);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C693502gU.LIZ("IMGuessFacialFragment-hideLoading", new ALambdaS833S0100000_2((IMGuessFacialFragment) aLambdaS833S0100000_2.l0, BalanceExecutionNormalLow.ID));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).WV();
        ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).PV("back");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Object obj = ((ArrayList) ((Function0) aLambdaS833S0100000_2.l0).invoke()).get(2);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Room) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Object obj = ((ArrayList) ((Function0) aLambdaS833S0100000_2.l0).invoke()).get(3);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Room) obj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C05NM callback = ((BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0).getCallback();
        if (callback != null) {
            callback.onOpen();
        }
        ((BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6c_res_0x7f0a0563);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Activity currentActivity = ((BdpAppContext) aLambdaS833S0100000_2.l0).getCurrentActivity();
        if (currentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveCastFailDialog(currentActivity, (BdpAppContext) aLambdaS833S0100000_2.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity = ((BaseAccountFlowFragment) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            return (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C0X1W.LIZ(((OneKeyLoginBottomView) aLambdaS833S0100000_2.l0).getLoadingDialog());
        ((OneKeyLoginBottomView) aLambdaS833S0100000_2.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic = (BaseSmsLoginInputSmsLogic) aLambdaS833S0100000_2.l0;
        ViewGroup viewGroup = baseSmsLoginInputSmsLogic.M;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.05gM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText = baseSmsLoginInputSmsLogic.f8429O;
                    if (editText != null) {
                        editText.requestFocus();
                    }
                    KeyboardUtils.openKeyboardImplicit(baseSmsLoginInputSmsLogic.f8429O);
                }
            }, baseSmsLoginInputSmsLogic.V0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic = (BaseSmsLoginInputSmsLogic) aLambdaS833S0100000_2.l0;
        ViewGroup viewGroup = baseSmsLoginInputSmsLogic.M;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.05gN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText = baseSmsLoginInputSmsLogic.f8429O;
                    if (editText != null) {
                        editText.requestFocus();
                    }
                    KeyboardUtils.openKeyboardImplicit(baseSmsLoginInputSmsLogic.f8429O);
                }
            }, baseSmsLoginInputSmsLogic.V0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        C0VB8 c0vb8 = ((SmsLoginInputPhonePadDialog) aLambdaS833S0100000_2.l0).phoneNumberModel;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            ((SmsLoginInputPhonePadDialog) aLambdaS833S0100000_2.l0).validateLogin(value);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string;
        Bundle arguments = ((TwoStepAuthListFragment) aLambdaS833S0100000_2.l0).getArguments();
        if (arguments == null || (string = arguments.getString("platform", "")) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6f_res_0x7f0a0566);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6g_res_0x7f0a0567);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        MomentPublishPermissionDialogV2 momentPublishPermissionDialogV2 = (MomentPublishPermissionDialogV2) aLambdaS833S0100000_2.l0;
        Function1<? super String, Unit> function1 = momentPublishPermissionDialogV2.onPublishListener;
        if (function1 != null) {
            momentPublishPermissionDialogV2.handleSelection(5, "", "");
            function1.invoke("click_close_friends_cell");
            momentPublishPermissionDialogV2.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CommentNestedLayout) aLambdaS833S0100000_2.l0, R.id.ebg);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2((CommentNestedLayout) aLambdaS833S0100000_2.l0, 1633));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((CommerceChallengeNestedLayout) aLambdaS833S0100000_2.l0, R.id.ssm);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2((CommerceChallengeNestedLayout) aLambdaS833S0100000_2.l0, 1655));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageShowCallback onFailure ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6h_res_0x7f0a0568);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Activity activity;
        Window window;
        Context context = (Context) aLambdaS833S0100000_2.l0;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mRootView;
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6i_res_0x7f0a0569);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        int i;
        Bundle arguments = ((ContactGuildFragment) aLambdaS833S0100000_2.l0).getArguments();
        if (arguments != null) {
            i = arguments.getInt("recommend_contact_from_scene");
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        int iIntValue = ((Number) ((ContactGuildFragment) aLambdaS833S0100000_2.l0).g.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return "default";
            }
            return "bind_phone_number";
        }
        return "login";
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C05CR) ((BaseTitlePresenter) aLambdaS833S0100000_2.l0).getQContext().vmOfActivity(C05CR.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((EnterpriseRequestPhoneAuthDialog) aLambdaS833S0100000_2.l0).rootView;
        if (view != null) {
            return (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v3o);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((EnterpriseRequestPhoneAuthDialog) aLambdaS833S0100000_2.l0).rootView;
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v33);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new AnchorShowFlowController(((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).getMAddShowScroll(), ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).getMAddShowDisplayArea(), ((AddAnchorShowDialog) aLambdaS833S0100000_2.l0).mItemDeleteClickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((EnterpriseRequestPhoneAuthDialog) aLambdaS833S0100000_2.l0).rootView;
        if (view != null) {
            return (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v34);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((EnterpriseRequestPhoneAuthDialog) aLambdaS833S0100000_2.l0).rootView;
        if (view != null) {
            return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4h);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (StoryFragmentViewModel) ViewModelProviders.of((StoryFlowFragment) aLambdaS833S0100000_2.l0).get(StoryFragmentViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C1501005nR) ViewModelProviders.of((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).get(C1501005nR.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1501005nR) ViewModelProviders.of(fragmentActivity).get(C1501005nR.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1501005nR) ViewModelProviders.of(fragmentActivity).get(C1501005nR.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((DownloadingAdapter) aLambdaS833S0100000_2.l0).x;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C1501005nR) ViewModelProviders.of(fragmentActivity).get(C1501005nR.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((BaseFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5m);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity = ((BaseFragment) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            return (C1501005nR) ViewModelProviders.of(activity).get(C1501005nR.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((BaseFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((DownloadedFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.duy);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((DownloadedFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gfc);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((DownloadedFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c0k);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((DownloadedFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c0i);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((DownloadedFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c0j);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((DownloadingFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ge0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final Context contextRequireContext = ((FlashMobDetailBottomSheet) aLambdaS833S0100000_2.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new RecyclerView(contextRequireContext, attributeSet, i) { // from class: X.05VE
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailRecyclerView", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextRequireContext, attributeSet, i);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                GridLayoutManager gridLayoutManager = new GridLayoutManager(contextRequireContext, 3);
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.05VF
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i2) {
                        Integer numValueOf;
                        RecyclerView.Adapter adapter = getAdapter();
                        if (adapter != null) {
                            numValueOf = Integer.valueOf(adapter.getItemViewType(i2));
                            if (numValueOf == null || numValueOf.intValue() != 0) {
                            }
                            return 1;
                        }
                        numValueOf = null;
                        if (numValueOf == null || numValueOf.intValue() != 3) {
                            return 3;
                        }
                        return 1;
                    }
                });
                addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05S2
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        int i2;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getAdapter() == null) {
                            super.getItemOffsets(outRect, view, parent, state);
                            return;
                        }
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        int iDp2px = UnitUtils.dp2px(1.5d);
                        int iDp2px2 = UnitUtils.dp2px(0.5d);
                        int i3 = iDp2px2 * 2;
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        if (adapter.getItemViewType(0) == 1) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        RecyclerView.Adapter adapter2 = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter2);
                        int itemViewType = adapter2.getItemViewType(childAdapterPosition);
                        if (itemViewType != 0 && itemViewType != 3) {
                            super.getItemOffsets(outRect, view, parent, state);
                            return;
                        }
                        int i4 = (childAdapterPosition - i2) % 3;
                        if (i4 != 0) {
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    return;
                                }
                                outRect.set(iDp2px2, 0, 0, iDp2px);
                                return;
                            }
                            outRect.set(i3, 0, i3, iDp2px);
                            return;
                        }
                        outRect.set(0, 0, iDp2px2, iDp2px);
                    }
                });
                addOnScrollListener(new ASListenerS0S0100000_2(this, 3));
                setLayoutManager(gridLayoutManager);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context contextRequireContext = ((FlashMobDetailBottomSheet) aLambdaS833S0100000_2.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new C1379405Lh(contextRequireContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (FollowingGroupSelectViewModel) ViewModelProviders.of((FollowGroupSelectActivity) aLambdaS833S0100000_2.l0).get(FollowingGroupSelectViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS833S0100000_2.l0;
        if (fragmentActivity != null) {
            return (FollowingGroupSelectViewModel) ViewModelProviders.of(fragmentActivity).get(FollowingGroupSelectViewModel.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final Context contextRequireContext = ((QuestionAnswerDetailBottomSheet) aLambdaS833S0100000_2.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new RecyclerView(contextRequireContext, attributeSet, i) { // from class: X.05VC
            @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailRecyclerView", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextRequireContext, attributeSet, i);
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                GridLayoutManager gridLayoutManager = new GridLayoutManager(contextRequireContext, 3);
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.05VD
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i2) {
                        RecyclerView.Adapter adapter = getAdapter();
                        if (adapter != null && adapter.getItemViewType(i2) == 0) {
                            return 1;
                        }
                        return 3;
                    }
                });
                addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05S3
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getAdapter() == null) {
                            super.getItemOffsets(outRect, view, parent, state);
                            return;
                        }
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        int iDp2px = UnitUtils.dp2px(1.0d);
                        int i2 = iDp2px / 2;
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        if (adapter.getItemViewType(childAdapterPosition) == 0) {
                            int i3 = childAdapterPosition % 3;
                            if (i3 != 0) {
                                if (i3 != 1) {
                                    if (i3 == 2) {
                                        outRect.set(i2, 0, 0, iDp2px);
                                        return;
                                    }
                                    return;
                                }
                                outRect.set(i2, 0, i2, iDp2px);
                                return;
                            }
                            outRect.set(0, 0, i2, iDp2px);
                            return;
                        }
                        super.getItemOffsets(outRect, view, parent, state);
                    }
                });
                setLayoutManager(gridLayoutManager);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context contextRequireContext = ((QuestionAnswerDetailBottomSheet) aLambdaS833S0100000_2.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new C05M1(contextRequireContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        QuestionAnswerDetailItemHolder questionAnswerDetailItemHolder = (QuestionAnswerDetailItemHolder) aLambdaS833S0100000_2.l0;
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(questionAnswerDetailItemHolder.a, R.color.BGInputReverse));
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FollowingCleanActivity activity = (FollowingCleanActivity) aLambdaS833S0100000_2.l0;
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (FollowingCleanViewModel) ViewModelProviders.of(activity).get(FollowingCleanViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Bundle extras;
        String string;
        Intent intent = ((RedPacketActivity) aLambdaS833S0100000_2.l0).getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("from", "")) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Bundle extras;
        String string;
        Intent intent = ((RedPacketActivityNewStyle) aLambdaS833S0100000_2.l0).getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("from", "")) == null) {
            return "";
        }
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FrameLayout frameLayout = ((EditFastReplyDialogActivity) aLambdaS833S0100000_2.l0).g;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (IMChatMenuViewModel) ViewModelProviders.of((IMChatMenuMainActivity) aLambdaS833S0100000_2.l0).get(IMChatMenuViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity = ((IMChatMenuMainFragment) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            return (IMChatMenuViewModel) ViewModelProviders.of(activity).get(IMChatMenuViewModel.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((F2fGroupEnterFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4__res_0x7f0a90bb);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((F2fGroupEnterFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._37h_res_0x7f0ac3a3);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = ((F2fGroupEnterFragment) aLambdaS833S0100000_2.l0).getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._38k_res_0x7f0ac3ce);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View)) {
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        SharedAlbumDetailFragment sharedAlbumDetailFragment = new SharedAlbumDetailFragment();
        sharedAlbumDetailFragment.setArguments(((SharedAlbumDetailActivity) aLambdaS833S0100000_2.l0).getIntent().getExtras());
        return sharedAlbumDetailFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        GroupEnterLimitFragment groupEnterLimitFragment = new GroupEnterLimitFragment();
        groupEnterLimitFragment.setArguments(((GroupEnterLimitActivity) aLambdaS833S0100000_2.l0).getIntent().getExtras());
        return groupEnterLimitFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog = (IMNewShootTogetherDetailDialog) aLambdaS833S0100000_2.l0;
        InterfaceC1250704oA interfaceC1250704oA = iMNewShootTogetherDetailDialog.actionCallback;
        if (interfaceC1250704oA != null) {
            interfaceC1250704oA.LIZJ(new ALambdaS833S0100000_2(iMNewShootTogetherDetailDialog, 291));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ImPictureMsgMockFragment fragment = (ImPictureMsgMockFragment) aLambdaS833S0100000_2.l0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (PictureMockViewModel) new ViewModelProvider(fragment).get(PictureMockViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (OtherPublicGroupViewModel) ViewModelProviders.of((OtherPublicGroupActivity) aLambdaS833S0100000_2.l0).get(OtherPublicGroupViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((SelfFansGroupListFragment) aLambdaS833S0100000_2.l0).IV().ql1();
        ((SelfFansGroupListFragment) aLambdaS833S0100000_2.l0).IV().ol1();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((OperationBannerAdapter.OperationItemViewHolder) aLambdaS833S0100000_2.l0).a.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1372205In.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        final OperationBannerAdapter operationBannerAdapter = (OperationBannerAdapter) aLambdaS833S0100000_2.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, new Handler.Callback() { // from class: X.05dK
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message it) {
                Intrinsics.checkNotNullParameter(it, "it");
                int currentPosition = operationBannerAdapter.a.getCurrentPosition();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play next ");
                int i = currentPosition + 1;
                sb.append(i);
                IMLog.LIZ(StringBuilderCache.release(sb));
                operationBannerAdapter.a.smoothScrollToPosition(i % UserPublishActiveness.INVALID_VALUE);
                OperationBannerAdapter operationBannerAdapter2 = operationBannerAdapter;
                long j = operationBannerAdapter2.d;
                operationBannerAdapter2.d = j;
                QmiHandler.removeMessages2((Handler) operationBannerAdapter2.c.getValue(), 0);
                ((Handler) operationBannerAdapter2.c.getValue()).sendEmptyMessageDelayed(0, j);
            }
        });
        QmiHandler.setName2(transmitHandler, "OperationBannerAdapter$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("travel failed:\n");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS833S0100000_2.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (SelfFansGroupViewModel) ViewModelProviders.of(fragmentActivity).get(SelfFansGroupViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = (Context) aLambdaS833S0100000_2.l0;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (SelfFansGroupViewModel) ViewModelProviders.of(fragmentActivity).get(SelfFansGroupViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1372205In.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((NewOtherGroupViewHolder) aLambdaS833S0100000_2.l0).d;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1381405Mb.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((OtherFansGroupPromptViewHolder) aLambdaS833S0100000_2.l0).itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1381405Mb.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1372205In.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$307(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1372205In.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1372205In.LIZ(fragmentActivity);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C849740XEz c849740XEz = new C849740XEz();
        PreviewCategorySearchFragment previewCategorySearchFragment = (PreviewCategorySearchFragment) aLambdaS833S0100000_2.l0;
        c849740XEz.LLLLJI(CategoryNode.class, new C1433905cc(previewCategorySearchFragment.getMCategoryViewModel(), (CategoryScene) previewCategorySearchFragment.e.getValue()));
        return c849740XEz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C05IM) ViewModelProviders.of((AddKeyWordReplyActivity) aLambdaS833S0100000_2.l0).get(C05IM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C054C) ViewModelProviders.of((TestCreateDelGroupActivity) aLambdaS833S0100000_2.l0).get(C054C.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view_$_findCachedViewById = ((TestCreateDelGroupActivity) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.wn6);
        Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
        return (TabLayout) view_$_findCachedViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view_$_findCachedViewById = ((TestCreateDelGroupActivity) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.znt);
        Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        return (ViewPager) view_$_findCachedViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C0M88) ViewModelProviders.of((TestSendMsgActivity) aLambdaS833S0100000_2.l0).get(C0M88.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view_$_findCachedViewById = ((TestSendMsgActivity) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.wn6);
        Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
        return (TabLayout) view_$_findCachedViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view_$_findCachedViewById = ((TestSendMsgActivity) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.znt);
        Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        return (ViewPager) view_$_findCachedViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((BottomSheetNestedLayoutV2) aLambdaS833S0100000_2.l0, R.id.df6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2((BottomSheetNestedLayoutV2) aLambdaS833S0100000_2.l0, 2978));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        boolean z;
        BottomSheetBehavior<View> bottomSheetBehavior = ((LiveAdPlayableLandingPageDialogFragment) aLambdaS833S0100000_2.l0).mBehavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            bottomSheetBehavior = null;
        }
        if (bottomSheetBehavior.getState() == 4) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C849320XDj) ViewModelProviders.of(((LandscapeSplitMixTabPresenter) aLambdaS833S0100000_2.l0).a).get(C849320XDj.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Paint paint = new Paint();
        LongVideoDownloadButton longVideoDownloadButton = (LongVideoDownloadButton) aLambdaS833S0100000_2.l0;
        paint.setColor(-1);
        paint.setTextSize(13 * longVideoDownloadButton.c);
        paint.setTextAlign(Paint.Align.CENTER);
        return paint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$354(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return (Boolean) callScope.getCallResult().value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1494105mK c1494105mK = ((PoiCommentActivity) aLambdaS833S0100000_2.l0).b;
        if (c1494105mK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1494105mK = null;
        }
        if (!c1494105mK.f) {
            c1494105mK.f = true;
            c1494105mK.Yk1("click_comment_bar_tag", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = ((C1445300nbZ) aLambdaS833S0100000_2.l0).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (PreviewCategoryViewModel) ViewModelProviders.of((FragmentActivity) context).get(PreviewCategoryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Bundle arguments = ((EnterpriseSupplementaryFragment) aLambdaS833S0100000_2.l0).getArguments();
        int i = 10;
        if (arguments != null) {
            i = arguments.getInt("MAX_IMAGE_COUNT", 10);
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Bundle arguments = ((EnterpriseSupplementaryFragment) aLambdaS833S0100000_2.l0).getArguments();
        if (arguments != null) {
            return Boolean.valueOf(arguments.getBoolean("SHOULD_FINISH_ACTIVITY", false));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (EnterpriseSupplementaryViewModel) ViewModelProviders.of((EnterpriseSupplementaryFragment) aLambdaS833S0100000_2.l0).get(EnterpriseSupplementaryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (EnterpriseSupplementaryViewModel) ViewModelProviders.of((ProfileEditEnterpriseVerifyInfoActivity) aLambdaS833S0100000_2.l0).get(EnterpriseSupplementaryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FollowUserButton) aLambdaS833S0100000_2.l0, R.id.ch_);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxAccessibilityUtil duxAccessibilityUtil = DuxAccessibilityUtil.INSTANCE;
        Intrinsics.checkNotNull(textView);
        duxAccessibilityUtil.setButtonAccessibilityDelegate(textView, "");
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Paint paint = new Paint(1);
        paint.setColor(((C05RP) aLambdaS833S0100000_2.l0).b);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1237204lz c1237204lz = new C1237204lz((Context) aLambdaS833S0100000_2.l0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1237204lz, new FrameLayout.LayoutParams(-1, -1));
        return c1237204lz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        PreviewCommonBlockDialog previewCommonBlockDialog = (PreviewCommonBlockDialog) aLambdaS833S0100000_2.l0;
        DialogInterface.OnClickListener onClickListener = previewCommonBlockDialog.mParameter.LJFF;
        if (onClickListener != null) {
            onClickListener.onClick(previewCommonBlockDialog, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DmtTextView dmtTextView = ((C05H6) ((VisualSearchResultMainFragment) aLambdaS833S0100000_2.l0).K.getValue()).d;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final Function0<Unit> function0 = ((AIGCUgcFusionToolsUIScene) aLambdaS833S0100000_2.l0).getUiActions().LJI;
        final ALambdaS833S0100000_2 aLambdaS833S0100000_22 = new ALambdaS833S0100000_2((AIGCUgcFusionToolsUIScene) aLambdaS833S0100000_2.l0, 382);
        return new RecyclerView.OnScrollListener(function0, aLambdaS833S0100000_22) { // from class: X.05Q3
            public final Function0<Unit> a;
            public final Function0<RecyclerView.Adapter<RecyclerView.ViewHolder>> b;
            public boolean c;
            public boolean d;

            public final void LLJJIJIL(LinearLayoutManager linearLayoutManager) {
                if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == this.b.invoke().getItemCount() - 1) {
                    if (!this.d) {
                        if (this.c) {
                            this.a.invoke();
                            return;
                        } else {
                            this.c = true;
                            return;
                        }
                    }
                    return;
                }
                this.c = false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(function0, "onEndReached");
                Intrinsics.checkNotNullParameter(aLambdaS833S0100000_22, "adapterProvider");
                this.a = function0;
                this.b = aLambdaS833S0100000_22;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                LinearLayoutManager linearLayoutManager;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    if (i != 0) {
                        if (i == 1) {
                            this.d = true;
                        }
                    } else {
                        this.d = false;
                        LLJJIJIL(linearLayoutManager);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                LinearLayoutManager linearLayoutManager;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    if ((linearLayoutManager.getOrientation() == 0 && i > 0) || (linearLayoutManager.getOrientation() == 1 && i2 > 0)) {
                        LLJJIJIL(linearLayoutManager);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LightThemeGuideDialogFragment lightThemeGuideDialogFragment = (LightThemeGuideDialogFragment) aLambdaS833S0100000_2.l0;
        lightThemeGuideDialogFragment.useTraditionalMode(lightThemeGuideDialogFragment.getContext());
        ((LightThemeGuideDialogFragment) aLambdaS833S0100000_2.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AppCompatDialog appCompatDialog;
        final View viewFindViewById;
        DialogInterface dialogInterface = (DialogInterface) aLambdaS833S0100000_2.l0;
        if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.05fE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewById.getLayoutParams();
                    View view = viewFindViewById;
                    view.getLayoutParams().height = view.getMeasuredHeight();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AppCompatDialog appCompatDialog;
        final View viewFindViewById;
        DialogInterface dialogInterface = (DialogInterface) aLambdaS833S0100000_2.l0;
        if ((dialogInterface instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialogInterface) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.05fF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewFindViewById.getLayoutParams();
                    View view = viewFindViewById;
                    view.getLayoutParams().height = view.getMeasuredHeight();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DmtSettingSwitch dmtSettingSwitch = ((ManageVideoChapterActivity) aLambdaS833S0100000_2.l0).e;
        if (dmtSettingSwitch != null) {
            C19UD.LIZ.getClass();
            dmtSettingSwitch.setChecked(C19UD.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DmtSettingSwitch dmtSettingSwitch = ((ManageVideoChapterActivity) aLambdaS833S0100000_2.l0).g;
        if (dmtSettingSwitch != null) {
            boolean z = false;
            if (C855730Xaq.LIZJ.LIZ(0, "ds_ai_chapter_show") == 1) {
                z = true;
            }
            dmtSettingSwitch.setChecked(z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        PreviewCommonBlockDialog previewCommonBlockDialog = (PreviewCommonBlockDialog) aLambdaS833S0100000_2.l0;
        DialogInterface.OnClickListener onClickListener = previewCommonBlockDialog.mParameter.LJFF;
        if (onClickListener != null) {
            onClickListener.onClick(previewCommonBlockDialog, 3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewFindViewById = ((SettingBottomPushCheckDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.dhr);
        Intrinsics.checkNotNull(viewFindViewById);
        return (ViewGroup) viewFindViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewFindViewById = ((SettingBottomPushCheckDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.dhg);
        Intrinsics.checkNotNull(viewFindViewById);
        return (ViewGroup) viewFindViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewFindViewById = ((SettingBottomPushSwitchDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.zpm);
        Intrinsics.checkNotNull(viewFindViewById);
        return (ViewGroup) viewFindViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewFindViewById = ((com.ss.android.ugc.aweme.setting.ui.SettingControlItemDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.jqf);
        Intrinsics.checkNotNull(viewFindViewById);
        return (ViewGroup) viewFindViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((ShareBottomListDialog) aLambdaS833S0100000_2.l0).bindView(R.id.x1l, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((ShareBottomListDialog) aLambdaS833S0100000_2.l0).hideSheet();
        ((ShareBottomListDialog) aLambdaS833S0100000_2.l0).onCancelClickListener.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C1412605Yb) ViewModelProviders.of((CoCreatorEditActivity) aLambdaS833S0100000_2.l0).get(C1412605Yb.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ExcludeSearchFragment excludeSearchFragment = (ExcludeSearchFragment) aLambdaS833S0100000_2.l0;
        ExcludeAdapter excludeAdapter = new ExcludeAdapter(excludeSearchFragment, "search", new ALambdaS991S0100000_2(excludeSearchFragment, 13), null);
        excludeAdapter.setShowFooter(true);
        return excludeAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C1389190m94) ViewModelProviders.of(((PaymentSettingConnectHistoryDialog) aLambdaS833S0100000_2.l0).getFragmentActivity()).get(C1389190m94.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return LayoutInflater.from((FragmentActivity) aLambdaS833S0100000_2.l0).inflate(R.layout.__res_0x7f0d20dd, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return LayoutInflater.from((FragmentActivity) aLambdaS833S0100000_2.l0).inflate(R.layout.__res_0x7f0d20dd, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        TagStickerController tagStickerController = ((CustomTagContainerView) aLambdaS833S0100000_2.l0).a;
        C1G4J.LJII(tagStickerController.f12886t, tagStickerController.LJIJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CustomTagContainerView customTagContainerView = (CustomTagContainerView) aLambdaS833S0100000_2.l0;
        return new C05L3(customTagContainerView, new ALambdaS833S0100000_2(customTagContainerView, 415));
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context contextRequireContext = ((com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailBottomSheet) aLambdaS833S0100000_2.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new C1379505Li(contextRequireContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        FlashMobDetailItemHolder flashMobDetailItemHolder = (FlashMobDetailItemHolder) aLambdaS833S0100000_2.l0;
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(flashMobDetailItemHolder.a, R.color.BGInputReverse));
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        QLiveData<Boolean> qLiveData;
        C1311360k7X c1311360k7X = (C1311360k7X) aLambdaS833S0100000_2.l0;
        if (c1311360k7X != null && (qLiveData = c1311360k7X.e) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((C1396460mKn) aLambdaS833S0100000_2.l0).getUiActions().LIZJ.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((C1396460mKn) aLambdaS833S0100000_2.l0).getUiActions().LIZ.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((CoverEditOperateScene) aLambdaS833S0100000_2.l0).getUiActions().LJFF.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((CoverTextRootScene) aLambdaS833S0100000_2.l0).LLJJIJIL();
        KeyboardUtils.dismissKeyboard(((CoverTextRootScene) aLambdaS833S0100000_2.l0).f13259m);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C05L1 c05l1 = (C05L1) aLambdaS833S0100000_2.l0;
        return new C05L3(c05l1, new ALambdaS833S0100000_2(c05l1, 435));
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FrameLayout frameLayout = new FrameLayout(((InfiniEditTextPanelBottomAreaScene) aLambdaS833S0100000_2.l0).getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((InfiniEditTextPanelBottomAreaScene) aLambdaS833S0100000_2.l0).getUiActions().LJIIIIZZ.invoke("click_button");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewRequireViewById = ((UnifyEditorTopNavigationScene) aLambdaS833S0100000_2.l0).requireViewById(R.id._3s0_res_0x7f0ac15b);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        return (ViewGroup) viewRequireViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewRequireViewById = ((UnifyEditorTopNavigationScene) aLambdaS833S0100000_2.l0).requireViewById(R.id._3s2_res_0x7f0ac15d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        return (ViewGroup) viewRequireViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((DMTBottomListDialog) aLambdaS833S0100000_2.l0).bindView(R.id.ba_, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((DMTBottomListDialog) aLambdaS833S0100000_2.l0).hideSheet();
        ((DMTBottomListDialog) aLambdaS833S0100000_2.l0).onCancelClickListener.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DMTBottomListDialog dMTBottomListDialog = (DMTBottomListDialog) aLambdaS833S0100000_2.l0;
        View viewBindView = dMTBottomListDialog.bindView(R.id.bba, new ALambdaS833S0100000_2(dMTBottomListDialog, 447));
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.view.View");
        return viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewGroup viewGroup = ((PreviewBeautyWidget) aLambdaS833S0100000_2.l0).containerView;
        if (viewGroup != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gax);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DMTBottomListDialog dMTBottomListDialog = (DMTBottomListDialog) aLambdaS833S0100000_2.l0;
        View viewBindView = dMTBottomListDialog.bindView(R.id.bbb, new ALambdaS833S0100000_2(dMTBottomListDialog, 449));
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.ImageView");
        return (ImageView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((DMTBottomListDialog) aLambdaS833S0100000_2.l0).bindView(R.id.bbc, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((DMTBottomListDialog) aLambdaS833S0100000_2.l0).bindView(R.id.bbe, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        return (DmtTextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((BottomSheetNestedLayout) aLambdaS833S0100000_2.l0, R.id._4pk_res_0x7f0ac71b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2((BottomSheetNestedLayout) aLambdaS833S0100000_2.l0, 4373));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C1499105n8) ViewModelProviders.of((WatchLaterFinishedActivity) aLambdaS833S0100000_2.l0).get(C1499105n8.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = ((PreviewConfirmReplayWidget) aLambdaS833S0100000_2.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new ReplayConfirmDialog(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (C1499105n8) ViewModelProviders.of((WatchLaterListActivity) aLambdaS833S0100000_2.l0).get(C1499105n8.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (WatchLaterRecommendVM) ViewModelProviders.of((WatchLaterListActivity) aLambdaS833S0100000_2.l0).get(WatchLaterRecommendVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity;
        boolean z = C1987907jm.LIZ;
        if (!C1987907jm.LIZ || (activity = ((BasePanelFragment) aLambdaS833S0100000_2.l0).getActivity()) == null) {
            return null;
        }
        return (WatchLaterRecommendVM) ViewModelProviders.of(activity).get(WatchLaterRecommendVM.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((FamiliarBottomListDialog) aLambdaS833S0100000_2.l0).bindView(R.id.h7m, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((FamiliarBottomListDialog) aLambdaS833S0100000_2.l0).hideSheet();
        ((FamiliarBottomListDialog) aLambdaS833S0100000_2.l0).onCancelClickListener.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return Integer.valueOf(((DynamicRecordGestureLayout) aLambdaS833S0100000_2.l0).getTopY() + AVScreenAdaptPresenter.LIZ.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        BottomMultipleChoiceDialog bottomMultipleChoiceDialog = (BottomMultipleChoiceDialog) aLambdaS833S0100000_2.l0;
        return new C1279004sj(bottomMultipleChoiceDialog.itemsData, new ALambdaS833S0100000_2(bottomMultipleChoiceDialog, 492));
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomMultipleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.f2u, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomMultipleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.r_v_res_0x7f0a786e, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomMultipleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.bbd, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomMultipleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.bbe, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomSingleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.f2u, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        return (RecyclerView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlcAsyncImageElementView#onDraw method happened exception,msg:");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomSingleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.bbd, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$501(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewBindView = ((BottomSingleChoiceDialog) aLambdaS833S0100000_2.l0).bindView(R.id.bbe, null);
        Intrinsics.checkNotNull(viewBindView, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewBindView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$505(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Paint paint = new Paint();
        Context context = (Context) aLambdaS833S0100000_2.l0;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(C05BW.LIZIZ(context, 1.0f));
        return paint;
    }

    public static /* bridge */ /* synthetic */ Object invoke$506(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return (AnonymousClass0253) new ViewModelProvider((VisitorProfileFragment) aLambdaS833S0100000_2.l0).get(AnonymousClass0253.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        InterfaceC1466620o9x interfaceC1466620o9xX3 = ((FullScreenOpenPanel) aLambdaS833S0100000_2.l0).X3();
        if (interfaceC1466620o9xX3 != null) {
            interfaceC1466620o9xX3.onPanelCancel();
        }
        ((FullScreenOpenPanel) aLambdaS833S0100000_2.l0).o = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = ((C1438930nRI) aLambdaS833S0100000_2.l0).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new ResourceLoadingController(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBrightnessAutoMode, failed due to: ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEnvBrightnessValue, failed due to: ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSystemValue, failed due to: ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTag onUpdateProp happen error,message is ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        final TokenLoginDialogFragment tokenLoginDialogFragment = (TokenLoginDialogFragment) aLambdaS833S0100000_2.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.05dU
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 100) {
                        TokenLoginDialogFragment tokenLoginDialogFragment2 = tokenLoginDialogFragment;
                        int i = tokenLoginDialogFragment2.time;
                        if (i > 0) {
                            tokenLoginDialogFragment2.time = i - 1;
                            tokenLoginDialogFragment2.setCancelBtnText(i);
                            tokenLoginDialogFragment.startTiming();
                        } else {
                            tokenLoginDialogFragment2.dismiss();
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TokenLoginDialogFragment$handler$2_invoke");
        return (HandlerC1439305dU) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((C1131204Nv) aLambdaS833S0100000_2.l0).LIZ.get();
        if (view != null) {
            view.setBackground(new ColorDrawable(((C1131204Nv) aLambdaS833S0100000_2.l0).LJFF));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTagGroup onUpdateProp happen error,message is ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_STOP_ROOM_WITHOUT_RELEASE_PLAYER;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ROOM_DISPOSE_CONTEXT;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_ACTIVITY_CREATED;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_START;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_STOP;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        RoomStateChangeLifecycle roomStateChangeLifecycle = RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE;
        c1120404Jr.getClass();
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_STATE_CHANGE;
        liveRoomNewState.setRoomStateChangeLifecycle(roomStateChangeLifecycle);
        c1132404Oh.transition(liveRoomNewState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        RoomStateChangeLifecycle roomStateChangeLifecycle = RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE;
        c1120404Jr.getClass();
        LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_STATE_CHANGE;
        liveRoomNewState.setRoomStateChangeLifecycle(roomStateChangeLifecycle);
        c1132404Oh.transition(liveRoomNewState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createRequestBstMonitor: catch exception, error msg: ");
        sb.append(((Throwable) aLambdaS833S0100000_2.l0).getMessage());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_ROOM_DATA_CHANGED;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_ATTACH;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_START;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_RESUME;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_PAUSE;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
        C04Q9 c04q9 = LiveSessionState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_STOP;
        c04q9.getClass();
        liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((InterfaceC272480AfL) ((C1161304Zk) aLambdaS833S0100000_2.l0).LIZ(InterfaceC272480AfL.class)).iA();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C04MP c04mp;
        C04IW c04iwLIZJ = C04IU.LIZJ((C1116204Ib) aLambdaS833S0100000_2.l0);
        if (c04iwLIZJ != null && (c04mp = c04iwLIZJ.LJI) != null) {
            c04mp.LJJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (!C271460Adh.LJ()) {
            ((List) aLambdaS833S0100000_2.l0).add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.04Zb
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "LiveSessionLoggerInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("RoomSessionTaskConst_SessionInitProviderAndExtraTask");
                    return arrayList;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() {
                    C271670Ae2 c271670Ae2;
                    C271890AeO c271890AeO = (C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data");
                    try {
                        c271670Ae2 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com.log3.ses.tas.LiveSessionLoggerInitTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        c271670Ae2 = null;
                    }
                    if (!LJI().LJIILLIIL) {
                        C271450Adg.LIZ(LJI(), c271670Ae2, c271890AeO, LJI().LJIILJJIL.getString("live.intent.extra.ENTER_LIVE_SOURCE"), c271890AeO.LIZJ);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveMessageWithPerf liveMessageWithPerf = ((C1117104Ik) aLambdaS833S0100000_2.l0).b;
        if (liveMessageWithPerf.LIZIZ) {
            liveMessageWithPerf.LIZ.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (!C271460Adh.LJ()) {
            ((List) aLambdaS833S0100000_2.l0).add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.04Za
                @Override // X.InterfaceC2270431Dn4
                public final String taskID() {
                    return "LiveSessionEcomParamsInitTask";
                }

                @Override // X.InterfaceC2270431Dn4
                public final LiveTaskType taskType() {
                    return LiveTaskType.MAIN;
                }

                @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
                public final List<String> LIZLLL() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("RoomSessionTaskConst_SessionInitProviderAndExtraTask");
                    return arrayList;
                }

                @Override // X.InterfaceC2270431Dn4
                public final void run() throws JSONException {
                    JSONObject jSONObject;
                    C271890AeO c271890AeO = (C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data");
                    Bundle bundle = LJI().LJIILJJIL;
                    try {
                        String string = bundle.getString("ecom_live_params", null);
                        if (string != null && string.length() > 0) {
                            c271890AeO.LIZJ.putString("ecom_live_params", string);
                        }
                        String string2 = c271890AeO.LIZJ.getString("ecom_live_params");
                        if (!StringUtils.isEmpty(string2)) {
                            jSONObject = new JSONObject(string2);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        String string3 = bundle.getString("shop_guide_id", "");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("shop_guide_id", string3);
                        if (!jSONObject.has("pass_through_log_data")) {
                            jSONObject.put("pass_through_log_data", jSONObject2);
                        } else if (jSONObject.optJSONObject("pass_through_log_data") != null && (jSONObject.optJSONObject("pass_through_log_data") instanceof JSONObject) && string3 != null && !string3.isEmpty()) {
                            jSONObject.optJSONObject("pass_through_log_data").put("shop_guide_id", string3);
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 0) {
                            c271890AeO.LIZJ.putString("ecom_live_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.eco.ses.eco33", "inecp", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((List) ((Ref.ObjectRef) aLambdaS833S0100000_2.l0).element).add(new C0BC0<C1161304Zk, LiveContext>() { // from class: X.04T8
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "PrepareSmoothBitmapInitTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                if (LJI().LJIIIZ.booleanValue() && C1126204Lx.LIZ.getValue().booleanValue() && C04MA.LIZ.getValue().LIZJ() && LJI().LJIILJJIL != null) {
                    C2273021DrF.b.attachToRoom("SmoothEnterFrameBitmap", new AObjectS8S0000100_22(LJI().LJIILJJIL.getLong("live.intent.extra.ROOM_ID", 0L), 1));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
        if (iGiftServiceExternal != null) {
            ViewOnClickListenerC1352705Ba viewOnClickListenerC1352705Ba = (ViewOnClickListenerC1352705Ba) aLambdaS833S0100000_2.l0;
            iGiftServiceExternal.openGiftEffectConfigurationDialog(viewOnClickListenerC1352705Ba.o, Boolean.valueOf(viewOnClickListenerC1352705Ba.p), Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
        if (c06w1LJIIIZ != null) {
            c06w1LJIIIZ.nB0(((ParticipateHourRankSettingItem) aLambdaS833S0100000_2.l0).o);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((CommentExpandableTextView) aLambdaS833S0100000_2.l0).setMaxLines(UserPublishActiveness.INVALID_VALUE);
        CommentExpandableTextView commentExpandableTextView = (CommentExpandableTextView) aLambdaS833S0100000_2.l0;
        if (!commentExpandableTextView.k) {
            commentExpandableTextView.setExpandText(commentExpandableTextView.getOriginText());
        }
        Function0<Unit> clickExpandListener = ((CommentExpandableTextView) aLambdaS833S0100000_2.l0).getClickExpandListener();
        if (clickExpandListener != null) {
            clickExpandListener.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1141104Rq.LIZ(((ToolbarStatObserver) aLambdaS833S0100000_2.l0).a).cn1().LIZLLL(new ToolbarLoadTimeStatsVM());
        ToolbarLoadTimeStatsVM.Companion.LIZIZ(C1141104Rq.LIZ(((ToolbarStatObserver) aLambdaS833S0100000_2.l0).a)).Oz0("room_init");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ArrayList arrayList = new ArrayList();
        LiveRoomFeedbackWidget liveRoomFeedbackWidget = (LiveRoomFeedbackWidget) aLambdaS833S0100000_2.l0;
        arrayList.add(new InnerFeedbackConfig(liveRoomFeedbackWidget.a, liveRoomFeedbackWidget.dataCenter));
        arrayList.add(new PreviewFeedbackConfig(liveRoomFeedbackWidget.a, liveRoomFeedbackWidget.dataCenter));
        if (C04WB.LIZ.getValue().booleanValue()) {
            arrayList.add(new InnerFeedbackWithMessageConfig(liveRoomFeedbackWidget.a, liveRoomFeedbackWidget.dataCenter));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        InnerFeedbackConfig innerFeedbackConfig = (InnerFeedbackConfig) aLambdaS833S0100000_2.l0;
        if (innerFeedbackConfig.LIZLLL(innerFeedbackConfig.LIZ.LJIIL) != null) {
            InnerFeedbackConfig innerFeedbackConfig2 = (InnerFeedbackConfig) aLambdaS833S0100000_2.l0;
            RoomSession roomSession = innerFeedbackConfig2.LIZ;
            return new FeedbackCommonObserver(innerFeedbackConfig2, new C904080ZRz(roomSession.LJIIL, roomSession.LJIILJJIL), innerFeedbackConfig2.LIZIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Room room;
        DataCenter dataCenter = ((InnerFeedbackWithMessageConfig) aLambdaS833S0100000_2.l0).LIZIZ;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            long roomId = room.getRoomId();
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            C904080ZRz c904080ZRz = new C904080ZRz(roomId, ownerUserIdString);
            InnerFeedbackWithMessageConfig innerFeedbackWithMessageConfig = (InnerFeedbackWithMessageConfig) aLambdaS833S0100000_2.l0;
            return new FeedbackWithMessageService(innerFeedbackWithMessageConfig, c904080ZRz, innerFeedbackWithMessageConfig.LIZIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        PreviewFeedbackConfig previewFeedbackConfig = (PreviewFeedbackConfig) aLambdaS833S0100000_2.l0;
        if (previewFeedbackConfig.LIZLLL(previewFeedbackConfig.LIZ.LJIIL) != null) {
            PreviewFeedbackConfig previewFeedbackConfig2 = (PreviewFeedbackConfig) aLambdaS833S0100000_2.l0;
            RoomSession roomSession = previewFeedbackConfig2.LIZ;
            return new FeedbackCommonObserver(previewFeedbackConfig2, new C904080ZRz(roomSession.LJIIL, roomSession.LJIILJJIL), previewFeedbackConfig2.LIZIZ);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        CommentReplyListView commentReplyListView = (CommentReplyListView) aLambdaS833S0100000_2.l0;
        commentReplyListView.s.invoke();
        ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119820), 0);
        GamePromoteCommentViewModel gamePromoteCommentViewModel = commentReplyListView.f;
        if (gamePromoteCommentViewModel != null && (interfaceC1162204ZtBl1 = gamePromoteCommentViewModel.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        try {
            ((CutPriceFragment) aLambdaS833S0100000_2.l0).dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.cutprice.CutPriceFragment$initView$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        int height;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activityFindActivity = ECHybridExtensionsKt.findActivity((Context) aLambdaS833S0100000_2.l0);
        if (activityFindActivity != null && (window = activityFindActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
        } else {
            height = UserPublishActiveness.INVALID_VALUE;
        }
        return Integer.valueOf(height);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return Integer.valueOf(PluginResourcesKt.pluginContext(((AbsECWindowPresenter) aLambdaS833S0100000_2.l0).getQContext().context(), true).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070544));
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return Integer.valueOf(StatusBarUtils.getStatusBarHeight(((AbsECWindowPresenter) aLambdaS833S0100000_2.l0).getQContext().context()) + PluginResourcesKt.pluginContext(((AbsECWindowPresenter) aLambdaS833S0100000_2.l0).getQContext().context(), true).getResources().getDimensionPixelSize(R.dimen.__res_0x7f070545));
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = ((ECWindowDialogStyleRootPresenter) aLambdaS833S0100000_2.l0).getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return Integer.valueOf(ResourcesCompat.getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f060b5b, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AppCompatImageView appCompatImageView = new AppCompatImageView(PluginResourcesKt.pluginContext(((ECWindowDialogStyleRootPresenter) aLambdaS833S0100000_2.l0).getQContext().context(), true));
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        ((ECWindowDialogStyleRootPresenter) aLambdaS833S0100000_2.l0).getClass();
        appCompatImageView.setImageResource(R.drawable.__res_0x7f081aae);
        return appCompatImageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = ((ECWindowRootPresenter) aLambdaS833S0100000_2.l0).getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return Integer.valueOf(ResourcesCompat.getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f060b5b, null));
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Throwable {
        ViewGroup viewGroup = (ViewGroup) ((ECWindowSecondaryHeadPresenter) aLambdaS833S0100000_2.l0).i.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ECWindowSecondaryHeadPresenter) aLambdaS833S0100000_2.l0).getView().getContext()), R.layout.__res_0x7f0d0f1a, (ViewGroup) ((ECWindowSecondaryHeadPresenter) aLambdaS833S0100000_2.l0).i.getValue(), true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context context = ((AvCallPanelContainer) aLambdaS833S0100000_2.l0).LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        final Activity activity = (Activity) context;
        final TextView textView = ((AvCallPanelContainer) aLambdaS833S0100000_2.l0).LJIILLIIL;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callDurationTextView");
            textView = null;
        }
        TransmitHandler transmitHandler = new TransmitHandler(activity, textView) { // from class: X.05dS
            public final WeakReference<Activity> r;
            public final WeakReference<TextView> s;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                String str;
                TextView textView2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 10001) {
                    Object obj = msg.obj;
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (this.r.get() != null && str != null && str.length() > 0 && (textView2 = this.s.get()) != null) {
                        textView2.setText(str);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(textView, "textView");
                this.r = new WeakReference<>(activity);
                this.s = new WeakReference<>(textView);
            }
        };
        QmiHandler.setName2(transmitHandler, "AvCallPanelContainer$handler$2_invoke");
        return (HandlerC1439105dS) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string;
        String string2;
        Pair[] pairArr = new Pair[2];
        Bundle arguments = ((InterestBaseFragment) aLambdaS833S0100000_2.l0).getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_method", "")) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("enter_method", string);
        Bundle arguments2 = ((InterestBaseFragment) aLambdaS833S0100000_2.l0).getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("previous_page", "")) != null) {
            str = string2;
        }
        pairArr[1] = TuplesKt.to("previous_page", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string;
        Context context = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).getContext();
        Context context2 = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).getContext();
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f113f10);
        } else {
            string = null;
        }
        C1745020vOz.LJIIIIZZ(context, string, 0, 12);
        FragmentActivity activity = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        try {
            ((LuckyCatPopupFragment) aLambdaS833S0100000_2.l0).dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.po.LuckyCatPopupFragment$close$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(final ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C05NM callback = ((BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0).getCallback();
        if (callback != null) {
            callback.LIZIZ();
        }
        if (((BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0).getLuckyPendantLocation() == null) {
            ((BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0).dismiss();
            C05NM callback2 = ((BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0).getCallback();
            if (callback2 != null) {
                callback2.LIZ();
            }
        } else {
            BaseLuckyActivationDialog baseLuckyActivationDialog = (BaseLuckyActivationDialog) aLambdaS833S0100000_2.l0;
            baseLuckyActivationDialog.showDialogCloseAnimation(baseLuckyActivationDialog.getContainerView(), new AnimatorListenerAdapter() { // from class: X.05NL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ((BaseLuckyActivationDialog) this.a.l0).dismiss();
                    C05NM callback3 = ((BaseLuckyActivationDialog) this.a.l0).getCallback();
                    if (callback3 != null) {
                        callback3.LIZ();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C19MD) aLambdaS833S0100000_2.l0).c, R.id.kk0)).setTypeface(Typeface.defaultFromStyle(1));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C19MD) aLambdaS833S0100000_2.l0).c, R.id.z0q)).setTypeface(Typeface.defaultFromStyle(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedSearchAfterPushingPresenter) aLambdaS833S0100000_2.l0).c, R.id.kk0)).setTypeface(Typeface.defaultFromStyle(1));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FeedSearchAfterPushingPresenter) aLambdaS833S0100000_2.l0).c, R.id.z0q)).setTypeface(Typeface.defaultFromStyle(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AVMediaChooseBaseFragment) aLambdaS833S0100000_2.l0).getClass().getSimpleName());
        sb.append('_');
        sb.append(((AVMediaChooseBaseFragment) aLambdaS833S0100000_2.l0).hashCode());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewMusicDiscoveryFragment) aLambdaS833S0100000_2.l0).requireView(), R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(((NewMusicDiscoveryFragment) aLambdaS833S0100000_2.l0).getContext());
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2((NewMusicDiscoveryFragment) aLambdaS833S0100000_2.l0, 1542));
        builderCreateDefaultBuilder.setColorMode(0);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        return dmtStatusView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((MusicListFragmentV2) aLambdaS833S0100000_2.l0).getView();
        Intrinsics.checkNotNull(view);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(((MusicListFragmentV2) aLambdaS833S0100000_2.l0).getContext());
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2((MusicListFragmentV2) aLambdaS833S0100000_2.l0, 1544));
        builderCreateDefaultBuilder.setColorMode(0);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        return dmtStatusView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Activity activity = ViewUtils.getActivity(((CmtSearchAndSelectPresenter) aLambdaS833S0100000_2.l0).getView().getContext());
        if (!(activity instanceof FragmentActivity) || activity == null) {
            return null;
        }
        return (FrameLayout) activity.findViewById(R.id.wi_);
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        return Integer.valueOf((int) ((UIUtils.getScreenHeight(((GifEmojiDetailActivity) aLambdaS833S0100000_2.l0).getApplicationContext()) - ScreenUtils.getStatusBarHeight()) - UIUtils.dip2Px(((GifEmojiDetailActivity) aLambdaS833S0100000_2.l0).getApplicationContext(), 152.0f)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(((Context) aLambdaS833S0100000_2.l0).getPackageName());
        sb.append('/');
        sb.append(R.drawable.__res_0x7f081208);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(((Context) aLambdaS833S0100000_2.l0).getPackageName());
        sb.append('/');
        sb.append(R.drawable.__res_0x7f081209);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string = ((Context) aLambdaS833S0100000_2.l0).getString(R.string.__res_0x7f1156d8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{1}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS833S0100000_2.l0, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Context activity = ((ChooseVideos2FavoritesPanel) aLambdaS833S0100000_2.l0).getActivity();
        if (activity == null) {
            activity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(activity);
        if (fullScreenHeight == 0) {
            fullScreenHeight = 2160;
        }
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(fullScreenHeight * 0.9d));
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS833S0100000_2.l0, R.color.BGInput);
        float fApplyDimension = TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        builderNewBuilder.LIZIZ = fApplyDimension;
        builderNewBuilder.cornersRadius(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((ChooseFavoritesFolderHorizontalAdapter) aLambdaS833S0100000_2.l0).f, R.color.BGInput);
        float fDip2Px = UIUtils.dip2Px(((ChooseFavoritesFolderHorizontalAdapter) aLambdaS833S0100000_2.l0).f, 0.5f);
        builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        builderNewBuilder.LIZIZ = fDip2Px;
        builderNewBuilder.cornersRadius(UIUtils.dip2Px(((ChooseFavoritesFolderHorizontalAdapter) aLambdaS833S0100000_2.l0).f, 4.0f));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        Iterator it = ((ArrayList) OfflineActiveDownloadManager.LJIIZILJ()).iterator();
        long jLJIILIIL = 0;
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            jLJIILIIL += OfflineActiveDownloadManager.LJIILIIL(aweme);
        }
        ((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).h = jLJIILIIL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        Iterator it = ((ArrayList) OfflineActiveDownloadManager.LJIIZILJ()).iterator();
        long jLJIILIIL = 0;
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            jLJIILIIL += OfflineActiveDownloadManager.LJIILIIL(aweme);
        }
        ((OfflineDownloadCenterActivity) aLambdaS833S0100000_2.l0).h = jLJIILIIL;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        DownloadedFragment downloadedFragment = (DownloadedFragment) aLambdaS833S0100000_2.l0;
        downloadedFragment.getClass();
        DownloadingFragment downloadingFragment = new DownloadingFragment();
        FragmentActivity activity = downloadedFragment.getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            fragmentTransactionBeginTransaction.add(R.id.c0d, downloadingFragment);
            fragmentTransactionBeginTransaction.addToBackStack(null);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        OfflineActiveDownloadManager.LJIIJ(CollectionsKt__CollectionsJVMKt.listOf(2));
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Object result = ((Task) aLambdaS833S0100000_2.l0).getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        downLoadUtils.getClass();
        DownLoadUtils.LJI((List) result);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string;
        FragmentActivity activity = ((ChapterListDialogFragment) aLambdaS833S0100000_2.l0).getActivity();
        if (activity != null) {
            ChapterListDialogFragment chapterListDialogFragment = (ChapterListDialogFragment) aLambdaS833S0100000_2.l0;
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = chapterListDialogFragment.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f111185);
            } else {
                string = null;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, activity, string, null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context applicationContext = ((C05K0) aLambdaS833S0100000_2.l0).a.getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AhaUtil.Companion.getClass();
        return DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, C817760Vvn.LJFF(R.string.__res_0x7f112fa7), null, null, 0, false, null, false, 252, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CategoryViewHolder categoryViewHolder = (CategoryViewHolder) aLambdaS833S0100000_2.l0;
        if (categoryViewHolder.b == CategoryScene.GAME) {
            return categoryViewHolder.a.bl1().getValue();
        }
        return categoryViewHolder.a.al1().getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String string;
        CharSequence contentDescription = ((View) aLambdaS833S0100000_2.l0).getContentDescription();
        if (contentDescription == null || contentDescription.length() == 0) {
            View view = (View) aLambdaS833S0100000_2.l0;
            StringBuilder sb = StringBuilderCache.get();
            Object tag = ((View) aLambdaS833S0100000_2.l0).getTag();
            if (tag != null) {
                string = tag.toString();
            } else {
                string = null;
            }
            sb.append(string);
            sb.append(" 按钮");
            view.setContentDescription(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewParent parent;
        BottomSheetBehavior bottomSheetBehaviorFrom = null;
        try {
            View viewFindViewById = ((BaseRoundCornerBottomSheetDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.d0e);
            if (viewFindViewById != null) {
                parent = viewFindViewById.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            bottomSheetBehaviorFrom = BottomSheetBehavior.from((ViewGroup) parent);
            return bottomSheetBehaviorFrom;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.gr.v.BaseRoundCornerBottomSheetDialog$behavior$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return bottomSheetBehaviorFrom;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewParent parent;
        BottomSheetBehavior bottomSheetBehaviorFrom = null;
        try {
            View viewFindViewById = ((ChooseMemberLimitFragment.InnerDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.d0e);
            if (viewFindViewById != null) {
                parent = viewFindViewById.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            bottomSheetBehaviorFrom = BottomSheetBehavior.from((ViewGroup) parent);
            return bottomSheetBehaviorFrom;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.cre44.publc.servicegroup.ChooseMemberLimitFragment$InnerDialog$behavior$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return bottomSheetBehaviorFrom;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((View) aLambdaS833S0100000_2.l0).getContext(), R.color.__res_0x7f060040);
        builderNewBuilder.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        builderNewBuilder.cornersRadius(DuxUnitExtensionKt.LJFF(6));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (C1440830nUM.LIZJ()) {
            Context context = ((PreviewCategoryDialog) aLambdaS833S0100000_2.l0).getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (PreviewCategoryViewModel) C1440830nUM.LIZIZ(null, (FragmentActivity) context, PreviewCategoryViewModel.class);
        }
        Context context2 = ((PreviewCategoryDialog) aLambdaS833S0100000_2.l0).getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (PreviewCategoryViewModel) ViewModelProviders.of((FragmentActivity) context2).get(PreviewCategoryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        float f;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((View) aLambdaS833S0100000_2.l0).getResources(), R.color.__res_0x7f0600f2);
        if (Build.VERSION.SDK_INT > 25) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        builderNewBuilder.LIZIZ = f;
        builderNewBuilder.cornersRadius(DuxUnitExtensionKt.LJFF(6));
        return builderNewBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (C1440830nUM.LIZJ()) {
            Context context = ((PreviewCategoryEditFragment) aLambdaS833S0100000_2.l0).getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (PreviewCategoryViewModel) C1440830nUM.LIZIZ(null, (FragmentActivity) context, PreviewCategoryViewModel.class);
        }
        Context context2 = ((PreviewCategoryEditFragment) aLambdaS833S0100000_2.l0).getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (PreviewCategoryViewModel) ViewModelProviders.of((FragmentActivity) context2).get(PreviewCategoryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS833S0100000_2.l0).getContext();
        FragmentActivity fragmentActivity2 = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            fragmentActivity2 = fragmentActivity;
        } else {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) topActivity;
            }
        }
        return C1381405Mb.LIZ(fragmentActivity2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewParent parent;
        BottomSheetBehavior bottomSheetBehaviorFrom = null;
        try {
            View viewFindViewById = ((BaseRoundCornerBottomSheetDialogFragment.InnerDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.d0e);
            if (viewFindViewById != null) {
                parent = viewFindViewById.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            bottomSheetBehaviorFrom = BottomSheetBehavior.from((ViewGroup) parent);
            return bottomSheetBehaviorFrom;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.BaseRoundCornerBottomSheetDialogFragment$InnerDialog$behavior$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return bottomSheetBehaviorFrom;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((AlertDialog) aLambdaS833S0100000_2.l0).setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((AlertDialog) aLambdaS833S0100000_2.l0);
        Window window = ((AlertDialog) aLambdaS833S0100000_2.l0).getWindow();
        if (window != null) {
            window.setLayout(UnitExtKt.getDp2px(130.0f), UnitExtKt.getDp2px(130.0f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Object value;
        LiveData liveData;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        PreviewWidgetContext previewWidgetContext = (PreviewWidgetContext) ((PreviewCategorySearchFragment) aLambdaS833S0100000_2.l0).d.getValue();
        if (previewWidgetContext == null || (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) == null || (value = interfaceC1162204ZtGl1.getValue()) == null) {
            PreviewCategoryViewModel mCategoryViewModel = ((PreviewCategorySearchFragment) aLambdaS833S0100000_2.l0).getMCategoryViewModel();
            if (mCategoryViewModel != null && (liveData = (LiveData) mCategoryViewModel.f5595m.getValue()) != null) {
                value = liveData.getValue();
            } else {
                value = null;
            }
        }
        if (value == LiveMode.SCREEN_RECORD) {
            return CategoryScene.GAME;
        }
        return CategoryScene.VIDEO;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (C1440830nUM.LIZJ()) {
            Context context = ((PreviewCategorySearchFragment) aLambdaS833S0100000_2.l0).getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (PreviewCategoryViewModel) C1440830nUM.LIZIZ(null, (FragmentActivity) context, PreviewCategoryViewModel.class);
        }
        Context context2 = ((PreviewCategorySearchFragment) aLambdaS833S0100000_2.l0).getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (PreviewCategoryViewModel) ViewModelProviders.of((FragmentActivity) context2).get(PreviewCategoryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        RelationSelectFragment relationSelectFragment = (RelationSelectFragment) aLambdaS833S0100000_2.l0;
        if (relationSelectFragment.d == null) {
            relationSelectFragment.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) relationSelectFragment.d).get(Integer.valueOf(R.id.vw2));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = relationSelectFragment.getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vw2)) != null) {
                relationSelectFragment.d.put(Integer.valueOf(R.id.vw2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        return (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C04A0 c04a0 = new C04A0(((SoloKtvHeaderInfoWidget) aLambdaS833S0100000_2.l0).a);
        SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget = (SoloKtvHeaderInfoWidget) aLambdaS833S0100000_2.l0;
        ImageView imageView = (ImageView) c04a0.LIZ(R.id.back_btn);
        imageView.setEnabled(true);
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(soloKtvHeaderInfoWidget, 3055));
        return c04a0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (C1440830nUM.LIZJ()) {
            Context context = ((PreviewCategorySelectFragment) aLambdaS833S0100000_2.l0).getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (PreviewCategoryViewModel) C1440830nUM.LIZIZ(null, (FragmentActivity) context, PreviewCategoryViewModel.class);
        }
        Context context2 = ((PreviewCategorySelectFragment) aLambdaS833S0100000_2.l0).getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (PreviewCategoryViewModel) ViewModelProviders.of((FragmentActivity) context2).get(PreviewCategoryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        String hint;
        RelationLog.i(((C19313810aT) aLambdaS833S0100000_2.l0).u, "remarkInput onFocusAction invoked");
        AddMateEditText addMateEditText = ((C19313810aT) aLambdaS833S0100000_2.l0).k;
        if (addMateEditText != null && (hint = addMateEditText.getHint()) != null && (!StringsKt__StringsKt.isBlank(hint))) {
            ((C19313810aT) aLambdaS833S0100000_2.l0).k.setText(hint);
        }
        AddMateEditText addMateEditText2 = ((C19313810aT) aLambdaS833S0100000_2.l0).k;
        if (addMateEditText2 != null) {
            addMateEditText2.setHint("");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewRequireViewById = ((PreviewVideoPageScene) aLambdaS833S0100000_2.l0).requireViewById(R.id.uje);
        DmtStatusView dmtStatusView = (DmtStatusView) viewRequireViewById;
        DmtStatusView.Builder builder = new DmtStatusView.Builder(((PreviewVideoPageScene) aLambdaS833S0100000_2.l0).requireActivity());
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "apply(...)");
        return dmtStatusView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        RelativeLayout relativeLayout = new RelativeLayout(((C160T) aLambdaS833S0100000_2.l0).LIZ.getContext());
        C160T c160t = (C160T) aLambdaS833S0100000_2.l0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
        c160t.LIZ.addView(relativeLayout, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS16S0200000_2(c160t, relativeLayout, 874));
        return relativeLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Dialog dialog = ((PublishPermissionDialog) aLambdaS833S0100000_2.l0).getDialog();
        if (dialog != null && dialog.isShowing() && System.currentTimeMillis() - PublishPermissionDialog.showTime > 300) {
            ((PublishPermissionDialog) aLambdaS833S0100000_2.l0).handleSelection("click_blank");
            ((PublishPermissionDialog) aLambdaS833S0100000_2.l0).dismissSafely();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        UserSelectSceneConfig userSelectSceneConfig;
        UserSelectFragment userSelectFragment = (UserSelectFragment) aLambdaS833S0100000_2.l0;
        CommonPanelParams commonPanelParams = userSelectFragment.f;
        if (commonPanelParams != null) {
            userSelectSceneConfig = commonPanelParams.getUserSelectSceneConfig();
        } else {
            userSelectSceneConfig = null;
        }
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2((UserSelectFragment) aLambdaS833S0100000_2.l0, 328);
        C1512405pH c1512405pH = new C1512405pH(userSelectFragment, "list", userSelectSceneConfig);
        aLambdaS886S0100000_2.invoke(c1512405pH);
        UserSelectAdapter userSelectAdapter = new UserSelectAdapter(new C1512305pG(c1512405pH));
        userSelectAdapter.setShowFooter(true);
        return userSelectAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        UserSelectSceneConfig userSelectSceneConfig;
        UserSelectSearchFragment userSelectSearchFragment = (UserSelectSearchFragment) aLambdaS833S0100000_2.l0;
        CommonPanelParams commonPanelParams = userSelectSearchFragment.f;
        if (commonPanelParams != null) {
            userSelectSceneConfig = commonPanelParams.getUserSelectSceneConfig();
        } else {
            userSelectSceneConfig = null;
        }
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2((UserSelectSearchFragment) aLambdaS833S0100000_2.l0, 329);
        C1512405pH c1512405pH = new C1512405pH(userSelectSearchFragment, "search", userSelectSceneConfig);
        aLambdaS886S0100000_2.invoke(c1512405pH);
        UserSelectAdapter userSelectAdapter = new UserSelectAdapter(new C1512305pG(c1512405pH));
        userSelectAdapter.setShowFooter(true);
        return userSelectAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        int value;
        Bundle arguments = ((EnterpriseSupplementaryFragment) aLambdaS833S0100000_2.l0).getArguments();
        if (arguments != null) {
            value = arguments.getInt("SCENE", SCENE.AVATAR.getValue());
        } else {
            value = SCENE.AVATAR.getValue();
        }
        return Integer.valueOf(value);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (C1440830nUM.LIZJ()) {
            Context context = ((C1445390nbi) aLambdaS833S0100000_2.l0).context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (PreviewCategoryViewModel) C1440830nUM.LIZIZ(null, (FragmentActivity) context, PreviewCategoryViewModel.class);
        }
        Context context2 = ((C1445390nbi) aLambdaS833S0100000_2.l0).context;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (PreviewCategoryViewModel) ViewModelProviders.of((FragmentActivity) context2).get(PreviewCategoryViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1402205Ub) aLambdaS833S0100000_2.l0).b, R.id.d1h);
        GradientDrawable gradientDrawable = new GradientDrawable();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources(), R.color.__res_0x7f060040);
        gradientDrawable.setShape(1);
        gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor});
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        int height;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activityFindActivity = ECHybridExtensionsKt.findActivity((Context) aLambdaS833S0100000_2.l0);
        if (activityFindActivity != null && (window = activityFindActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            height = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
        } else {
            height = UserPublishActiveness.INVALID_VALUE;
        }
        return Integer.valueOf(height);
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1403605Up c1403605Up = ((ExcludeActivity) aLambdaS833S0100000_2.l0).b;
        if (c1403605Up == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeViewModel");
            c1403605Up = null;
        }
        if (!CollectionUtils.isEmpty(c1403605Up.a)) {
            c1403605Up.f.setValue(((ArrayList) c1403605Up.a).get(r1.size() - 1));
            ((ArrayList) c1403605Up.a).remove(r1.size() - 1);
            c1403605Up.c.setValue(c1403605Up.a);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ExcludeListFragment excludeListFragment = (ExcludeListFragment) aLambdaS833S0100000_2.l0;
        ExcludeAdapter excludeAdapter = new ExcludeAdapter(excludeListFragment, "list", new ALambdaS991S0100000_2(excludeListFragment, 11), new ALambdaS991S0100000_2((ExcludeListFragment) aLambdaS833S0100000_2.l0, 12));
        excludeAdapter.setShowFooter(true);
        return excludeAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        HashMap<String, String> map;
        ((PaymentInfoSettingActivity) aLambdaS833S0100000_2.l0).d4();
        PaymentSettingEnterParam paymentSettingEnterParam = ((PaymentInfoSettingActivity) aLambdaS833S0100000_2.l0).e;
        if (paymentSettingEnterParam != null && (map = paymentSettingEnterParam.r) != null) {
            map.put("is_use_previous_information_show", "0");
        }
        PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aLambdaS833S0100000_2.l0;
        paymentInfoSettingActivity.getClass();
        CreativeMonitorExperiment.LJII("paidvideo_edit_page_show", new ALambdaS886S0100000_2(paymentInfoSettingActivity, 361));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        double d;
        GradientDrawable gradientDrawable = new GradientDrawable();
        FlashMobDetailItemHolder flashMobDetailItemHolder = (FlashMobDetailItemHolder) aLambdaS833S0100000_2.l0;
        gradientDrawable.setShape(1);
        if (C1295300jhd.LIZ()) {
            d = 2.0d;
        } else {
            d = 1.5d;
        }
        gradientDrawable.setStroke(UnitUtils.dp2px(d), -1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(flashMobDetailItemHolder.a, R.color.__res_0x7f06016b));
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Object objCreateFailure;
        boolean z;
        try {
            if ((((InfiniPreviewPageTabsScene) aLambdaS833S0100000_2.l0).getResources().getConfiguration().uiMode & 48) == 32) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.previewtabs.InfiniPreviewPageTabsScene$isDarkMode$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return (Boolean) objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        try {
            FragmentActivity fragmentActivity = ((WatchLaterVideoAddAllCard) aLambdaS833S0100000_2.l0).d;
            if (fragmentActivity != null) {
                return (C1499105n8) ViewModelProviders.of(fragmentActivity).get(C1499105n8.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.pa.WatchLaterVideoAddAllCard$activityVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        try {
            FragmentActivity fragmentActivity = ((WatchLaterVideoAddAllCard) aLambdaS833S0100000_2.l0).d;
            if (fragmentActivity != null) {
                return (WatchLaterRecommendVM) ViewModelProviders.of(fragmentActivity).get(WatchLaterRecommendVM.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.pa.WatchLaterVideoAddAllCard$recommendVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        try {
            FragmentActivity fragmentActivity = ((WatchLaterVideoRecHeaderCard) aLambdaS833S0100000_2.l0).d;
            if (fragmentActivity != null) {
                return (C1499105n8) ViewModelProviders.of(fragmentActivity).get(C1499105n8.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.pa.WatchLaterVideoRecHeaderCard$activityVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        try {
            FragmentActivity fragmentActivity = ((WatchLaterVideoRecHeaderCard) aLambdaS833S0100000_2.l0).d;
            if (fragmentActivity != null) {
                return (WatchLaterRecommendVM) ViewModelProviders.of(fragmentActivity).get(WatchLaterRecommendVM.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.pa.WatchLaterVideoRecHeaderCard$recommendVM$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$504(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return new DashPathEffect(new float[]{com.ss.android.ugc.tools.utils.UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 2.0f), com.ss.android.ugc.tools.utils.UIUtils.dip2Px((Context) aLambdaS833S0100000_2.l0, 1.0f)}, 0.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$509(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        return ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((CustomContentDialog) aLambdaS833S0100000_2.l0).getContentRootView(), R.id.dbe), "rotation", 0.0f, 360.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewFindViewById = ((AnchorPerfMonitorDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.root_view);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        View viewFindViewById2 = ((AnchorPerfMonitorDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.sii);
        if (viewFindViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById2);
        }
        View viewFindViewById3 = ((AnchorPerfMonitorDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.r91);
        if (viewFindViewById3 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewFindViewById3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View viewFindViewById = ((AnchorPerfMonitorDialogDetail) aLambdaS833S0100000_2.l0).findViewById(R.id.d0e);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        ImageView imageView = (ImageView) ((AnchorPerfMonitorDialogDetail) aLambdaS833S0100000_2.l0).findViewById(R.id.anp);
        if (imageView != null) {
            imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fdb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity activity;
        boolean z = true;
        if (!((AudienceEndFragmentForVs) aLambdaS833S0100000_2.l0).isDestroyed() && ((activity = ((AudienceEndFragmentForVs) aLambdaS833S0100000_2.l0).getActivity()) == null || !activity.isFinishing())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ILiveRevenueService iLiveRevenueService = (ILiveRevenueService) ServiceManager.LJIIJ(ILiveRevenueService.class);
        InterfaceC1935207bH value = ((RoomContext) aLambdaS833S0100000_2.l0).mo1().getValue();
        Intrinsics.checkNotNull(value);
        InterfaceC1936107bQ interfaceC1936107bQCreateRevenueInstance = iLiveRevenueService.createRevenueInstance(value);
        interfaceC1936107bQCreateRevenueInstance.start();
        return interfaceC1936107bQCreateRevenueInstance;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS833S0100000_2.l0;
        C1116204Ib c1116204Ib = absRoomEngine.b;
        if (c1116204Ib != null) {
            C04J2 c04j2 = absRoomEngine.d;
            if (c04j2 != null) {
                if (c04j2.LIZIZ.LJ.LIZ(c1116204Ib.LJIIIZ)) {
                    ((AbsRoomEngine) aLambdaS833S0100000_2.l0).LJ("finalCleanUp");
                }
            }
            C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
            C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
            ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_DESTROY;
            c1120404Jr.getClass();
            c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C04MP c04mp;
        C04IW c04iwLIZJ = C04IU.LIZJ((C1116204Ib) aLambdaS833S0100000_2.l0);
        Fragment fragment = ((C1116204Ib) aLambdaS833S0100000_2.l0).LJII;
        if (fragment != null && fragment.getUserVisibleHint() && (c04mp = c04iwLIZJ.LJI) != null) {
            c04mp.LJJIIJZLJL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ((CommentExpandableTextView) aLambdaS833S0100000_2.l0).setMaxLines(UserPublishActiveness.INVALID_VALUE);
        CommentExpandableTextView commentExpandableTextView = (CommentExpandableTextView) aLambdaS833S0100000_2.l0;
        commentExpandableTextView.setExpandText(commentExpandableTextView.getOriginText());
        Function0<Unit> clickExpandListener = ((CommentExpandableTextView) aLambdaS833S0100000_2.l0).getClickExpandListener();
        if (clickExpandListener != null) {
            clickExpandListener.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLn1;
        if (((VrAudienceControlDialogLandscape) aLambdaS833S0100000_2.l0).dismissForOrientationChange) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtLn1 = roomContextLIZLLL.ln1()) != null) {
                interfaceC1162204ZtLn1.setValue(Boolean.TRUE);
            }
            RxBus.LIZJ().LIZ(new C1139804Rd(1, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        LiveSwitchButton liveSwitchButton;
        TextView textView;
        TextView textView2;
        TextView textView3;
        View view = ((PermissionGrantedItem.ReceiveGiftOpt) aLambdaS833S0100000_2.l0).LIZ;
        if (view != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.akh)) != null) {
            textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
        }
        View view2 = ((PermissionGrantedItem.ReceiveGiftOpt) aLambdaS833S0100000_2.l0).LIZ;
        if (view2 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.akf)) != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e78));
        }
        View view3 = ((PermissionGrantedItem.ReceiveGiftOpt) aLambdaS833S0100000_2.l0).LIZ;
        if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.aki)) != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e78));
        }
        View view4 = ((PermissionGrantedItem.ReceiveGiftOpt) aLambdaS833S0100000_2.l0).LIZ;
        if (view4 != null && (liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.akg)) != null) {
            liveSwitchButton.setSwitchBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e88));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view_$_findCachedViewById = ((ParticipateSettingDialog) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.s3_);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        View view_$_findCachedViewById2 = ((ParticipateSettingDialog) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.anp);
        if (view_$_findCachedViewById2 != null) {
            ParticipateSettingDialog participateSettingDialog = (ParticipateSettingDialog) aLambdaS833S0100000_2.l0;
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(participateSettingDialog, 823));
        }
        TextView textView = (TextView) ((ParticipateSettingDialog) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.s4a);
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            textView.setTextSize(0, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b41));
        }
        TextView textView2 = (TextView) ((ParticipateSettingDialog) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.s3__res_0x7f0a7da8);
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e87));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        TextView textView = new TextView((Context) aLambdaS833S0100000_2.l0);
        Context context = (Context) aLambdaS833S0100000_2.l0;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0602cd));
        textView.setText(R.string.__res_0x7f110c9e);
        textView.setTextSize(1, 12.0f);
        Drawable drawable = context.getDrawable(R.drawable.__res_0x7f0809d8);
        int iDip2px = DensityUtil.dip2px(context, 12.0f);
        if (drawable != null) {
            drawable.setBounds(iDip2px, 0, drawable.getIntrinsicWidth() + iDip2px, drawable.getIntrinsicHeight());
        }
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setBackground(context.getDrawable(R.drawable.__res_0x7f0809d9));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(DensityUtil.dip2px(context, 76.0f), DensityUtil.dip2px(context, 32.0f));
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setGravity(17);
        textView.setVisibility(4);
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        View view = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).Q;
        if (view != null) {
            view.setVisibility(0);
        }
        DuxTextView duxTextView = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).u1;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxTextView duxTextView2 = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).v1;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        DuxTextView duxTextView3 = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).T1;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
        DuxTextView duxTextView4 = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).P1;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(8);
        }
        DmtStatusView dmtStatusView = ((IMGuessFacialFragment) aLambdaS833S0100000_2.l0).V1;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Resources resources;
        Configuration configuration;
        RankRightTipDialog rankRightTipDialog = new RankRightTipDialog(((RankServiceImpl) aLambdaS833S0100000_2.l0).getAppContext());
        Activity currentActivity = ((RankServiceImpl) aLambdaS833S0100000_2.l0).getAppContext().getCurrentActivity();
        if (currentActivity != null && (resources = currentActivity.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
            rankRightTipDialog.setStyle(0, R.style.__res_0x7f1204cb);
        } else {
            rankRightTipDialog.setStyle(0, R.style.__res_0x7f1204cc);
        }
        Activity currentActivity2 = ((RankServiceImpl) aLambdaS833S0100000_2.l0).getAppContext().getCurrentActivity();
        if (currentActivity2 != null) {
            rankRightTipDialog.showDialog((FragmentActivity) currentActivity2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        CJPluginEnsureHelper cJPluginEnsureHelper = (CJPluginEnsureHelper) aLambdaS833S0100000_2.l0;
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        C05VW c05vw = new C05VW(topActivity);
        c05vw.LJ.setVisibility(8);
        c05vw.LIZ.LIZ();
        c05vw.LIZLLL.setText("加载中...");
        c05vw.LIZ.showToast();
        DuxToast.lastShownPopup = new WeakReference<>(c05vw.LIZ);
        c05vw.LIZJ.setProgress(0);
        TextView textView = c05vw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(0);
        sb.append('%');
        textView.setText(StringBuilderCache.release(sb));
        cJPluginEnsureHelper.LJ = c05vw;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        if (((ColdLaunchGuideDialog) aLambdaS833S0100000_2.l0).checkedGroup.isEmpty()) {
            ((ColdLaunchGuideDialog) aLambdaS833S0100000_2.l0).resetClick();
            ((ColdLaunchGuideDialog) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.zjx).setBackground(ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_bg_gray_4dp));
        } else {
            ((ColdLaunchGuideDialog) aLambdaS833S0100000_2.l0).initEvent();
            ((ColdLaunchGuideDialog) aLambdaS833S0100000_2.l0)._$_findCachedViewById(R.id.zjx).setBackground(ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_widget_dialog_guide_btn_bg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewGroup.LayoutParams layoutParams;
        View view = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJII;
        if (view != null) {
            view.setVisibility(8);
        }
        ImageView imageView = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJI;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJFF;
        if (textView != null && (layoutParams = textView.getLayoutParams()) != null) {
            layoutParams.width = -2;
        }
        OriginMediaView originMediaView = (OriginMediaView) aLambdaS833S0100000_2.l0;
        TextView textView2 = originMediaView.LJFF;
        if (textView2 != null) {
            textView2.setText(originMediaView.LIZLLL.getString(R.string.__res_0x7f113e81));
        }
        final OriginMediaView originMediaView2 = (OriginMediaView) aLambdaS833S0100000_2.l0;
        TextView textView3 = originMediaView2.LJFF;
        if (textView3 != null) {
            TimonTransmit.android_view_View_postDelayed(textView3, new Runnable() { // from class: X.053T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout = originMediaView2.LJ;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                }
            }, 500L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJI;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJII;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJFF;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJFF;
        if (textView2 != null && (layoutParams = textView2.getLayoutParams()) != null) {
            layoutParams.width = -2;
        }
        OriginMediaView originMediaView = (OriginMediaView) aLambdaS833S0100000_2.l0;
        TextView textView3 = originMediaView.LJFF;
        if (textView3 != null) {
            Context context = originMediaView.LIZLLL;
            C053U c053u = originMediaView.LJIIIIZZ;
            textView3.setText(context.getString(c053u.LIZ, c053u.LIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        UnbindRemindDialog unbindRemindDialog = (UnbindRemindDialog) aLambdaS833S0100000_2.l0;
        unbindRemindDialog.getClass();
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(unbindRemindDialog.LIZ);
        duxAlertDialogBuilder.title(R.string.__res_0x7f1106d8);
        String string = unbindRemindDialog.LIZ.getResources().getString(R.string.__res_0x7f1106d9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object[] objArr = new Object[1];
        String str = unbindRemindDialog.LIZ.b;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appType");
            str = null;
        }
        objArr[0] = str;
        String str2 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        duxAlertDialogBuilder.message(str2);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f11246b, new ACListenerS564S0100000_44(unbindRemindDialog, 6), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f112467, new ACListenerS531S0100000_2(unbindRemindDialog, 33), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        return duxAlertDialogBuilder.build();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ImageView imageView = new ImageView(((SearchAIInputEditBar) aLambdaS833S0100000_2.l0).LJI);
        SearchAIInputEditBar searchAIInputEditBar = (SearchAIInputEditBar) aLambdaS833S0100000_2.l0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C938603ev.LIZ(28), (int) C938603ev.LIZ(28));
        layoutParams.gravity = 8388691;
        layoutParams.setMarginStart((int) C938603ev.LIZ(11));
        layoutParams.bottomMargin = (int) C938603ev.LIZ(22);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchAIInputEditBar.LJI, R.color.BGPrimary));
        gradientDrawable.setStroke(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchAIInputEditBar.LJI, R.color.__res_0x7f060291));
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(R.drawable.__res_0x7f08039a);
        int iLIZ = (int) C938603ev.LIZ(8);
        imageView.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        return imageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        View view = (View) aLambdaS833S0100000_2.l0;
        float fApplyDimension = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06034f));
        gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Resources resources;
        FragmentActivity fragmentActivityH2 = ((C1412505Ya) aLambdaS833S0100000_2.l0).h2();
        Resources resources2 = null;
        if (fragmentActivityH2 != null) {
            resources = fragmentActivityH2.getResources();
        } else {
            resources = null;
        }
        FragmentActivity fragmentActivityH22 = ((C1412505Ya) aLambdaS833S0100000_2.l0).h2();
        if (fragmentActivityH22 != null) {
            resources2 = fragmentActivityH22.getResources();
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources2, BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f082e76));
        float f = (float) 13.33d;
        bitmapDrawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return bitmapDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        ((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0).findViewById(R.id.z9e).clearAnimation();
        ((ImageView) ((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0).findViewById(R.id.z9e)).setVisibility(8);
        ((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0).findViewById(R.id.yyd).setVisibility(0);
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        TeenProfileCompletedPopActivityV2 teenProfileCompletedPopActivityV2 = (TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0;
        DuxToastV2.makeShowSystemToast$default(duxToastV2, teenProfileCompletedPopActivityV2, teenProfileCompletedPopActivityV2.getResources().getString(R.string.__res_0x7f1189c5), null, null, 0, false, null, false, 252, null);
        ((TeenProfileCompletedPopActivityV2) aLambdaS833S0100000_2.l0).findViewById(R.id.fb3).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Throwable {
        Context context = ((InfiniEditTextPanelBottomAreaScene) aLambdaS833S0100000_2.l0).getContext();
        ALambdaS833S0100000_2 aLambdaS833S0100000_22 = new ALambdaS833S0100000_2((InfiniEditTextPanelBottomAreaScene) aLambdaS833S0100000_2.l0, 438);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d44b0, null, false);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0ef_res_0x7f0aac17);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(context);
        builder.useDefaultLoadingView();
        dmtStatusView.setBuilder(builder);
        dmtStatusView.showLoading();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z___res_0x7f0aab1d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(aLambdaS833S0100000_22, 4315));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1132404Oh c1132404Oh = ((AbsRoomEngine) aLambdaS833S0100000_2.l0).e;
        C1120404Jr c1120404Jr = LiveRoomNewState.Companion;
        ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_BACK_PRESSED;
        c1120404Jr.getClass();
        c1132404Oh.transition(C1120404Jr.LIZ(containerLifecycle));
        AbsRoomEngine absRoomEngine = (AbsRoomEngine) aLambdaS833S0100000_2.l0;
        C04J2 c04j2 = absRoomEngine.d;
        if (c04j2 != null && c04j2.LIZLLL.LIZJ == null) {
            absRoomEngine.LJFF(8, null);
        }
        HashMap map = new HashMap();
        map.put("leave_type", "");
        C16027069e.LIZLLL(map);
        C2359291HGy.LIZLLL().sendLog("live_leave", map, C274780Aj3.class, Room.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        C1131604Nz c1131604Nz;
        if (TTLiveService.getLiveService() != null && TTLiveSDKContext.getHostService() != null) {
            LiveSessionStateManager liveSessionStateManager = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ;
            C04Q9 c04q9 = LiveSessionState.Companion;
            ContainerLifecycle containerLifecycle = ContainerLifecycle.ON_DESTROY;
            c04q9.getClass();
            liveSessionStateManager.transition(C04Q9.LIZ(containerLifecycle));
            ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZIZ.transition(LiveSessionState.SESSION_EXIT_CONTAINER);
            C1161304Zk c1161304Zk = ((AbsSessionEngine) aLambdaS833S0100000_2.l0).LIZ;
            if (c1161304Zk != null) {
                C1131604Nz c1131604Nz2 = c1161304Zk.LJIJ;
                if (c1131604Nz2 != null) {
                    c1131604Nz2.LJ = c1161304Zk.LJFF;
                }
                C1131604Nz c1131604Nz3 = c1161304Zk.LJIJ;
                if (c1131604Nz3 != null) {
                    c1131604Nz3.LJFF = c1161304Zk.LJ;
                }
            }
            if (c1161304Zk != null) {
                c1131604Nz = c1161304Zk.LJIJ;
            } else {
                c1131604Nz = null;
            }
            C1131504Ny.LIZLLL(c1131604Nz);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws NumberFormatException {
        String string;
        Bundle bundle = ((C1161304Zk) aLambdaS833S0100000_2.l0).LJIILJJIL;
        if (bundle != null) {
            Bundle bundleLIZ = C276370Alc.LIZ(bundle);
            if (bundleLIZ == null) {
                string = "0";
            } else {
                string = bundleLIZ.getString("last_room_live_matrix_id", "0");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (Intrinsics.areEqual(string, "0")) {
                string = bundle.getString("last_room_live_matrix_id", "0");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
            if (filter != null && (filter instanceof C921690Zz2)) {
                ((C921690Zz2) filter).LJIIJ = Long.parseLong(string);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        TextView textView = (TextView) ((AudienceResolutionPickerDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.qb3);
        if (textView != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
        }
        RecyclerView recyclerView = (RecyclerView) ((AudienceResolutionPickerDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.qb4);
        LayoutParamExtensionsKt.LJIIL(recyclerView, 0);
        LayoutParamExtensionsKt.LJIILJJIL(0, recyclerView);
        LayoutParamExtensionsKt.LJIILIIL(recyclerView, 0);
        LayoutParamExtensionsKt.LJIIJJI(recyclerView, 0);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rd
            public final int a = UtilityKotlinExtentionsKt.LJIIJ(1);
            public final Paint b;

            {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f061e79));
                this.b = paint;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.onDraw(c, parent, state);
                int childCount = parent.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    if (parent.getChildAdapterPosition(parent.getChildAt(i)) != 0) {
                        c.drawRect(0, r1.getTop() - this.a, parent.getWidth(), r1.getTop(), this.b);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                if (parent.getChildAdapterPosition(view) != 0) {
                    outRect.top = this.a;
                }
            }
        });
        View viewFindViewById = ((AudienceResolutionPickerDialog) aLambdaS833S0100000_2.l0).findViewById(R.id.divider);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e79));
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        ECWindowCroppedStyleRootPresenter eCWindowCroppedStyleRootPresenter = (ECWindowCroppedStyleRootPresenter) aLambdaS833S0100000_2.l0;
        View viewInflate = LayoutInflater.from(PluginResourcesKt.pluginContext(eCWindowCroppedStyleRootPresenter.getQContext().context(), true)).inflate(R.layout.__res_0x7f0d0e4e, (ViewGroup) null);
        View view = eCWindowCroppedStyleRootPresenter.getView();
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, PluginResourcesKt.pluginResources(eCWindowCroppedStyleRootPresenter.getQContext().context()).getDimensionPixelSize(R.dimen.__res_0x7f070546));
            layoutParams.gravity = 80;
            viewGroup.addView(viewInflate, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: X.04fC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1195104fC.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1195104fC viewOnClickListenerC1195104fC, View view2) {
                String simpleName;
                viewOnClickListenerC1195104fC.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1195104fC.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.pre.ECWindowCroppedStyleRootPresenter$createSlideNoticeView$1$2", "com_bytedance_android_window_shop_home_presenter_ECWindowCroppedStyleRootPresenter$createSlideNoticeView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(eCWindowCroppedStyleRootPresenter.getQContext().context()), R.color.__res_0x7f060b72), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(eCWindowCroppedStyleRootPresenter.getQContext().context()), R.color.__res_0x7f060b71)};
        Intrinsics.checkNotNull(viewInflate);
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setGradientType(0);
        C612510NtW.LIZLLL(viewInflate, gradientDrawable);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        ECWindowCroppedStyleRootPresenterV2 eCWindowCroppedStyleRootPresenterV2 = (ECWindowCroppedStyleRootPresenterV2) aLambdaS833S0100000_2.l0;
        View viewInflate = LayoutInflater.from(PluginResourcesKt.pluginContext(eCWindowCroppedStyleRootPresenterV2.getQContext().context(), true)).inflate(R.layout.__res_0x7f0d0e4e, (ViewGroup) null);
        View view = eCWindowCroppedStyleRootPresenterV2.getView();
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, PluginResourcesKt.pluginResources(eCWindowCroppedStyleRootPresenterV2.getQContext().context()).getDimensionPixelSize(R.dimen.__res_0x7f070546));
            layoutParams.gravity = 80;
            viewGroup.addView(viewInflate, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: X.04fB
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1195004fB.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1195004fB viewOnClickListenerC1195004fB, View view2) {
                String simpleName;
                viewOnClickListenerC1195004fB.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1195004fB.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.pre.ECWindowCroppedStyleRootPresenterV2$createSlideNoticeView$1$2", "com_bytedance_android_window_shop_home_presenter_ECWindowCroppedStyleRootPresenterV2$createSlideNoticeView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(eCWindowCroppedStyleRootPresenterV2.getQContext().context()), R.color.__res_0x7f060b72), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(eCWindowCroppedStyleRootPresenterV2.getQContext().context()), R.color.__res_0x7f060b71)};
        Intrinsics.checkNotNull(viewInflate);
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setGradientType(0);
        C612510NtW.LIZLLL(viewInflate, gradientDrawable);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        Object next;
        C1455405g5 c1455405g5;
        OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
        Iterator it = OfflineActiveDownloadManager.LJIJ().iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            String aid = ((Aweme) next).getAid();
            if (aid != null && aid.length() != 0) {
                break;
            }
        }
        Aweme aweme = (Aweme) next;
        if (aweme != null) {
            ((ArrayList) ((DownloadedFragment) aLambdaS833S0100000_2.l0).f9810m).add(new C1455405g5(2, aweme));
        }
        List<C1455405g5> list = ((DownloadedFragment) aLambdaS833S0100000_2.l0).f9810m;
        OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
        List listLJIIZILJ = OfflineActiveDownloadManager.LJIIZILJ();
        DownloadedFragment downloadedFragment = (DownloadedFragment) aLambdaS833S0100000_2.l0;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) listLJIIZILJ).iterator();
        while (it2.hasNext()) {
            Aweme aweme2 = (Aweme) it2.next();
            if (C1699130uCy.LJIIIIZZ(aweme2)) {
                if (!downloadedFragment.l.containsKey(aweme2.getMixId())) {
                    downloadedFragment.l.put(aweme2.getMixId(), aweme2);
                    c1455405g5 = new C1455405g5(1, aweme2);
                }
            } else {
                c1455405g5 = new C1455405g5(0, aweme2);
            }
            arrayList.add(c1455405g5);
        }
        ((ArrayList) list).addAll(arrayList);
        return ((DownloadedFragment) aLambdaS833S0100000_2.l0).f9810m;
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        ViewStub viewStub;
        LinearLayout linearLayout;
        TextView textView;
        ImageView imageView;
        OriginMediaView originMediaView = (OriginMediaView) aLambdaS833S0100000_2.l0;
        if (originMediaView.LJ == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originMediaView.LIZ, R.id._3_f_res_0x7f0ac41a)) != null) {
            View viewInflate = viewStub.inflate();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (viewInflate instanceof LinearLayout) {
                linearLayout = (LinearLayout) viewInflate;
            } else {
                linearLayout = null;
            }
            originMediaView.LJ = linearLayout;
            if (linearLayout != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._27__res_0x7f0abd72);
            } else {
                textView = null;
            }
            originMediaView.LJFF = textView;
            LinearLayout linearLayout2 = originMediaView.LJ;
            if (linearLayout2 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.ngz);
            } else {
                imageView = null;
            }
            originMediaView.LJI = imageView;
            C1720800ulv.LIZIZ(originMediaView.LJFF);
            ImageView imageView2 = originMediaView.LJI;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(originMediaView, 2831));
            }
            TextView textView2 = originMediaView.LJFF;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(originMediaView, 2832));
            }
            LinearLayout linearLayout3 = originMediaView.LJ;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.ngx);
            }
            LinearLayout linearLayout4 = originMediaView.LJ;
            if (linearLayout4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.ngy);
            }
            originMediaView.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        LinearLayout linearLayout5 = ((OriginMediaView) aLambdaS833S0100000_2.l0).LJ;
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(0);
        }
        ((OriginMediaView) aLambdaS833S0100000_2.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveSwitchButton liveSwitchButton;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = (View) aLambdaS833S0100000_2.l0;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0866d9));
        }
        View view2 = (View) aLambdaS833S0100000_2.l0;
        if (view2 != null && (textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ecs)) != null) {
            textView5.setAlpha(1.0f);
            textView5.setTypeface(textView5.getTypeface(), 1);
            DialogUIHelper.INSTANCE.updateTitleView(textView5);
        }
        int[] iArr = {R.id.wfj, R.id.ue5, R.id.ue0, R.id.ue__res_0x7f0a8630, R.id.ue4};
        View view3 = (View) aLambdaS833S0100000_2.l0;
        int i = 0;
        int i2 = 0;
        do {
            int i3 = iArr[i2];
            if (view3 != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, i3)) != null) {
                textView4.setAlpha(1.0f);
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e87));
            }
            i2++;
        } while (i2 < 5);
        int[] iArr2 = {R.id.wfs, R.id.ecm, R.id.jc3, R.id.jc8, R.id.jen, R.id.a9u, R.id.a7p, R.id._4je_res_0x7f0ac625, R.id.alz, R.id.o9j, R.id.sz4};
        View view4 = (View) aLambdaS833S0100000_2.l0;
        int i4 = 0;
        while (true) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            if (i4 >= 11) {
                break;
            }
            int i5 = iArr2[i4];
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, i5);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e81));
            }
            i4++;
        }
        int[] iArr3 = {R.id.wfr, R.id.ecq, R.id.sz3, R.id.aly};
        View view5 = (View) aLambdaS833S0100000_2.l0;
        int i6 = 0;
        do {
            int i7 = iArr3[i6];
            if (view5 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, i7)) != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e78));
            }
            i6++;
        } while (i6 < 4);
        int[] iArr4 = {R.id.wfq, R.id.ecp, R.id.sz2, R.id.a9t, R.id.a7n, R.id._4jd_res_0x7f0ac624, R.id.uqh};
        View view6 = (View) aLambdaS833S0100000_2.l0;
        int i8 = 0;
        do {
            int i9 = iArr4[i8];
            if (view6 != null && (liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, i9)) != null) {
                liveSwitchButton.setSwitchBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e88));
            }
            i8++;
        } while (i8 < 7);
        int[] iArr5 = {R.id.ect, R.id.wfi, R.id.ue7, R.id.ue6};
        View view7 = (View) aLambdaS833S0100000_2.l0;
        do {
            int i10 = iArr5[i];
            if (view7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, i10)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e79));
            }
            i++;
        } while (i < 4);
        View view8 = (View) aLambdaS833S0100000_2.l0;
        if (view8 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.o9h)) != null) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fd8), (Drawable) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(ALambdaS833S0100000_2 aLambdaS833S0100000_2) throws Throwable {
        String stringExtra;
        LiveData liveData;
        LiveData liveData2;
        MutableLiveData<Boolean> mutableLiveData;
        LiveData liveData3;
        MutableLiveData<List<C1417205Zv>> mutableLiveData2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from((EditFastReplyDialogActivity) aLambdaS833S0100000_2.l0);
        FrameLayout frameLayout = ((EditFastReplyDialogActivity) aLambdaS833S0100000_2.l0).g;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d17c6, frameLayout, true);
        EditFastReplyDialogActivity editFastReplyDialogActivity = (EditFastReplyDialogActivity) aLambdaS833S0100000_2.l0;
        editFastReplyDialogActivity.getClass();
        editFastReplyDialogActivity.a = (EditFastReplyViewModel) ViewModelProviders.of(editFastReplyDialogActivity).get(EditFastReplyViewModel.class);
        Intent intent = editFastReplyDialogActivity.getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("reply_text");
        } else {
            stringExtra = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the replyText from schema is ");
        sb.append(stringExtra);
        IMLog.i(StringBuilderCache.release(sb));
        if (stringExtra != null && stringExtra.length() > 0) {
            try {
                String[] strArr = (String[]) GsonUtil.LIZ(stringExtra, String[].class);
                EditFastReplyViewModel editFastReplyViewModel = editFastReplyDialogActivity.a;
                if (editFastReplyViewModel != null) {
                    editFastReplyViewModel.Zk1(ArraysKt___ArraysKt.toMutableList(strArr));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.di.edi16", "invmod", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("the exception is ");
                sb2.append(e);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                EditFastReplyViewModel editFastReplyViewModel2 = editFastReplyDialogActivity.a;
                if (editFastReplyViewModel2 != null) {
                    editFastReplyViewModel2.Zk1(CollectionsKt__CollectionsKt.emptyList());
                }
            }
        } else {
            EditFastReplyViewModel editFastReplyViewModel3 = editFastReplyDialogActivity.a;
            if (editFastReplyViewModel3 != null) {
                editFastReplyViewModel3.Zk1(CollectionsKt__CollectionsKt.emptyList());
            }
        }
        EditFastReplyViewModel editFastReplyViewModel4 = editFastReplyDialogActivity.a;
        if (editFastReplyViewModel4 != null && (mutableLiveData2 = editFastReplyViewModel4.d) != null) {
            mutableLiveData2.observe(editFastReplyDialogActivity, new AObjectS142S0100000_2(editFastReplyDialogActivity, 72));
        }
        EditFastReplyViewModel editFastReplyViewModel5 = editFastReplyDialogActivity.a;
        if (editFastReplyViewModel5 != null && (liveData3 = (LiveData) editFastReplyViewModel5.f.getValue()) != null) {
            liveData3.observe(editFastReplyDialogActivity, new AObjectS142S0100000_2(editFastReplyDialogActivity, 73));
        }
        EditFastReplyViewModel editFastReplyViewModel6 = editFastReplyDialogActivity.a;
        if (editFastReplyViewModel6 != null && (mutableLiveData = editFastReplyViewModel6.c) != null) {
            mutableLiveData.observe(editFastReplyDialogActivity, new AObjectS142S0100000_2(editFastReplyDialogActivity, 74));
        }
        EditFastReplyViewModel editFastReplyViewModel7 = editFastReplyDialogActivity.a;
        if (editFastReplyViewModel7 != null && (liveData2 = (LiveData) editFastReplyViewModel7.g.getValue()) != null) {
            liveData2.observe(editFastReplyDialogActivity, new AObjectS142S0100000_2(editFastReplyDialogActivity, 75));
        }
        EditFastReplyViewModel editFastReplyViewModel8 = editFastReplyDialogActivity.a;
        if (editFastReplyViewModel8 != null && (liveData = (LiveData) editFastReplyViewModel8.h.getValue()) != null) {
            liveData.observe(editFastReplyDialogActivity, new AObjectS142S0100000_2(editFastReplyDialogActivity, 76));
        }
        final EditFastReplyDialogActivity editFastReplyDialogActivity2 = (EditFastReplyDialogActivity) aLambdaS833S0100000_2.l0;
        FrameLayout frameLayout3 = editFastReplyDialogActivity2.g;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
            frameLayout3 = null;
        }
        FrameLayout frameLayout4 = editFastReplyDialogActivity2.g;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootLayout");
        } else {
            frameLayout2 = frameLayout4;
        }
        frameLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
        final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.pgs);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.v2n);
        editFastReplyDialogActivity2.c = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(editFastReplyDialogActivity2));
        }
        RecyclerView recyclerView2 = editFastReplyDialogActivity2.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(editFastReplyDialogActivity2.b);
        }
        editFastReplyDialogActivity2.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.wsi);
        editFastReplyDialogActivity2.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.cjk);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dialog.EditFastReplyDialogActivity$initView$closeClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, EditFastReplyDialogActivity$initView$closeClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(EditFastReplyDialogActivity$initView$closeClickListener$1 editFastReplyDialogActivity$initView$closeClickListener$1, View view) {
                String simpleName;
                EditFastReplyDialogActivity editFastReplyDialogActivity3 = editFastReplyDialogActivity2;
                editFastReplyDialogActivity3.Y3(new ALambdaS833S0100000_2(editFastReplyDialogActivity3, 273));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(editFastReplyDialogActivity$initView$closeClickListener$1.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.act2.di.EditFastReplyDialogActivity$initView$closeClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_feature_actionbar_dialog_EditFastReplyDialogActivity$initView$closeClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, onClickListener);
        ImageView imageView = editFastReplyDialogActivity2.e;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, onClickListener);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(editFastReplyDialogActivity2, 2358));
        DmtTextView dmtTextView = editFastReplyDialogActivity2.d;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(editFastReplyDialogActivity2, 2359));
        }
        C1832830xgc c1832830xgc = editFastReplyDialogActivity2.f;
        c1832830xgc.getClass();
        c1832830xgc.LIZ = editFastReplyDialogActivity2;
        editFastReplyDialogActivity2.f.LIZ(frameLayout3, editFastReplyDialogActivity2.getWindow(), new InterfaceC1216840hf5() { // from class: X.05Zx
            @Override // X.InterfaceC1216840hf5
            public final void onClosed() {
                LiveData liveData4;
                EditFastReplyViewModel editFastReplyViewModel9 = editFastReplyDialogActivity2.a;
                if (editFastReplyViewModel9 != null && (liveData4 = (LiveData) editFastReplyViewModel9.e.getValue()) != null) {
                    liveData4.postValue(Boolean.TRUE);
                }
                final LinearLayout linearLayout2 = linearLayout;
                TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.05Zy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout3 = linearLayout2;
                        linearLayout3.setTranslationY(linearLayout3.getTranslationY() + UnitUtils.dp2px(10.0d));
                    }
                });
            }

            @Override // X.InterfaceC1216840hf5
            public final void onOpened(int i) {
                final LinearLayout linearLayout2 = linearLayout;
                TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.05Zz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout3 = linearLayout2;
                        linearLayout3.setTranslationY(linearLayout3.getTranslationY() - UnitUtils.dp2px(10.0d));
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if (!((FragmentActivity) aLambdaS833S0100000_2.l0).isFinishing() && !((FragmentActivity) aLambdaS833S0100000_2.l0).isDestroyed() && (fragmentActivity = (FragmentActivity) aLambdaS833S0100000_2.l0) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && !supportFragmentManager.isDestroyed()) {
            int fullScreenHeight = (ScreenUtils.getFullScreenHeight((FragmentActivity) aLambdaS833S0100000_2.l0) * 2) / 3;
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader((FragmentActivity) aLambdaS833S0100000_2.l0, null, null, false, false, 30, null);
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, "搜索动态化错误列表", null, null, 6, null);
            builder.header(basicPanelDefaultHeader);
            NestedScrollView nestedScrollView = new NestedScrollView((FragmentActivity) aLambdaS833S0100000_2.l0);
            FragmentActivity fragmentActivity2 = (FragmentActivity) aLambdaS833S0100000_2.l0;
            int i = -1;
            int i2 = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nestedScrollView, new ViewGroup.LayoutParams(-1, -2));
            LinearLayout linearLayout = new LinearLayout(fragmentActivity2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = C894610YwS.LIZ;
            Iterator<String> it = C894610YwS.LIZ.iterator();
            while (it.hasNext()) {
                String next = it.next();
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                TextView textView = new TextView(fragmentActivity2);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, i2);
                marginLayoutParams.setMargins((int) C850710XIs.LIZIZ(4), 0, (int) C850710XIs.LIZIZ(4), (int) C850710XIs.LIZIZ(16));
                textView.setPadding((int) C850710XIs.LIZIZ(4), 0, (int) C850710XIs.LIZIZ(4), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
                textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                ALambdaS134S1200000_2 aLambdaS134S1200000_2 = new ALambdaS134S1200000_2(textView, booleanRef, next, 3);
                textView.setBackgroundColor(-1);
                aLambdaS134S1200000_2.invoke();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(booleanRef, aLambdaS134S1200000_2, 933));
                linearLayout.addView(textView);
                i = -1;
                i2 = -2;
            }
            nestedScrollView.addView(linearLayout);
            builder.content(nestedScrollView);
            builder.useToneBg(true);
            DuxBasicPanel.Builder.isExpandable$default(builder, false, fullScreenHeight, fullScreenHeight, false, 8, null);
            builder.maxPanelHeight(fullScreenHeight, true);
            builder.build().show(((FragmentActivity) aLambdaS833S0100000_2.l0).getSupportFragmentManager(), "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(ALambdaS833S0100000_2 aLambdaS833S0100000_2) {
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.LJIIIZ = true;
        Activity activity = ((NoviceGuideScene) aLambdaS833S0100000_2.l0).getActivity();
        Intrinsics.checkNotNull(activity);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2((NoviceGuideScene) aLambdaS833S0100000_2.l0, 3911));
        builder.header(basicPanelDefaultHeader);
        builder.allowHeaderFloating(true);
        Activity activity2 = ((NoviceGuideScene) aLambdaS833S0100000_2.l0).getActivity();
        Intrinsics.checkNotNull(activity2);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity2, 0);
        NoviceGuideScene noviceGuideScene = (NoviceGuideScene) aLambdaS833S0100000_2.l0;
        ImageView topBannerView = duxInfoPanelView.getTopBannerView();
        topBannerView.setImageResource(R.drawable.__res_0x7f080622);
        topBannerView.getLayoutParams().width = -1;
        ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
        Context context = topBannerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZJ(context) / 2;
        ChapterService.Companion.get().loadChapterGuidePic(AFLambdaS298S0000000_2.get$arr$(178), new ALambdaS886S0100000_2(topBannerView, 351));
        Context context2 = duxInfoPanelView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context2, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113639);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        duxInfoPanelSingleBtnActionView.setBtnText(strLJFF);
        duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS40S0100000_2(noviceGuideScene, 3912));
        duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1135e2);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        duxInfoPanelView.setTitle(strLJFF2);
        duxInfoPanelView.setDesc(C817760Vvn.LJFF(R.string.__res_0x7f1135e3));
        builder.content(duxInfoPanelView);
        final NoviceGuideScene noviceGuideScene2 = (NoviceGuideScene) aLambdaS833S0100000_2.l0;
        builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.04pJ
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                noviceGuideScene2.getUiActions().LIZIZ.invoke();
            }
        });
        return builder.build();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(ChooseFavoritesFolderHorizontalAdapter chooseFavoritesFolderHorizontalAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = chooseFavoritesFolderHorizontalAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1438930nRI c1438930nRI, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1438930nRI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(com.ss.android.ugc.aweme.teen.commonfeed.flashmob.FlashMobDetailBottomSheet flashMobDetailBottomSheet, int i) {
        super(0);
        this.$t = i;
        this.l0 = flashMobDetailBottomSheet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(C1445390nbi c1445390nbi, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1445390nbi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS833S0100000_2(List list, List<C0BC0<C1161304Zk, ?>> list2) {
        super(0);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(CommerceChallengeNestedLayout commerceChallengeNestedLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = commerceChallengeNestedLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS833S0100000_2(VideoMixedView videoMixedView, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoMixedView;
    }
}
