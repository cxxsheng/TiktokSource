package kotlin.jvm.internal;

import X.AnonymousClass0847;
import X.C05DQ;
import X.C099G;
import X.C0FEA;
import X.C0FQE;
import X.C0IFC;
import X.C0LMC;
import X.C0LO7;
import X.C0LQQ;
import X.C0LVK;
import X.C0LXZ;
import X.C0M99;
import X.C0MBQ;
import X.C0MEN;
import X.C0MFU;
import X.C0MHB;
import X.C0MP3;
import X.C0MP9;
import X.C0MPX;
import X.C0MPY;
import X.C0MPZ;
import X.C0MS1;
import X.C0MZ5;
import X.C0MZM;
import X.C0MZW;
import X.C0MZZ;
import X.C0OEA;
import X.C0VSS;
import X.C0WV2;
import X.C0X2I;
import X.C1021510ca2;
import X.C1319820kLB;
import X.C1351240l9r;
import X.C1445005eP;
import X.C1697090u9g;
import X.C1707880uR5;
import X.C1720520ulT;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1729700v0H;
import X.C1738940vFB;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1746200vQt;
import X.C1748790vV4;
import X.C1754270vdu;
import X.C1838840xqJ;
import X.C1842380xw1;
import X.C1847130y3g;
import X.C1848800y6N;
import X.C1857330yK8;
import X.C1866710yZG;
import X.C19527511Li;
import X.C20453114tq;
import X.C20456714uQ;
import X.C20456814uR;
import X.C527780Kg9;
import X.C550020Lav;
import X.C550030Law;
import X.C550860LcH;
import X.C551560LdP;
import X.C552500Lev;
import X.C553000Lfj;
import X.C553100Lft;
import X.C553310LgE;
import X.C554330Lhs;
import X.C554340Lht;
import X.C554400Lhz;
import X.C554410Li0;
import X.C554420Li1;
import X.C554880Lil;
import X.C554890Lim;
import X.C555440Ljf;
import X.C555550Ljq;
import X.C556930Lm4;
import X.C558170Lo4;
import X.C558270LoE;
import X.C559630LqQ;
import X.C560520Lrr;
import X.C561840Ltz;
import X.C562860Lvd;
import X.C563040Lvv;
import X.C565760M0t;
import X.C567520M7n;
import X.C567570M7s;
import X.C567720M8h;
import X.C567770M8m;
import X.C567780M8n;
import X.C568890MCu;
import X.C569830MGk;
import X.C569930MGu;
import X.C572070MPa;
import X.C572080MPb;
import X.C572090MPc;
import X.C575440Map;
import X.C575760MbL;
import X.C575790MbO;
import X.C576640Mcl;
import X.C579520MhP;
import X.C579600MhX;
import X.C581710Mkw;
import X.C817760Vvn;
import X.InterfaceC2264641Ddj;
import X.InterfaceC546960LQl;
import X.InterfaceC559180Lph;
import X.InterfaceC567510M7m;
import X.InterfaceC567690M8e;
import X.InterfaceC567750M8k;
import X.InterfaceC567760M8l;
import X.InterfaceC567820M8r;
import X.InterfaceC567830M8s;
import X.InterfaceC567960M9f;
import X.InterfaceC568000M9j;
import X.InterfaceC568100M9t;
import X.InterfaceC568420MAz;
import X.InterfaceC570160MHr;
import X.InterfaceC576170Mc0;
import X.InterfaceC581000Mjn;
import Y.ACListenerS26S0200000_13;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import bolts.TaskCompletionSource;
import cn.ever.cloud.android.services.download.DownloadMedia;
import cn.ever.cloud.android.services.download.Downloader;
import cn.ever.cloud.android.services.task.TaskProvider;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.upload.Uploader;
import cn.ever.cloud.utils.IOUtils;
import cn.ever.cloud.utils.LogHelper;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GroupInviteCardInfo;
import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import com.bytedance.android.livesdkapi.depend.model.live.GrowthTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.preview.internal.main.MaterialAndPreviewCombiner;
import com.bytedance.creativex.mediaimport.repository.api.AbstractMaterialIterator;
import com.bytedance.creativex.mediaimport.repository.api.PublisherResult;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultBroadcastSource;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultFolderItemIterator;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.IteratorFunctionsKt;
import com.bytedance.creativex.mediaimport.repository.internal.main.CategoryItemInternal;
import com.bytedance.creativex.mediaimport.repository.internal.main.FolderItemInternal;
import com.bytedance.creativex.mediaimport.repository.internal.main.GroupItemInternal;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.feed.sharedalbum.SharedAlbumFeedPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2FeedDetailDataSource;
import com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment;
import com.ss.android.ugc.aweme.detect.DetectServiceImpl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FReceivingVideoDialogFragment;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.ui.RollingCoinNumber;
import com.ss.android.ugc.aweme.feed.ui.RollingDigitView;
import com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailBottomCommentPresenter;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.SendFileChannel;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.chapter.ChapterMessageResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.chapter.ChapterShareMessageUpdateHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.collects.CollectsCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat.IncentiveCardResponseWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat.IncentiveInviteCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.sharecomment.CommentShareStatusResponse;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.sharecomment.HotspotCommentResponseWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.webinvite.WebInviteCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.GroupAIQuickAtCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NameState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIAtState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.PetAIQuickAtCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.RefState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changepicture.storygrouppfp.StoryGroupPFPMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.changevideo.storygrouppfpvideo.StoryGroupPFPVideoMessageTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture.SharePictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe.SubscribeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe.SubscribeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.commentpage.CommentPageContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupinvite.GroupInviteDescCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharesimplebase.ShareAvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoShootCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoShootState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoWaitDuetLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo.StoryVideoWaitDuetState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.AudioSireCellNewStyle;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changepicturre.StoryGroupPFPViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changevideo.StoryGroupPFPVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity$complete$1$1;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingUtils;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeWallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.WidgetEditListViewModel;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditThumbViewHolder;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMEditVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatChatRoomRootUI;
import com.ss.android.ugc.aweme.im.group.api.exp.ImThreadConfigsSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatFileViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BatchDetailList;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STReflowJoinPanelFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step.STResourceFlowStep;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ParticipantUserViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.view.WorkAroundAvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.GroupChatViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgMediaViewHolder;
import com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity;
import com.ss.android.ugc.aweme.im.search.ui.LoadMoreStatus;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.model.WidgetFriendInfoResponse;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.live.feedpage.LivePartialRefreshHelper;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectedUserFlow;
import com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationRightBottomIAATaskPresenter;
import com.ss.android.ugc.aweme.modules.videoInfo.mix.MixListDialog;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesDetailOperator;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixViewHolder;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState;
import com.ss.android.ugc.aweme.qrcode.aigc.ui.QRStyleItemView;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.qrcode.experiments.QrCodeConfigExperiments;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.aweme.watchlater.ui.bottombar.WatchLaterBottomPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subjects.BehaviorSubject;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.sync.MutexImpl;
import org.json.JSONException;
import org.reactivestreams.Publisher;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ALambdaS486S0200000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(InterfaceC546960LQl interfaceC546960LQl, MaterialAndPreviewCombiner materialAndPreviewCombiner, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC546960LQl;
        this.l1 = materialAndPreviewCombiner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C0LXZ c0lxz, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0lxz;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C550020Lav c550020Lav, SeriesStructV2 seriesStructV2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c550020Lav;
        this.l0 = seriesStructV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C555550Ljq c555550Ljq, DmtTextView dmtTextView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c555550Ljq;
        this.l1 = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(C558170Lo4 c558170Lo4, C558170Lo4 c558170Lo42, BehaviorSubject<C553000Lfj> behaviorSubject) {
        super(1);
        this.$t = behaviorSubject;
        this.l1 = c558170Lo4;
        this.l0 = c558170Lo42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C560520Lrr c560520Lrr, MediaModel mediaModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c560520Lrr;
        this.l0 = mediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C561840Ltz c561840Ltz, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = c561840Ltz;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C565760M0t c565760M0t, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c565760M0t;
        this.l1 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(InterfaceC567750M8k interfaceC567750M8k, InterfaceC568000M9j interfaceC568000M9j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC567750M8k;
        this.l1 = interfaceC568000M9j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(InterfaceC567760M8l interfaceC567760M8l, InterfaceC568000M9j interfaceC568000M9j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC567760M8l;
        this.l1 = interfaceC568000M9j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(InterfaceC567820M8r interfaceC567820M8r, InterfaceC568000M9j interfaceC568000M9j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC567820M8r;
        this.l1 = interfaceC568000M9j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C0MEN c0men, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0men;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C0MFU c0mfu, SharePictureContent sharePictureContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0mfu;
        this.l0 = sharePictureContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(C0MPX c0mpx, C0MPX c0mpx2, List<Message> list) {
        super(1);
        this.$t = list;
        this.l1 = c0mpx;
        this.l0 = c0mpx2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(C572070MPa c572070MPa, C572070MPa c572070MPa2, List<Message> list) {
        super(1);
        this.$t = list;
        this.l1 = c572070MPa;
        this.l0 = c572070MPa2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C0MZM c0mzm, C0MZ5 c0mz5, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0mzm;
        this.l0 = c0mz5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C575440Map c575440Map, PictureSwitchManager pictureSwitchManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = c575440Map;
        this.l1 = pictureSwitchManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(C1847130y3g c1847130y3g, C1847130y3g c1847130y3g2, ObservableEmitter<C579520MhP<BaseContent>> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l1 = c1847130y3g;
        this.l0 = c1847130y3g2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C1857330yK8 c1857330yK8, ImBaseSearchActivity imBaseSearchActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1857330yK8;
        this.l1 = imBaseSearchActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Context context, F2FReceivingVideoDialogFragment f2FReceivingVideoDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = f2FReceivingVideoDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Context context, BasePanelFragment basePanelFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = basePanelFragment;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS486S0200000_13(android.view.View r3, com.ss.android.ugc.aweme.feed.model.Aweme r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 22 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS486S0200000_13.<init>(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(View view, IdleTipsUI idleTipsUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = idleTipsUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(View view, DefaultLongClickHandler defaultLongClickHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = defaultLongClickHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(DownloadMedia downloadMedia, RandomAccessFile randomAccessFile, int i) {
        super(1);
        this.$t = i;
        this.l0 = downloadMedia;
        this.l1 = randomAccessFile;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Downloader downloader, DownloadMedia downloadMedia, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloader;
        this.l0 = downloadMedia;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(TaskService taskService, TaskProvider taskProvider, int i) {
        super(1);
        this.$t = i;
        this.l1 = taskService;
        this.l0 = taskProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(TraverseFromType traverseFromType, TraverseFromType traverseFromType2, WeakHashMap<View, Boolean> weakHashMap) {
        super(1);
        this.$t = weakHashMap;
        this.l1 = traverseFromType;
        this.l0 = traverseFromType2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(AbstractMaterialIterator abstractMaterialIterator, AbstractMaterialIterator<DATA, CURSOR, EXTRA> abstractMaterialIterator2, Ref.ObjectRef<CURSOR> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = abstractMaterialIterator;
        this.l0 = abstractMaterialIterator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(DefaultFolderItemIterator defaultFolderItemIterator, C0IFC c0ifc, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultFolderItemIterator;
        this.l0 = c0ifc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(BaseMaterialSelectorViewModel baseMaterialSelectorViewModel, BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel2, InterfaceC546960LQl interfaceC546960LQl) {
        super(1);
        this.$t = interfaceC546960LQl;
        this.l1 = baseMaterialSelectorViewModel;
        this.l0 = baseMaterialSelectorViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(DuxButton duxButton, MixListDialog mixListDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = duxButton;
        this.l1 = mixListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(DuxPopupNotice.Builder builder, C565760M0t c565760M0t, int i) {
        super(1);
        this.$t = i;
        this.l1 = builder;
        this.l0 = c565760M0t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Conversation conversation, FilePreviewActivity filePreviewActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = conversation;
        this.l1 = filePreviewActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Conversation conversation, Conversation conversation2, Function3<? super String, ? super String, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l1 = conversation;
        this.l0 = conversation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Message message, SystemCellUI systemCellUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = systemCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Message message, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Message message, IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryVideoAnimFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(C2FeedDetailDataSource c2FeedDetailDataSource, FeedItemList feedItemList, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2FeedDetailDataSource;
        this.l0 = feedItemList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(CollectCategorySortPresenter collectCategorySortPresenter, CollectCategorySortPresenter collectCategorySortPresenter2, List<C562860Lvd> list) {
        super(1);
        this.$t = list;
        this.l1 = collectCategorySortPresenter;
        this.l0 = collectCategorySortPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(DetectServiceImpl detectServiceImpl, Job job, int i) {
        super(1);
        this.$t = i;
        this.l1 = detectServiceImpl;
        this.l0 = job;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(FavoritesSubFragmentVideoList favoritesSubFragmentVideoList, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l1 = favoritesSubFragmentVideoList;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(BaseDetailBottomOperation baseDetailBottomOperation, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseDetailBottomOperation;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(FeedItemList feedItemList, C2FeedDetailDataSource c2FeedDetailDataSource, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedItemList;
        this.l1 = c2FeedDetailDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(MultiImageSelectionDialog multiImageSelectionDialog, CharSequence charSequence, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiImageSelectionDialog;
        this.l0 = charSequence;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(FeedTreasureBoxLiveViewHolder feedTreasureBoxLiveViewHolder, RollingCoinNumber rollingCoinNumber, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedTreasureBoxLiveViewHolder;
        this.l0 = rollingCoinNumber;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(HotSpotDetailBottomCommentPresenter hotSpotDetailBottomCommentPresenter, C1319820kLB c1319820kLB, int i) {
        super(1);
        this.$t = i;
        this.l1 = hotSpotDetailBottomCommentPresenter;
        this.l0 = c1319820kLB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SayHelloBarUI sayHelloBarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = sayHelloBarUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SendFileChannel sendFileChannel, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = sendFileChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(ChapterShareMessageUpdateHandler chapterShareMessageUpdateHandler, ChapterShareMessageUpdateHandler chapterShareMessageUpdateHandler2, List<Message> list) {
        super(1);
        this.$t = list;
        this.l1 = chapterShareMessageUpdateHandler;
        this.l0 = chapterShareMessageUpdateHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(IncentiveInviteCardHandler incentiveInviteCardHandler, IncentiveInviteCardHandler incentiveInviteCardHandler2, List<Message> list) {
        super(1);
        this.$t = list;
        this.l1 = incentiveInviteCardHandler;
        this.l0 = incentiveInviteCardHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(WebInviteCardHandler webInviteCardHandler, WebInviteCardHandler webInviteCardHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = webInviteCardHandler;
        this.l0 = webInviteCardHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(GroupAIQuickAtCellLogic groupAIQuickAtCellLogic, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupAIQuickAtCellLogic;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(MsgSelectBoxCellLogic msgSelectBoxCellLogic, MsgSelectBoxState msgSelectBoxState, int i) {
        super(1);
        this.$t = i;
        this.l1 = msgSelectBoxCellLogic;
        this.l0 = msgSelectBoxState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(NameCellLogic nameCellLogic, IMUser iMUser, int i) {
        super(1);
        this.$t = i;
        this.l1 = nameCellLogic;
        this.l0 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(PetAIQuickAtCellLogic petAIQuickAtCellLogic, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = petAIQuickAtCellLogic;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(RefCellLogic refCellLogic, RefMsgHint refMsgHint, int i) {
        super(1);
        this.$t = i;
        this.l1 = refCellLogic;
        this.l0 = refMsgHint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(StoryGroupPFPMessageTipsCellLogic storyGroupPFPMessageTipsCellLogic, C527780Kg9 c527780Kg9, int i) {
        super(1);
        this.$t = i;
        this.l1 = storyGroupPFPMessageTipsCellLogic;
        this.l0 = c527780Kg9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(StoryGroupPFPVideoMessageTipsCellLogic storyGroupPFPVideoMessageTipsCellLogic, C527780Kg9 c527780Kg9, int i) {
        super(1);
        this.$t = i;
        this.l1 = storyGroupPFPVideoMessageTipsCellLogic;
        this.l0 = c527780Kg9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SharePictureCellUI sharePictureCellUI, SharePictureContent sharePictureContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = sharePictureCellUI;
        this.l0 = sharePictureContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SubscribeCellLogic subscribeCellLogic, IMUser iMUser, int i) {
        super(1);
        this.$t = i;
        this.l1 = subscribeCellLogic;
        this.l0 = iMUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SystemCellUI systemCellUI, SystemContent systemContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = systemCellUI;
        this.l0 = systemContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(CommentPageContentCell commentPageContentCell, C1746200vQt c1746200vQt, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentPageContentCell;
        this.l0 = c1746200vQt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(GroupInviteDescCellLogic groupInviteDescCellLogic, GroupInviteCardInfo groupInviteCardInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = groupInviteDescCellLogic;
        this.l0 = groupInviteCardInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(StoryVideoShootState storyVideoShootState, StoryVideoShootCellLogic storyVideoShootCellLogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = storyVideoShootState;
        this.l1 = storyVideoShootCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(StoryVideoWaitDuetLogic storyVideoWaitDuetLogic, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = storyVideoWaitDuetLogic;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(AudioSireCellNewStyle audioSireCellNewStyle, DmtTextView dmtTextView, int i) {
        super(1);
        this.$t = i;
        this.l1 = audioSireCellNewStyle;
        this.l0 = dmtTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(StoryGroupPFPViewHolder storyGroupPFPViewHolder, C527780Kg9 c527780Kg9, int i) {
        super(1);
        this.$t = i;
        this.l1 = storyGroupPFPViewHolder;
        this.l0 = c527780Kg9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(StoryGroupPFPVideoViewHolder storyGroupPFPVideoViewHolder, C527780Kg9 c527780Kg9, int i) {
        super(1);
        this.$t = i;
        this.l1 = storyGroupPFPVideoViewHolder;
        this.l0 = c527780Kg9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SystemViewHolder systemViewHolder, SystemContent systemContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = systemViewHolder;
        this.l0 = systemContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(ChatThemeSettingActivity chatThemeSettingActivity, ChatTheme chatTheme, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatThemeSettingActivity;
        this.l0 = chatTheme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(WidgetEditListViewModel widgetEditListViewModel, C550860LcH c550860LcH, int i) {
        super(1);
        this.$t = i;
        this.l1 = widgetEditListViewModel;
        this.l0 = c550860LcH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(IMMediaEditThumbViewHolder iMMediaEditThumbViewHolder, MediaModel mediaModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMMediaEditThumbViewHolder;
        this.l0 = mediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = wallpaperPreviewDialogFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(RecommendWallpaperResponse recommendWallpaperResponse, ChatThemeWallpaperSettingDialogFragment chatThemeWallpaperSettingDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendWallpaperResponse;
        this.l1 = chatThemeWallpaperSettingDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(RecommendWallpaperResponse recommendWallpaperResponse, WallpaperSettingActivity wallpaperSettingActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendWallpaperResponse;
        this.l1 = wallpaperSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(RecommendWallpaperResponse recommendWallpaperResponse, WallpaperSettingDialogFragment wallpaperSettingDialogFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = recommendWallpaperResponse;
        this.l1 = wallpaperSettingDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(FormatChatRoomRootUI formatChatRoomRootUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatChatRoomRootUI;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(ChatFileViewHolder chatFileViewHolder, ChatFileViewHolder chatFileViewHolder2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = chatFileViewHolder;
        this.l0 = chatFileViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(STReflowJoinPanelFlowStep sTReflowJoinPanelFlowStep, C569930MGu c569930MGu, int i) {
        super(1);
        this.$t = i;
        this.l1 = sTReflowJoinPanelFlowStep;
        this.l0 = c569930MGu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(STResourceFlowStep sTResourceFlowStep, C0MHB c0mhb, int i) {
        super(1);
        this.$t = i;
        this.l1 = sTResourceFlowStep;
        this.l0 = c0mhb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(ParticipantUserViewHolder participantUserViewHolder, C569830MGk c569830MGk, int i) {
        super(1);
        this.$t = i;
        this.l1 = participantUserViewHolder;
        this.l0 = c569830MGk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(WorkAroundAvatarImageView workAroundAvatarImageView, GroupChatViewHolder groupChatViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = workAroundAvatarImageView;
        this.l1 = groupChatViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(WorkAroundAvatarImageView workAroundAvatarImageView, NewRipsSessionViewHolder newRipsSessionViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = workAroundAvatarImageView;
        this.l1 = newRipsSessionViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(OwnerMsgMediaViewHolder ownerMsgMediaViewHolder, Message message, int i) {
        super(1);
        this.$t = i;
        this.l1 = ownerMsgMediaViewHolder;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(MediaModel mediaModel, MediaModel mediaModel2, TaskCompletionSource<Boolean> taskCompletionSource) {
        super(1);
        this.$t = taskCompletionSource;
        this.l0 = mediaModel;
        this.l1 = mediaModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(LiveFeedHelper liveFeedHelper, LiveFeedHelper liveFeedHelper2, Ref.ObjectRef<Aweme> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = liveFeedHelper;
        this.l0 = liveFeedHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(CompilationCollectedUserFlow compilationCollectedUserFlow, CompilationCollectedUserFlow compilationCollectedUserFlow2, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = compilationCollectedUserFlow;
        this.l0 = compilationCollectedUserFlow2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(CompilationRightBottomIAATaskPresenter compilationRightBottomIAATaskPresenter, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = compilationRightBottomIAATaskPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SeriesDetailOperator seriesDetailOperator, InterfaceC2264641Ddj interfaceC2264641Ddj, int i) {
        super(1);
        this.$t = i;
        this.l1 = seriesDetailOperator;
        this.l0 = interfaceC2264641Ddj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(MediaMixViewHolder mediaMixViewHolder, MixStruct mixStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaMixViewHolder;
        this.l0 = mixStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(ProfileDetailParam profileDetailParam, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileDetailParam;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(QRStyleItemView qRStyleItemView, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = qRStyleItemView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(WatchLaterBottomPresenter watchLaterBottomPresenter, DuxTextView duxTextView, int i) {
        super(1);
        this.$t = i;
        this.l1 = watchLaterBottomPresenter;
        this.l0 = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(AbstractCukaieIterator abstractCukaieIterator, AbstractCukaieIterator<DATA, CURSOR, EXTRA> abstractCukaieIterator2, Ref.ObjectRef<CURSOR> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = abstractCukaieIterator;
        this.l0 = abstractCukaieIterator2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SeriesStructV2 seriesStructV2, C550030Law c550030Law, int i) {
        super(1);
        this.$t = i;
        this.l0 = seriesStructV2;
        this.l1 = c550030Law;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(List list, List<String> list2, LivePartialRefreshHelper livePartialRefreshHelper) {
        super(1);
        this.$t = livePartialRefreshHelper;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Map map, Map<C567520M7n, FolderItemInternal> map2, InterfaceC567760M8l interfaceC567760M8l) {
        super(1);
        this.$t = interfaceC567760M8l;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Set set, Set<? extends Trigger> set2, Trigger trigger) {
        super(1);
        this.$t = trigger;
        this.l0 = set;
        this.l1 = set2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Pair pair, Pair<String, String> pair2, TimeCellLogic timeCellLogic) {
        super(1);
        this.$t = timeCellLogic;
        this.l0 = pair;
        this.l1 = pair2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Function0 function0, Function0<Unit> function02, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Function1 function1, Function1<? super MediaModel, Unit> function12, MediaModel mediaModel) {
        super(1);
        this.$t = mediaModel;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.ObjectRef<C1445005eP> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<ResourceInfo> objectRef2, CountDownLatch countDownLatch) {
        super(1);
        this.$t = countDownLatch;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<Map<String, String>> objectRef2, Ref.DoubleRef doubleRef) {
        super(1);
        this.$t = doubleRef;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<UrlModel> objectRef3) {
        super(1);
        this.$t = objectRef3;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(CompletableDeferred completableDeferred, CompletableDeferred<Object> completableDeferred2, Call<Object> call) {
        super(1);
        this.$t = call;
        this.l1 = completableDeferred;
        this.l0 = completableDeferred2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Deferred deferred, Deferred<? extends C0MS1> deferred2, Continuation<? super C0MS1> continuation) {
        super(1);
        this.$t = continuation;
        this.l1 = deferred;
        this.l0 = deferred2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(HandlerContext handlerContext, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = handlerContext;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(MutexImpl mutexImpl, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = mutexImpl;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(MutexImpl mutexImpl, MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner, int i) {
        super(1);
        this.$t = i;
        this.l0 = mutexImpl;
        this.l1 = cancellableContinuationWithOwner;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((Downloader) aLambdaS486S0200000_13.l1).monitorDownload((Throwable) obj, (DownloadMedia) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((MutexImpl) aLambdaS486S0200000_13.l1).unlock(aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((Runnable) aLambdaS486S0200000_13.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((CollectsCardHandler) aLambdaS486S0200000_13.l1).LJIILJJIL((List) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((WebInviteCardHandler) aLambdaS486S0200000_13.l1).LJIILJJIL((List) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((SharePictureCellUI) aLambdaS486S0200000_13.l1).setContentFollowVisibility((IMUser) obj, (SharePictureContent) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((SystemCellUI) aLambdaS486S0200000_13.l1).logHuolongguoNoticeShow((SystemContent) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((Boolean) obj).booleanValue();
        Function1 function1 = (Function1) aLambdaS486S0200000_13.l0;
        if (function1 != null) {
            function1.invoke((MediaModel) aLambdaS486S0200000_13.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            C0MZM c0mzm = (C0MZM) aLambdaS486S0200000_13.l1;
            C0MZ5 c0mz5 = (C0MZ5) aLambdaS486S0200000_13.l0;
            String displayName = iMUser.getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            c0mzm.LIZJ(c0mz5, displayName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        InterfaceC568000M9j it = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((InterfaceC567760M8l) aLambdaS486S0200000_13.l0).LIZJ((InterfaceC568000M9j) aLambdaS486S0200000_13.l1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((Number) obj).intValue();
        ((LiveFeedHelper) aLambdaS486S0200000_13.l1).LJIILIIL((Aweme) ((Ref.ObjectRef) aLambdaS486S0200000_13.l0).element, "boost");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        CompilationCollectedUserFlow compilationCollectedUserFlow = (CompilationCollectedUserFlow) aLambdaS486S0200000_13.l1;
        compilationCollectedUserFlow.v = false;
        compilationCollectedUserFlow.y = 0;
        ((Function1) aLambdaS486S0200000_13.l0).invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        InterfaceC568000M9j it = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((InterfaceC567820M8r) aLambdaS486S0200000_13.l0).LIZJ((InterfaceC568000M9j) aLambdaS486S0200000_13.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Bundle intentExtras = (Bundle) obj;
        Intrinsics.checkNotNullParameter(intentExtras, "$this$intentExtras");
        intentExtras.putSerializable("key_detail_feed_param", (ProfileDetailParam) aLambdaS486S0200000_13.l1);
        intentExtras.putAll((Bundle) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        WatchLaterBottomPresenter watchLaterBottomPresenter = (WatchLaterBottomPresenter) aLambdaS486S0200000_13.l1;
        DuxTextView duxTextView = (DuxTextView) aLambdaS486S0200000_13.l0;
        Intrinsics.checkNotNull(duxTextView);
        watchLaterBottomPresenter.T(duxTextView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        QmiHandler.removeCallbacks2(((HandlerContext) aLambdaS486S0200000_13.l1).handler, (Runnable) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((MutexImpl) aLambdaS486S0200000_13.l0).unlock(((MutexImpl.CancellableContinuationWithOwner) aLambdaS486S0200000_13.l1).owner);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        InterfaceC568000M9j it = (InterfaceC568000M9j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((InterfaceC567750M8k) aLambdaS486S0200000_13.l0).LIZJ((InterfaceC568000M9j) aLambdaS486S0200000_13.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((BaseMaterialSelectorViewModel) aLambdaS486S0200000_13.l1).Zk1(it, (InterfaceC546960LQl) aLambdaS486S0200000_13.l0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.ies.bullet.service.base.ResourceInfo, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ?? it = (ResourceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Ref.ObjectRef) aLambdaS486S0200000_13.l1).element = it;
        ((CountDownLatch) aLambdaS486S0200000_13.l0).countDown();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object, java.util.Map] */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ?? params = (Map) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        ((Ref.ObjectRef) aLambdaS486S0200000_13.l0).element = params;
        ((Ref.DoubleRef) aLambdaS486S0200000_13.l1).element = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        TaskItem it = (TaskItem) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Long groupId = it.getGroupId();
        if (groupId != null) {
            ((TaskService) aLambdaS486S0200000_13.l1).updateProgressAndSendGroupProgress(groupId.longValue(), (TaskProvider) aLambdaS486S0200000_13.l0, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Call call;
        if (((CompletableDeferred) aLambdaS486S0200000_13.l1).isCancelled() && (call = (Call) aLambdaS486S0200000_13.l0) != null) {
            call.cancel();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C551560LdP transitionInfo = (C551560LdP) obj;
        Intrinsics.checkNotNullParameter(transitionInfo, "$this$transitionInfo");
        transitionInfo.LIZ = (View) aLambdaS486S0200000_13.l0;
        transitionInfo.LIZIZ = (Aweme) aLambdaS486S0200000_13.l1;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C0MEN c0men = (C0MEN) aLambdaS486S0200000_13.l1;
        if (c0men != null) {
            c0men.e = false;
        }
        ((Ref.BooleanRef) aLambdaS486S0200000_13.l0).element = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C551560LdP transitionInfo = (C551560LdP) obj;
        Intrinsics.checkNotNullParameter(transitionInfo, "$this$transitionInfo");
        transitionInfo.LIZ = (View) aLambdaS486S0200000_13.l1;
        transitionInfo.LIZIZ = (Aweme) aLambdaS486S0200000_13.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Integer num = (Integer) obj;
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS486S0200000_13.l1;
        Intrinsics.checkNotNull(num);
        favoritesSubFragmentVideoList.pW(num.intValue(), (TextView) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        return ((MFMsgReachComponent) aLambdaS486S0200000_13.l1).LLFZ(((C1021510ca2) aLambdaS486S0200000_13.l0).LIZIZ, "onMsgReachUpdated", ((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        final Boolean bool = (Boolean) obj;
        View view = ((HotSpotDetailBottomCommentPresenter) aLambdaS486S0200000_13.l1).getView();
        final C1319820kLB c1319820kLB = (C1319820kLB) aLambdaS486S0200000_13.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LON
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0LML c0lml;
                if (bool.booleanValue()) {
                    if (BravoCommentDetailFeedInputOptAB.LIZIZ()) {
                        DetailBottomManagerFragment detailBottomManagerFragment = c1319820kLB.e.r;
                        if (detailBottomManagerFragment != null && (c0lml = detailBottomManagerFragment.f9334m) != null) {
                            c0lml.ON(false);
                            return;
                        }
                        return;
                    }
                    C0LML c0lmlLLLLILI = c1319820kLB.e.LLLLILI();
                    if (c0lmlLLLLILI == null) {
                        return;
                    }
                    c0lmlLLLLILI.ON(false);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        IMLog iMLog = IMLog.LIZ;
        ((CollectsCardHandler) aLambdaS486S0200000_13.l1).LJIILJJIL((List) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS486S0200000_13.l1;
        int i = intRef.element + 1;
        intRef.element = i;
        C1445005eP c1445005eP = (C1445005eP) ((Ref.ObjectRef) aLambdaS486S0200000_13.l0).element;
        if (c1445005eP != null) {
            c1445005eP.LIZ(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        IMLog iMLog = IMLog.LIZ;
        ((WebInviteCardHandler) aLambdaS486S0200000_13.l1).LJIILJJIL((List) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String conversationId;
        Message currentMessage = ((SystemCellUI) aLambdaS486S0200000_13.l1).getCurrentMessage();
        if (currentMessage != null) {
            conversationId = currentMessage.getConversationId();
        } else {
            conversationId = null;
        }
        C1748790vV4.LJ(((SystemContent) aLambdaS486S0200000_13.l0).getType(), conversationId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        GroupInviteDescCellLogic groupInviteDescCellLogic = (GroupInviteDescCellLogic) aLambdaS486S0200000_13.l1;
        groupInviteDescCellLogic.setState(new ALambdaS236S0300000_13(groupInviteDescCellLogic, (IMUser) obj, (GroupInviteCardInfo) aLambdaS486S0200000_13.l0, 15));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String conversationId;
        Message messageZ2 = ((SystemViewHolder) aLambdaS486S0200000_13.l1).Z2();
        if (messageZ2 != null) {
            conversationId = messageZ2.getConversationId();
        } else {
            conversationId = null;
        }
        C1748790vV4.LJ(((SystemContent) aLambdaS486S0200000_13.l0).getType(), conversationId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((DefaultBroadcastSource) aLambdaS486S0200000_13.l1).LIZIZ((C567770M8m) aLambdaS486S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment = (WallpaperPreviewDialogFragment) aLambdaS486S0200000_13.l1;
        View view = (View) aLambdaS486S0200000_13.l0;
        Intrinsics.checkNotNull(view);
        wallpaperPreviewDialogFragment.initView(view);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((DefaultBroadcastSource) aLambdaS486S0200000_13.l1).LIZIZ((C567770M8m) aLambdaS486S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        final STShootResult sTShootResult = (STShootResult) obj;
        final STResourceFlowStep sTResourceFlowStep = (STResourceFlowStep) aLambdaS486S0200000_13.l1;
        final C0MHB c0mhb = (C0MHB) aLambdaS486S0200000_13.l0;
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0MHf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC570150MHq handler;
                if (!sTResourceFlowStep.LIZIZ.LIZJ) {
                    STShootResult sTShootResult2 = sTShootResult;
                    if (sTShootResult2 != null && (handler = sTShootResult2.getHandler()) != null) {
                        handler.onNext(null);
                    }
                    STShootResult sTShootResult3 = sTShootResult;
                    if (sTShootResult3 != null) {
                        sTShootResult3.setHandler(null);
                    }
                }
                c0mhb.LJI = sTShootResult;
                STResourceFlowStep sTResourceFlowStep2 = sTResourceFlowStep;
                InterfaceC570160MHr interfaceC570160MHr = sTResourceFlowStep2.LIZ;
                if (interfaceC570160MHr != null) {
                    interfaceC570160MHr.LIZ(sTResourceFlowStep2, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        C1744080vNT.LJI(((C1847130y3g) aLambdaS486S0200000_13.l1).LIZJ, newSharePackage, LinkScene.OUT_SHARE);
        C1847130y3g c1847130y3g = (C1847130y3g) aLambdaS486S0200000_13.l1;
        c1847130y3g.getClass();
        c1847130y3g.LIZJ = newSharePackage;
        ((ObservableEmitter) aLambdaS486S0200000_13.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        C1744080vNT.LJI(((C1847130y3g) aLambdaS486S0200000_13.l1).LIZJ, newSharePackage, LinkScene.OUT_SHARE);
        C1847130y3g c1847130y3g = (C1847130y3g) aLambdaS486S0200000_13.l1;
        c1847130y3g.getClass();
        c1847130y3g.LIZJ = newSharePackage;
        ((ObservableEmitter) aLambdaS486S0200000_13.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        LoadMoreStatus loadMoreStatus = (LoadMoreStatus) obj;
        if (loadMoreStatus == LoadMoreStatus.LOAD_SUCCESS) {
            ((C1857330yK8) aLambdaS486S0200000_13.l0).resetLoadMoreState();
        } else if (loadMoreStatus == LoadMoreStatus.LOAD_SUCCESS_AND_OVER) {
            ((C1857330yK8) aLambdaS486S0200000_13.l0).LLLLLLLLLL();
        } else if (loadMoreStatus == LoadMoreStatus.LOAD_ERROR) {
            ((C1857330yK8) aLambdaS486S0200000_13.l0).LLLLLLLZIL((RecyclerView) ((ImBaseSearchActivity) aLambdaS486S0200000_13.l1).f10883m.getValue(), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C551560LdP transitionInfo = (C551560LdP) obj;
        Intrinsics.checkNotNullParameter(transitionInfo, "$this$transitionInfo");
        View view = (View) aLambdaS486S0200000_13.l1;
        transitionInfo.LIZ = view;
        transitionInfo.LIZIZ = (Aweme) aLambdaS486S0200000_13.l0;
        transitionInfo.LIZJ = false;
        if (view != null) {
            transitionInfo.LIZLLL = new C0WV2(view);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        ChangeQRStyleFragmentVM changeQRStyleFragmentVMLIZ;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QRStyleItemBean qRStyleItemBean = ((QRStyleItemView) aLambdaS486S0200000_13.l1).d;
        if (qRStyleItemBean != null) {
            Context context = (Context) aLambdaS486S0200000_13.l0;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ChangeQRStyleFragment")) != null && (changeQRStyleFragmentVMLIZ = C0LQQ.LIZ(fragmentFindFragmentByTag)) != null) {
                changeQRStyleFragmentVMLIZ.Yk1(qRStyleItemBean, context);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AhaUtil.Companion.getClass();
        Context context = (Context) aLambdaS486S0200000_13.l0;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            C2Feed c2Feed = ((BasePanelFragment) aLambdaS486S0200000_13.l1).d;
            if (c2Feed != null) {
                c2Feed.LJJIII(C2FeedState.ERROR);
            }
            ((BasePanelFragment) aLambdaS486S0200000_13.l1).JV();
        } else {
            ((BasePanelFragment) aLambdaS486S0200000_13.l1).jC();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Pair result = (Pair) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractCukaieIterator abstractCukaieIterator = (AbstractCukaieIterator) aLambdaS486S0200000_13.l1;
        Object obj2 = abstractCukaieIterator.LIZIZ;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS486S0200000_13.l0;
        synchronized (obj2) {
            if (abstractCukaieIterator.LJFF(objectRef.element, abstractCukaieIterator.LIZ.get())) {
                abstractCukaieIterator.LIZ.set(result.getFirst());
            }
        }
        return (Pair) result.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        MutexImpl.owner$volatile$FU.set((MutexImpl) aLambdaS486S0200000_13.l0, ((MutexImpl.CancellableContinuationWithOwner) aLambdaS486S0200000_13.l1).owner);
        ((MutexImpl) aLambdaS486S0200000_13.l0).unlock(((MutexImpl.CancellableContinuationWithOwner) aLambdaS486S0200000_13.l1).owner);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        List<Aweme> listEmptyList;
        List updateData = (List) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        C2FeedDetailDataSource c2FeedDetailDataSource = (C2FeedDetailDataSource) aLambdaS486S0200000_13.l1;
        FeedItemList feedItemList = (FeedItemList) aLambdaS486S0200000_13.l0;
        if (feedItemList == null || (listEmptyList = feedItemList.getItems()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        updateData.addAll(c2FeedDetailDataSource.LJJ(listEmptyList));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        boolean z;
        CollectCategorySortPresenter collectCategorySortPresenter = (CollectCategorySortPresenter) aLambdaS486S0200000_13.l1;
        List<C562860Lvd> list = collectCategorySortPresenter.e;
        if (list == null) {
            list = (List) aLambdaS486S0200000_13.l0;
        }
        collectCategorySortPresenter.e = list;
        List<C562860Lvd> list2 = (List) aLambdaS486S0200000_13.l0;
        InterfaceC567690M8e interfaceC567690M8e = (InterfaceC567690M8e) collectCategorySortPresenter.mView;
        if (interfaceC567690M8e == null) {
            z = true;
        } else {
            interfaceC567690M8e.ih0(list2);
            z = false;
        }
        collectCategorySortPresenter.f = z;
        ((CollectCategorySortPresenter) aLambdaS486S0200000_13.l1).g = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((DetectServiceImpl) aLambdaS486S0200000_13.l1).LIZJ().LIZJ(true);
        AtomicReference<Job> atomicReference = ((DetectServiceImpl) aLambdaS486S0200000_13.l1).LIZJ;
        Job job = (Job) aLambdaS486S0200000_13.l0;
        while (!atomicReference.compareAndSet(job, null) && atomicReference.get() == job) {
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        Uploader.AnonymousClass3 anonymousClass3 = (Uploader.AnonymousClass3) aLambdaS486S0200000_13.l1;
        anonymousClass3.$progressFn.invoke(new ItemProgress(anonymousClass3.$env.getSize(), ((Ref.LongRef) aLambdaS486S0200000_13.l0).element + jLongValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setContentDescription("关闭");
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS26S0200000_13((DuxPopupNotice.Builder) aLambdaS486S0200000_13.l1, (C565760M0t) aLambdaS486S0200000_13.l0, 14));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Member member;
        IMMember iMMember = (IMMember) obj;
        if (iMMember != null && (member = iMMember.getMember()) != null) {
            ((Map) aLambdaS486S0200000_13.l1).put("a:s_sender_nickname", member.getAlias());
        }
        ((Function0) aLambdaS486S0200000_13.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Unit it = (Unit) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC581000Mjn multiMsgCompatible = ((MsgSelectBoxCellLogic) aLambdaS486S0200000_13.l1).getMultiMsgCompatible();
        if (multiMsgCompatible != null) {
            multiMsgCompatible.handleMsgSelected(!((MsgSelectBoxState) aLambdaS486S0200000_13.l0).isSelected(), ((MsgSelectBoxCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage());
        }
        ((MsgSelectBoxCellLogic) aLambdaS486S0200000_13.l1).setState(AFLambdaS354S0000000_2.get$arr$(131));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String strLJIIJ;
        NameState setState = (NameState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (((NameCellLogic) aLambdaS486S0200000_13.l1).getSessionInfo().isConsultChat()) {
            strLJIIJ = ((IMUser) aLambdaS486S0200000_13.l0).getNickName();
            if (strLJIIJ == null) {
                strLJIIJ = "";
            }
        } else {
            strLJIIJ = C1729700v0H.LJIIJ(((NameCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage(), (IMUser) aLambdaS486S0200000_13.l0, ((NameCellLogic) aLambdaS486S0200000_13.l1).getConversationId());
        }
        return setState.copy(strLJIIJ, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        PetAIAtState setState = (PetAIAtState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new PetAIAtState(((PetAIQuickAtCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage(), ((Ref.BooleanRef) aLambdaS486S0200000_13.l0).element, Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon_wallpaper), Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon), new ALambdaS897S0100000_13((PetAIQuickAtCellLogic) aLambdaS486S0200000_13.l1, 228));
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        RefState setState = (RefState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new RefState(((RefCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage(), (RefMsgHint) aLambdaS486S0200000_13.l0, ((RefCellLogic) aLambdaS486S0200000_13.l1).isSelfMessage(), false, ((RefCellLogic) aLambdaS486S0200000_13.l1).getCellInteract().isWallpaperFinalSet(), null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        SubscribeContent subscribeContent;
        UrlModel avatarThumb;
        SubscribeState setState = (SubscribeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message message = ((SubscribeCellLogic) aLambdaS486S0200000_13.l1).getSplitData().LIZ;
        T t2 = ((SubscribeCellLogic) aLambdaS486S0200000_13.l1).getSplitData().LIZIZ;
        String nickname = null;
        if (t2 instanceof SubscribeContent) {
            subscribeContent = (SubscribeContent) t2;
        } else {
            subscribeContent = null;
        }
        IMUser iMUser = (IMUser) aLambdaS486S0200000_13.l0;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        IMUser iMUser2 = (IMUser) aLambdaS486S0200000_13.l0;
        if (iMUser2 != null) {
            nickname = iMUser2.getNickname();
        }
        return new SubscribeState(message, subscribeContent, avatarThumb, nickname);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ShareAvatarState setState = (ShareAvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, setState.placeholerImage, (String) ((Ref.ObjectRef) aLambdaS486S0200000_13.l0).element, (UrlModel) ((Ref.ObjectRef) aLambdaS486S0200000_13.l1).element, setState.contentClick, setState.reportListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZ = C0MZW.LIZ(((StoryVideoShootState) aLambdaS486S0200000_13.l0).getContent(), false);
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1738940vFB.LIZ.LIZ(strLIZ, context, ((StoryVideoShootCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage(), ((StoryVideoShootCellLogic) aLambdaS486S0200000_13.l1).getSessionInfo(), ((StoryVideoShootState) aLambdaS486S0200000_13.l0).getContent(), null, "sticker_shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZ = C0MZW.LIZ(((StoryVideoWaitDuetLogic) aLambdaS486S0200000_13.l1).content, true);
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1738940vFB.LIZ.LIZ(strLIZ, context, (Message) aLambdaS486S0200000_13.l0, ((StoryVideoWaitDuetLogic) aLambdaS486S0200000_13.l1).getSessionInfo(), ((StoryVideoWaitDuetLogic) aLambdaS486S0200000_13.l1).content, null, "sticker_shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        StoryVideoWaitDuetState setState = (StoryVideoWaitDuetState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean zLIZIZ = C0MZZ.LIZIZ((Message) aLambdaS486S0200000_13.l0, ((StoryVideoWaitDuetLogic) aLambdaS486S0200000_13.l1).content);
        StoryVideoWaitDuetLogic storyVideoWaitDuetLogic = (StoryVideoWaitDuetLogic) aLambdaS486S0200000_13.l1;
        StoryVideoContent storyVideoContent = storyVideoWaitDuetLogic.content;
        Message message = (Message) aLambdaS486S0200000_13.l0;
        return new StoryVideoWaitDuetState(zLIZIZ, storyVideoContent, message, new ALambdaS486S0200000_13(storyVideoWaitDuetLogic, message, 68));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Pair result = (Pair) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractMaterialIterator abstractMaterialIterator = (AbstractMaterialIterator) aLambdaS486S0200000_13.l1;
        Object obj2 = abstractMaterialIterator.b;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS486S0200000_13.l0;
        synchronized (obj2) {
            if (abstractMaterialIterator.LIZLLL(objectRef.element, abstractMaterialIterator.a.get())) {
                abstractMaterialIterator.a.set(result.getFirst());
            }
        }
        return (Pair) result.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String uuid;
        Message currentMsg;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC576170Mc0 interfaceC576170Mc0 = ((AudioSireCellNewStyle) aLambdaS486S0200000_13.l1).e;
        if (interfaceC576170Mc0 != null && (currentMsg = interfaceC576170Mc0.getCurrentMsg()) != null) {
            uuid = currentMsg.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(it, uuid)) {
            ((AudioSireCellNewStyle) aLambdaS486S0200000_13.l1).LJJIIZ((DmtTextView) aLambdaS486S0200000_13.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((ChatThemeSettingActivity) aLambdaS486S0200000_13.l1), null, null, new ChatThemeSettingActivity$complete$1$1((ChatThemeSettingActivity) aLambdaS486S0200000_13.l1, (ChatTheme) aLambdaS486S0200000_13.l0, ChatThemeSettingUtils.LJ((ChatThemeSettingActivity) aLambdaS486S0200000_13.l1, AFLambdaS367S0000000_13.get$arr$(125)), null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        RecommendWallpaperResponse recommendWallpaperResponse = (RecommendWallpaperResponse) obj;
        List<C553100Lft> listLJJLIIIJLJLI = recommendWallpaperResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsJVMKt.listOf(new C553100Lft("", "", "", "", ""));
        }
        RecommendWallpaperResponse recommendWallpaperResponse2 = (RecommendWallpaperResponse) aLambdaS486S0200000_13.l0;
        if (recommendWallpaperResponse2 == null || !((ChatThemeWallpaperSettingDialogFragment) aLambdaS486S0200000_13.l1).checkDefaultWallpaperCacheValid(recommendWallpaperResponse, recommendWallpaperResponse2)) {
            C553310LgE.LJFF(recommendWallpaperResponse, ((ChatThemeWallpaperSettingDialogFragment) aLambdaS486S0200000_13.l1).themeId);
            ((ChatThemeWallpaperSettingDialogFragment) aLambdaS486S0200000_13.l1).bindData(listLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((ArrayList) ((WidgetEditListViewModel) aLambdaS486S0200000_13.l1).e).clear();
        List<C552500Lev> list = ((WidgetEditListViewModel) aLambdaS486S0200000_13.l1).e;
        List<C552500Lev> data = ((WidgetFriendInfoResponse) obj).getData();
        if (data == null) {
            data = new ArrayList<>();
        }
        ((ArrayList) list).addAll(data);
        ((WidgetEditListViewModel) aLambdaS486S0200000_13.l1).kl1().setValue((C550860LcH) aLambdaS486S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            Conversation conversation = (Conversation) aLambdaS486S0200000_13.l0;
            FilePreviewActivity filePreviewActivity = (FilePreviewActivity) aLambdaS486S0200000_13.l1;
            String reportUniqueId = iMUser.getReportUniqueId();
            Message message = ((FilePreviewActivity) aLambdaS486S0200000_13.l1).e;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                message = null;
            }
            ConversationExtKt.LLJJJJLIIL(conversation, filePreviewActivity, iMUser, reportUniqueId, null, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(message.getMsgId())), "media_detail_popup", null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        RecommendWallpaperResponse recommendWallpaperResponse = (RecommendWallpaperResponse) obj;
        List<C553100Lft> listLJJLIIIJLJLI = recommendWallpaperResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = CollectionsKt__CollectionsJVMKt.listOf(new C553100Lft("", "", "", "", ""));
        }
        RecommendWallpaperResponse recommendWallpaperResponse2 = (RecommendWallpaperResponse) aLambdaS486S0200000_13.l0;
        if (recommendWallpaperResponse2 == null || !((WallpaperSettingDialogFragment) aLambdaS486S0200000_13.l1).checkDefaultWallpaperCacheValid(recommendWallpaperResponse, recommendWallpaperResponse2)) {
            C553310LgE.LIZLLL(recommendWallpaperResponse);
            ((WallpaperSettingDialogFragment) aLambdaS486S0200000_13.l1).bindData(listLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C558270LoE c558270LoE = (C558270LoE) obj;
        if (!((FormatChatRoomRootUI) aLambdaS486S0200000_13.l1).getSessionInfo().getFromHalfScreen()) {
            FormatChatRoomRootUI formatChatRoomRootUI = (FormatChatRoomRootUI) aLambdaS486S0200000_13.l1;
            formatChatRoomRootUI.changeViewBgByChatFullWallpaperOrLoadByFragment((View) aLambdaS486S0200000_13.l0, c558270LoE.LIZIZ, formatChatRoomRootUI.getSessionInfo().getLoadingByFragmentInFullScreen());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            final String strLJIILL = C1729700v0H.LJIILL(iMUser, true, "member.name", ((ChatFileViewHolder) aLambdaS486S0200000_13.l1).f);
            final String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114078);
            Object value = ((ChatFileViewHolder) aLambdaS486S0200000_13.l1).e.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            final ChatFileViewHolder chatFileViewHolder = (ChatFileViewHolder) aLambdaS486S0200000_13.l1;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS486S0200000_13.l0;
            TimonTransmit.android_view_View_post((View) value, new Runnable() { // from class: X.0LmE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextViewH2 = chatFileViewHolder.h2();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(objectRef.element);
                    sb.append(strLJIILL);
                    sb.append(strLJFF);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
                    TextPaint paint = chatFileViewHolder.h2().getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                    Object value2 = chatFileViewHolder.e.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    duxTextViewH2.setText(C21594819Wl.LIZIZ(spannableStringBuilder, paint, ((View) value2).getWidth(), 1, strLJFF.length(), (int) chatFileViewHolder.h2().getPaint().measureText(strLJFF)));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Throwable th = (Throwable) obj;
        if (th == null) {
            Object completed = ((Deferred) aLambdaS486S0200000_13.l1).getCompleted();
            Continuation continuation = (Continuation) aLambdaS486S0200000_13.l0;
            Result.m1866constructorimpl(completed);
            continuation.resumeWith(completed);
        } else {
            Continuation continuation2 = (Continuation) aLambdaS486S0200000_13.l0;
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            continuation2.resumeWith(objCreateFailure);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            PictureSwitchManager pictureSwitchManager = (PictureSwitchManager) aLambdaS486S0200000_13.l1;
            pictureSwitchManager.getClass();
            pictureSwitchManager.e = PictureSwitchManager.LIZ(bitmap, false);
            pictureSwitchManager.g = PictureSwitchManager.LIZ(C0OEA.LIZ(bitmap, 9, 9, Bitmap.Config.RGB_565, 1.0f), false);
        } else {
            PictureSwitchManager pictureSwitchManager2 = (PictureSwitchManager) aLambdaS486S0200000_13.l1;
            pictureSwitchManager2.e = null;
            pictureSwitchManager2.g = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Function0<Unit> dismissCallback = (Function0) obj;
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        ((STReflowJoinPanelFlowStep) aLambdaS486S0200000_13.l1).getClass();
        sb.append(FlowModuleTag.REFLOW_JOIN_PANEL.getValue());
        sb.append("btnClickAction invoke");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((C569930MGu) aLambdaS486S0200000_13.l0).LJIJJ = dismissCallback;
        STReflowJoinPanelFlowStep sTReflowJoinPanelFlowStep = (STReflowJoinPanelFlowStep) aLambdaS486S0200000_13.l1;
        InterfaceC570160MHr interfaceC570160MHr = sTReflowJoinPanelFlowStep.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZ(sTReflowJoinPanelFlowStep, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CancellationException) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("job cancelled, media=");
            sb.append(((DownloadMedia) aLambdaS486S0200000_13.l0).getCloudId());
            logHelper.i("Downloader", StringBuilderCache.release(sb));
        } else if (th != null) {
            LogHelper logHelper2 = LogHelper.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("job got error. media=");
            sb2.append(((DownloadMedia) aLambdaS486S0200000_13.l0).getCloudId());
            logHelper2.e("Downloader", StringBuilderCache.release(sb2));
        } else {
            LogHelper logHelper3 = LogHelper.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("job complete normally. media=");
            sb3.append(((DownloadMedia) aLambdaS486S0200000_13.l0).getCloudId());
            logHelper3.d("Downloader", StringBuilderCache.release(sb3));
        }
        IOUtils.close((RandomAccessFile) aLambdaS486S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Long lValueOf;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            String uid = iMUser.getUid();
            Message message = null;
            if (uid != null) {
                lValueOf = Long.valueOf(Long.parseLong(uid));
            } else {
                lValueOf = null;
            }
            Message message2 = ((C561840Ltz) aLambdaS486S0200000_13.l1).c;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curMessage");
            } else {
                message = message2;
            }
            if (Intrinsics.areEqual(lValueOf, Long.valueOf(message.getSender()))) {
                ((C561840Ltz) aLambdaS486S0200000_13.l1).LIZ(iMUser);
                ((C561840Ltz) aLambdaS486S0200000_13.l1).LIZIZ((Message) aLambdaS486S0200000_13.l0, iMUser);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        int[] iArr = (int[]) obj;
        if (iArr != null) {
            ((MediaModel) aLambdaS486S0200000_13.l0).setWidth(iArr[0]);
            ((MediaModel) aLambdaS486S0200000_13.l0).setHeight(iArr[1]);
            ((MediaModel) aLambdaS486S0200000_13.l0).setResized(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaLegalityCheck ensureVideoSizeInfoInternal success: ");
            sb.append(((MediaModel) aLambdaS486S0200000_13.l0).getWidth());
            sb.append(", ");
            sb.append(((MediaModel) aLambdaS486S0200000_13.l0).getHeight());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            ((TaskCompletionSource) aLambdaS486S0200000_13.l1).trySetResult(Boolean.TRUE);
        } else {
            ((TaskCompletionSource) aLambdaS486S0200000_13.l1).trySetResult(Boolean.FALSE);
            CrashlyticsWrapper.log("MediaLegalityCheck ensureVideoSizeInfoInternal failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String mediaPropList;
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ImTakeSameStyleAddBtnSetting.LIZ() && ((MediaModel) aLambdaS486S0200000_13.l1).getEffectId() == null) {
            MediaModel mediaModel = (MediaModel) aLambdaS486S0200000_13.l1;
            MediaHelper.INSTANCE.getClass();
            String strLJ = MediaHelper.LJ(mediaModel);
            if (strLJ != null && strLJ.length() != 0) {
                mediaPropList = PlatformAbility.LIZIZ.getCamera().getMediaPropList(strLJ);
                if (mediaPropList == null) {
                }
                ((MediaModel) aLambdaS486S0200000_13.l1).setEffectId(mediaPropList);
            } else {
                IMLog.LIZJ("??ylq getMediaPropList filePath is null");
            }
            mediaPropList = "";
            ((MediaModel) aLambdaS486S0200000_13.l1).setEffectId(mediaPropList);
        }
        Function1 function1 = (Function1) aLambdaS486S0200000_13.l0;
        if (function1 != null) {
            function1.invoke((MediaModel) aLambdaS486S0200000_13.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        UrlModel displayAvatar;
        IMUser iMUser = (IMUser) obj;
        C555440Ljf c555440Ljf = new C555440Ljf((WorkAroundAvatarImageView) aLambdaS486S0200000_13.l0);
        c555440Ljf.LIZ("cause_GroupChatViewHolder");
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(((GroupChatViewHolder) aLambdaS486S0200000_13.l1).itemView.getContext(), R.drawable.__res_0x7f082894);
        Drawable drawable = ContextCompat.getDrawable(((GroupChatViewHolder) aLambdaS486S0200000_13.l1).itemView.getContext(), R.drawable.__res_0x7f082894);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = drawable;
        frescoLoadParams.LJJI = true;
        if (iMUser != null) {
            displayAvatar = iMUser.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        c555440Ljf.LIZ.setUrlModel(displayAvatar);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        UrlModel displayAvatar;
        IMUser iMUser = (IMUser) obj;
        C555440Ljf c555440Ljf = new C555440Ljf((WorkAroundAvatarImageView) aLambdaS486S0200000_13.l0);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        c555440Ljf.LIZ.LJJIIJ = ContextCompat.getDrawable(((NewRipsSessionViewHolder) aLambdaS486S0200000_13.l1).itemView.getContext(), R.drawable.__res_0x7f082894);
        Drawable drawable = ContextCompat.getDrawable(((NewRipsSessionViewHolder) aLambdaS486S0200000_13.l1).itemView.getContext(), R.drawable.__res_0x7f082894);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = drawable;
        frescoLoadParams.LJJI = true;
        c555440Ljf.LIZ("cause_NewRipsSessionViewHolder");
        if (iMUser != null) {
            displayAvatar = iMUser.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        c555440Ljf.LIZ.setUrlModel(displayAvatar);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        BatchDetailList batchDetailList = (BatchDetailList) obj;
        List<Aweme> awemeList = batchDetailList.getAwemeList();
        if (awemeList != null) {
            OwnerMsgMediaViewHolder ownerMsgMediaViewHolder = (OwnerMsgMediaViewHolder) aLambdaS486S0200000_13.l1;
            Message message = (Message) aLambdaS486S0200000_13.l0;
            if (!awemeList.isEmpty()) {
                ownerMsgMediaViewHolder.p2(C1754270vdu.LIZIZ().LJJJZ(awemeList.get(0)), message);
            }
        }
        List<AwemeFilter> filterList = batchDetailList.getFilterList();
        if (filterList != null) {
            OwnerMsgMediaViewHolder ownerMsgMediaViewHolder2 = (OwnerMsgMediaViewHolder) aLambdaS486S0200000_13.l1;
            Message message2 = (Message) aLambdaS486S0200000_13.l0;
            if (!filterList.isEmpty()) {
                ownerMsgMediaViewHolder2.p2(C1754270vdu.LIZIZ().LJJJZ(filterList.get(0)), message2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("exempt_impression_count", ((List) aLambdaS486S0200000_13.l0).size());
        eventMapBuilderNewBuilder.appendParam("return_count", 0);
        eventMapBuilderNewBuilder.appendParam("replace_count", 0);
        eventMapBuilderNewBuilder.appendParam("replace_success", 0);
        eventMapBuilderNewBuilder.appendParam("refresh_fail_reason", 0);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "hot_refresh_interval");
        eventMapBuilderNewBuilder.appendParam("room_ids_before", "");
        eventMapBuilderNewBuilder.appendParam("request_ids_before", "");
        eventMapBuilderNewBuilder.appendParam("room_ids_after", "");
        eventMapBuilderNewBuilder.appendParam("request_ids_after", "");
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        LivePartialRefreshHelper livePartialRefreshHelper = (LivePartialRefreshHelper) aLambdaS486S0200000_13.l1;
        Intrinsics.checkNotNull(mapBuilder);
        livePartialRefreshHelper.getClass();
        LivePartialRefreshHelper.LIZ(mapBuilder);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DoubleBallLoadingDialog doubleBallLoadingDialog = ((CompilationRightBottomIAATaskPresenter) aLambdaS486S0200000_13.l1).c;
        if (doubleBallLoadingDialog != null) {
            doubleBallLoadingDialog.dismiss();
        }
        CompilationRightBottomIAATaskPresenter compilationRightBottomIAATaskPresenter = (CompilationRightBottomIAATaskPresenter) aLambdaS486S0200000_13.l1;
        compilationRightBottomIAATaskPresenter.c = null;
        compilationRightBottomIAATaskPresenter.j = true;
        compilationRightBottomIAATaskPresenter.V();
        if (zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ad charge success ");
            sb.append(((Aweme) aLambdaS486S0200000_13.l0).getAid());
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ad charge fail ");
            sb2.append(((Aweme) aLambdaS486S0200000_13.l0).getAid());
            StringBuilderCache.release(sb2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        CharSequence charSequence;
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DuxButton duxButton = (DuxButton) aLambdaS486S0200000_13.l0;
        if (zBooleanValue) {
            charSequence = "已收藏";
        } else {
            charSequence = "收藏合集";
        }
        duxButton.setText(charSequence);
        DuxButton duxButton2 = (DuxButton) aLambdaS486S0200000_13.l0;
        if (zBooleanValue) {
            i = R.drawable.__res_0x7f082f0e;
        } else {
            i = R.drawable.__res_0x7f082f15;
        }
        duxButton2.setIconResource(i);
        if (zBooleanValue) {
            ((DuxButton) aLambdaS486S0200000_13.l0).setText("已收藏");
            ((DuxButton) aLambdaS486S0200000_13.l0).setIconTintResource(R.color.__res_0x7f0601f7);
            ((DuxButton) aLambdaS486S0200000_13.l0).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((MixListDialog) aLambdaS486S0200000_13.l1).requireContext().getResources(), R.color.__res_0x7f0601f7));
        } else {
            ((DuxButton) aLambdaS486S0200000_13.l0).setText("收藏合集");
            ((DuxButton) aLambdaS486S0200000_13.l0).setIconTintResource(R.color.TextPrimary);
            ((DuxButton) aLambdaS486S0200000_13.l0).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((MixListDialog) aLambdaS486S0200000_13.l1).requireContext().getResources(), R.color.TextPrimary));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        MediaMixListState it = (MediaMixListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C550020Lav) aLambdaS486S0200000_13.l1).itemView.getContext(), "aweme://playlet/detail");
        smartRouteBuildRoute.withParam("playlet_id", ((SeriesStructV2) aLambdaS486S0200000_13.l0).seriesId);
        smartRouteBuildRoute.withParam("uid", it.getUid());
        smartRouteBuildRoute.withParam("event_type", it.getEnterFrom());
        smartRouteBuildRoute.withParam("enter_method", "direct_click");
        smartRouteBuildRoute.withParam("event_map_json", ((C550020Lav) aLambdaS486S0200000_13.l1).b);
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("uid", it.getUid());
        c0vss.LIZ.putString("sec_uid", it.getSuid());
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChangeQRStyleFragmentVM vm = ((C0LXZ) aLambdaS486S0200000_13.l1).getVm();
        if (vm != null && vm.Zk1()) {
            RelationLog.i("qr_log", "click create aigc, but is managing");
        } else {
            String strLIZLLL = QrCodeConfigExperiments.LIZ().LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            Context context = (Context) aLambdaS486S0200000_13.l0;
            if (!(context instanceof FragmentActivity)) {
                context = null;
            }
            if (strLIZLLL.length() > 0 && context != null) {
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                asyncServiceAsyncSpi.withDialog(context);
                asyncServiceAsyncSpi.execute(new ALambdaS897S0100000_13((C0LXZ) aLambdaS486S0200000_13.l1, 622)).onFailure(AFLambdaS367S0000000_13.get$arr$(189));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C567520M7n folderKey = (C567520M7n) obj;
        Intrinsics.checkNotNullParameter(folderKey, "folderKey");
        Map map = (Map) aLambdaS486S0200000_13.l1;
        InterfaceC567760M8l interfaceC567760M8l = (InterfaceC567760M8l) aLambdaS486S0200000_13.l0;
        Object obj2 = map.get(folderKey);
        Object obj3 = obj2;
        if (obj2 == null) {
            FolderItemInternal folderItemInternal = new FolderItemInternal(folderKey.LIZ, folderKey.LIZIZ);
            for (C0M99 c0m99 : interfaceC567760M8l.w1()) {
                folderItemInternal.d.put(c0m99.LIZ(), new CategoryItemInternal(c0m99.LIZIZ(), c0m99.LIZ()));
            }
            map.put(folderKey, folderItemInternal);
            obj3 = folderItemInternal;
        }
        return (FolderItemInternal) obj3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        boolean z;
        Trigger blackTrigger = (Trigger) obj;
        Intrinsics.checkNotNullParameter(blackTrigger, "blackTrigger");
        int i = 0;
        if (PopViewManagerDelegate.LJIIIIZZ.get(blackTrigger) == null && !PopViewManagerDelegate.LJIIJ(blackTrigger)) {
            z = false;
        } else {
            z = true;
            PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
            Set<Trigger> set = (Set) aLambdaS486S0200000_13.l0;
            popViewManagerDelegate.getClass();
            StringBuilder sb = new StringBuilder();
            for (Trigger trigger : set) {
                i++;
                if (i > 1) {
                    sb.append(", ");
                }
                sb.append(trigger.getTag());
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C19527511Li.LIZ(new ALambdaS142S1200000_13((Trigger) aLambdaS486S0200000_13.l1, blackTrigger, string, 0));
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Context context;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SharedAlbumFeedPresenter sharedAlbumFeedPresenter = (SharedAlbumFeedPresenter) aLambdaS486S0200000_13.l1;
        Long lValueOf = Long.valueOf(((C556930Lm4) aLambdaS486S0200000_13.l0).LIZIZ());
        sharedAlbumFeedPresenter.getClass();
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        if (c1838840xqJ.LIZ().LJIIIIZZ(lValueOf)) {
            InterfaceC559180Lph interfaceC559180LphLIZ = c1838840xqJ.LIZ();
            View view = ((SharedAlbumFeedPresenter) aLambdaS486S0200000_13.l1).d;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            C556930Lm4 c556930Lm4 = (C556930Lm4) aLambdaS486S0200000_13.l0;
            ((SharedAlbumFeedPresenter) aLambdaS486S0200000_13.l1).a.LJJIL();
            interfaceC559180LphLIZ.LJIILIIL(context, c556930Lm4);
        } else {
            SharedAlbumFeedPresenter sharedAlbumFeedPresenter2 = (SharedAlbumFeedPresenter) aLambdaS486S0200000_13.l1;
            if (sharedAlbumFeedPresenter2.f == null) {
                sharedAlbumFeedPresenter2.f = c1838840xqJ.LIZLLL().LJIIIIZZ();
            }
            SharedAlbumFeedPresenter sharedAlbumFeedPresenter3 = (SharedAlbumFeedPresenter) aLambdaS486S0200000_13.l1;
            C0LVK c0lvk = sharedAlbumFeedPresenter3.f;
            if (c0lvk != null) {
                C556930Lm4 c556930Lm42 = (C556930Lm4) aLambdaS486S0200000_13.l0;
                HashMap<String, String> logExtra = sharedAlbumFeedPresenter3.a.LJJIL().logExtra;
                Intrinsics.checkNotNullExpressionValue(logExtra, "logExtra");
                c0lvk.LIZ(it, c556930Lm42, logExtra);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Object objLast;
        PublisherResult publisherResult = (PublisherResult) obj;
        Intrinsics.checkNotNullParameter(publisherResult, "publisherResult");
        List list = (List) ((Function1) aLambdaS486S0200000_13.l1).invoke(publisherResult.LIZ);
        if (!list.isEmpty()) {
            C567570M7s c567570M7s = C567570M7s.LIZ;
            c567570M7s.getClass();
            List<MyMediaModel> list2 = C567570M7s.LIZIZ;
            if (!((ArrayList) list2).isEmpty() && (objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) list2)) != null && ((Comparator) aLambdaS486S0200000_13.l0).compare(CollectionsKt___CollectionsKt.last(list), objLast) < 0) {
                c567570M7s.LIZ();
                synchronized (c567570M7s) {
                    ((ArrayList) list2).addAll(list);
                }
                return publisherResult;
            }
        }
        return publisherResult;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        List<Aweme> listEmptyList;
        List<Aweme> listEmptyList2;
        List updateData = (List) obj;
        Intrinsics.checkNotNullParameter(updateData, "$this$updateData");
        updateData.clear();
        FeedItemList feedItemList = (FeedItemList) aLambdaS486S0200000_13.l0;
        if (feedItemList == null || (listEmptyList = feedItemList.getItems()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        updateData.addAll(listEmptyList);
        ((C2FeedDetailDataSource) aLambdaS486S0200000_13.l1).e.clear();
        C2FeedDetailDataSource c2FeedDetailDataSource = (C2FeedDetailDataSource) aLambdaS486S0200000_13.l1;
        FeedItemList feedItemList2 = (FeedItemList) aLambdaS486S0200000_13.l0;
        if (feedItemList2 == null || (listEmptyList2 = feedItemList2.getItems()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        c2FeedDetailDataSource.LJJ(listEmptyList2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C565760M0t) aLambdaS486S0200000_13.l0).LIZLLL());
        sb.append(' ');
        sb.append(((C565760M0t) aLambdaS486S0200000_13.l0).LIZ());
        textView.setText(StringBuilderCache.release(sb));
        C05DQ.LIZ(textView, ((C565760M0t) aLambdaS486S0200000_13.l0).LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060156), new ALambdaS236S0300000_13((DuxPopupNotice.Builder) aLambdaS486S0200000_13.l1, (C565760M0t) aLambdaS486S0200000_13.l0, textView, 11), AFLambdaS367S0000000_13.get$arr$(63), 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String string;
        ApiServerException apiServerException;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof ApiServerException) || (apiServerException = (ApiServerException) it) == null || (string = apiServerException.getErrorMsg()) == null || string.length() <= 0) {
            string = ((Context) aLambdaS486S0200000_13.l0).getString(R.string.__res_0x7f116223);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, (Context) aLambdaS486S0200000_13.l0, string, null, null, 0, false, null, false, 252, null);
        ((F2FReceivingVideoDialogFragment) aLambdaS486S0200000_13.l1).markFine();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        TextView textView = (TextView) ((MultiImageSelectionDialog) aLambdaS486S0200000_13.l1).findViewById(R.id.rm__res_0x7f0a74ae);
        boolean z2 = true;
        if (num.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        textView.setEnabled(z);
        MultiImageSelectionDialog multiImageSelectionDialog = (MultiImageSelectionDialog) aLambdaS486S0200000_13.l1;
        if (num.intValue() != multiImageSelectionDialog.multiImageAdapter.getItemCount()) {
            z2 = false;
        }
        multiImageSelectionDialog.allSelected = z2;
        ((CompoundButton) ((MultiImageSelectionDialog) aLambdaS486S0200000_13.l1).findViewById(R.id.rm__res_0x7f0a74af)).setChecked(((MultiImageSelectionDialog) aLambdaS486S0200000_13.l1).allSelected);
        MultiImageSelectionDialog multiImageSelectionDialog2 = (MultiImageSelectionDialog) aLambdaS486S0200000_13.l1;
        CharSequence charSequence = (CharSequence) aLambdaS486S0200000_13.l0;
        Intrinsics.checkNotNull(num);
        multiImageSelectionDialog2.refreshSaveBtnText(charSequence, num.intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        int iIntValue;
        C575790MbO c575790MbO = (C575790MbO) obj;
        if (c575790MbO != null) {
            ((SayHelloBarUI) aLambdaS486S0200000_13.l1).mView = new SayHelloBarUI.SayHelloBarViewHolder((SayHelloBarUI) aLambdaS486S0200000_13.l1, (View) aLambdaS486S0200000_13.l0);
            Message message = c575790MbO.LIZ;
            if (message != null) {
                SayHelloBarUI sayHelloBarUI = (SayHelloBarUI) aLambdaS486S0200000_13.l1;
                C575760MbL c575760MbL = sayHelloBarUI.mView;
                if (c575760MbL != null) {
                    c575760MbL.s3();
                }
                C575760MbL c575760MbL2 = sayHelloBarUI.mView;
                if (c575760MbL2 != null) {
                    C0MP3 c0mp3 = new C0MP3(message);
                    Integer num = c575790MbO.LIZIZ;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    c575760MbL2.r2(c0mp3, iIntValue, new ArrayList());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        List<C579600MhX> files = (List) obj;
        Intrinsics.checkNotNullParameter(files, "files");
        SendFileChannel sendFileChannel = (SendFileChannel) aLambdaS486S0200000_13.l1;
        Context context = (Context) aLambdaS486S0200000_13.l0;
        for (C579600MhX c579600MhX : files) {
            C1744080vNT.LIZ(c579600MhX, sendFileChannel.LIZ.LIZ.getConversationId(), LinkScene.SEND_FILE);
            FileMessageSender fileMessageSender = FileMessageSender.LIZ;
            String conversationId = sendFileChannel.LIZ.LIZ.getConversationId();
            C1724660us9 c1724660us9 = new C1724660us9();
            c1724660us9.LIZIZ = "chat_panel_file";
            c1724660us9.LIZ = "chat";
            fileMessageSender.getClass();
            FileMessageSender.LJ(context, conversationId, c579600MhX, c1724660us9);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        GroupAIAtState setState = (GroupAIAtState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((GroupAIQuickAtCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage();
        String enterFromForMob = ((GroupAIQuickAtCellLogic) aLambdaS486S0200000_13.l1).getSessionInfo().getEnterFromForMob();
        if (enterFromForMob == null) {
            enterFromForMob = "";
        }
        return new GroupAIAtState(currentMessage, enterFromForMob, ((Ref.BooleanRef) aLambdaS486S0200000_13.l0).element, Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon_wallpaper), Integer.valueOf(R.drawable.im_bg_back_quick_reply_icon), new ALambdaS897S0100000_13((GroupAIQuickAtCellLogic) aLambdaS486S0200000_13.l1, 220));
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        int i;
        TimeState setState = (TimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Object first = ((Pair) aLambdaS486S0200000_13.l0).getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        String str = (String) first;
        Object second = ((Pair) aLambdaS486S0200000_13.l0).getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        String str2 = (String) second;
        boolean zLJJL = ((TimeCellLogic) aLambdaS486S0200000_13.l1).getCellInteract().LJJL(((TimeCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage());
        boolean zIsWallpaperFinalSet = ((TimeCellLogic) aLambdaS486S0200000_13.l1).getCellInteract().isWallpaperFinalSet();
        if (IMExperienceOpt.LIZ(9)) {
            i = 14;
        } else {
            i = 16;
        }
        return new TimeState(str, str2, zLJJL, zIsWallpaperFinalSet, false, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Integer numValueOf;
        InterfaceC568000M9j interfaceC568000M9j = (InterfaceC568000M9j) obj;
        if (interfaceC568000M9j == null) {
            return null;
        }
        if (((InterfaceC546960LQl) aLambdaS486S0200000_13.l0) != null) {
            InterfaceC567960M9f interfaceC567960M9fLIZIZ = ((InterfaceC568100M9t) ((MaterialAndPreviewCombiner) aLambdaS486S0200000_13.l1).LJIIIIZZ.getValue()).LIZIZ((InterfaceC546960LQl) aLambdaS486S0200000_13.l0);
            if (interfaceC567960M9fLIZIZ == null) {
                return null;
            }
            numValueOf = Integer.valueOf(interfaceC567960M9fLIZIZ.s(interfaceC568000M9j));
        } else {
            InterfaceC568420MAz interfaceC568420MAzLIZ = ((InterfaceC568100M9t) ((MaterialAndPreviewCombiner) aLambdaS486S0200000_13.l1).LJIIIIZZ.getValue()).LIZ();
            if (interfaceC568420MAzLIZ == null) {
                return null;
            }
            numValueOf = Integer.valueOf(interfaceC568420MAzLIZ.mg(interfaceC568000M9j));
        }
        if (numValueOf == null) {
            return null;
        }
        MaterialAndPreviewCombiner materialAndPreviewCombiner = (MaterialAndPreviewCombiner) aLambdaS486S0200000_13.l1;
        InterfaceC546960LQl interfaceC546960LQl = (InterfaceC546960LQl) aLambdaS486S0200000_13.l0;
        numValueOf.intValue();
        return ((C0MBQ) materialAndPreviewCombiner.LJIIIZ.getValue()).LIZIZ(interfaceC546960LQl, numValueOf.intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String str;
        String str2;
        String str3 = C1848800y6N.LIZ;
        if (C20456814uR.LIZIZ((Message) aLambdaS486S0200000_13.l0)) {
            str = "group";
        } else {
            str = "private";
        }
        String conversationId = ((Message) aLambdaS486S0200000_13.l0).getConversationId();
        String strLJJJI = ConversationExtKt.LJJJI(((SystemCellUI) aLambdaS486S0200000_13.l1).conversation);
        String str4 = "";
        if (strLJJJI == null) {
            strLJJJI = "";
        }
        String strLJJJJ = ConversationExtKt.LJJJJ(((SystemCellUI) aLambdaS486S0200000_13.l1).conversation);
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(((SystemCellUI) aLambdaS486S0200000_13.l1).conversation);
        if (strLJJLIIIJLLLLLLLZ == null) {
            strLJJLIIIJLLLLLLLZ = "";
        }
        Map<String, String> ext = ((Message) aLambdaS486S0200000_13.l0).getExt();
        if (ext != null && (str2 = ext.get("fold_msg_count")) != null) {
            str4 = str2;
        }
        C1848800y6N.LLIIIILZ(str, conversationId, str4, "show", strLJJJI, strLJJJJ, strLJJLIIIJLLLLLLLZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        CommentPageContentState setState = (CommentPageContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new CommentPageContentState(((CommentPageContentCell) aLambdaS486S0200000_13.l1).commentContent.getComment(), ((CommentPageContentCell) aLambdaS486S0200000_13.l1).commentContent.getYszCoverUrl(), ((CommentPageContentCell) aLambdaS486S0200000_13.l1).commentContent.getJumpUrl(), Boolean.valueOf(((CommentPageContentCell) aLambdaS486S0200000_13.l1).isSelfMessage()), ((CommentPageContentCell) aLambdaS486S0200000_13.l1).getCurrentMessage(), ((CommentPageContentCell) aLambdaS486S0200000_13.l1).commentContent, (C1746200vQt) aLambdaS486S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        ((Boolean) obj).booleanValue();
        Context context = ((View) aLambdaS486S0200000_13.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.ChatRoom;
        ListLogicApi listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, ripsScene);
        if (listLogicApi != null) {
            listLogicApi.handleMsgSelected(true, ((DefaultLongClickHandler) aLambdaS486S0200000_13.l1).LIZIZ);
        }
        Context context2 = ((View) aLambdaS486S0200000_13.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(context2, ChatRoomStateServiceLogic.class, ripsScene);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.MULTI_CHOOSE, "msg_publish", "long_click_panel");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        int followStatus;
        IMUser iMUser = (IMUser) obj;
        C0MFU c0mfu = (C0MFU) aLambdaS486S0200000_13.l1;
        SharePictureContent sharePictureContent = (SharePictureContent) aLambdaS486S0200000_13.l0;
        c0mfu.getClass();
        if (iMUser != null) {
            followStatus = iMUser.getFollowStatus();
        } else {
            followStatus = 0;
        }
        boolean zEquals = TextUtils.equals(sharePictureContent.getUser(), C0FQE.LIZ());
        if (followStatus == 0 && !zEquals && C1754270vdu.LIZ().LIZ().needAwemeMsgShowFollow()) {
            TextView textView = c0mfu.P4;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = c0mfu.P4;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Long lValueOf;
        Long lValueOf2;
        String displayName;
        IMMember iMMember = (IMMember) obj;
        if (!TextUtils.isEmpty(((C555550Ljq) aLambdaS486S0200000_13.l0).LIZJ())) {
            String displayName2 = null;
            if (iMMember != null) {
                lValueOf = Long.valueOf(iMMember.getUid());
            } else {
                lValueOf = null;
            }
            String strLIZJ = ((C555550Ljq) aLambdaS486S0200000_13.l0).LIZJ();
            if (strLIZJ != null) {
                lValueOf2 = Long.valueOf(Long.parseLong(strLIZJ));
            } else {
                lValueOf2 = null;
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                if (iMMember != null) {
                    displayName = iMMember.getDisplayName();
                } else {
                    displayName = null;
                }
                if (!TextUtils.isEmpty(displayName)) {
                    DmtTextView dmtTextView = (DmtTextView) aLambdaS486S0200000_13.l1;
                    if (iMMember != null) {
                        displayName2 = iMMember.getDisplayName();
                    }
                    dmtTextView.setText(displayName2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String string;
        ApiServerException apiServerException;
        String errorMsg;
        Throwable th = (Throwable) obj;
        ((C558170Lo4) aLambdaS486S0200000_13.l1).LJ = Long.valueOf(System.currentTimeMillis());
        if ((th instanceof ApiServerException) && (errorMsg = (apiServerException = (ApiServerException) th).getErrorMsg()) != null && errorMsg.length() != 0) {
            ((C558170Lo4) aLambdaS486S0200000_13.l1).LJFF = Long.valueOf(apiServerException.getErrorCode());
            string = apiServerException.getErrorMsg();
            Intrinsics.checkNotNull(string);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cf4);
            Intrinsics.checkNotNull(string);
        }
        ((BehaviorSubject) aLambdaS486S0200000_13.l0).onNext(new C553000Lfj(false, string));
        ((C558170Lo4) aLambdaS486S0200000_13.l1).LIZ(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String string;
        ApiServerException apiServerException;
        String errorMsg;
        Throwable th = (Throwable) obj;
        ((C558170Lo4) aLambdaS486S0200000_13.l1).LJ = Long.valueOf(System.currentTimeMillis());
        if ((th instanceof ApiServerException) && (errorMsg = (apiServerException = (ApiServerException) th).getErrorMsg()) != null && errorMsg.length() != 0) {
            ((C558170Lo4) aLambdaS486S0200000_13.l1).LJFF = Long.valueOf(apiServerException.getErrorCode());
            string = apiServerException.getErrorMsg();
            Intrinsics.checkNotNull(string);
        } else {
            string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cf4);
            Intrinsics.checkNotNull(string);
        }
        ((BehaviorSubject) aLambdaS486S0200000_13.l0).onNext(new C553000Lfj(false, string));
        ((C558170Lo4) aLambdaS486S0200000_13.l1).LIZ(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String name;
        IMMember it = (IMMember) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLJIIJJI = C1729700v0H.LJIIJJI(it, ((Conversation) aLambdaS486S0200000_13.l1).getConversationId());
        String string = C1740710vI2.LIZIZ().getString(R.string.__res_0x7f114bbe, ImThreadConfigsSetting.LIZLLL());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(strLJIIJJI);
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("来自：");
        ConversationCoreInfo coreInfo = ((Conversation) aLambdaS486S0200000_13.l1).getCoreInfo();
        if (coreInfo != null) {
            name = coreInfo.getName();
        } else {
            name = null;
        }
        sb2.append(name);
        ((Function3) aLambdaS486S0200000_13.l0).invoke(strRelease, StringBuilderCache.release(sb2), string);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Function0<Unit> dismissCallback = (Function0) obj;
        Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        ((STReflowJoinPanelFlowStep) aLambdaS486S0200000_13.l1).getClass();
        sb.append(FlowModuleTag.REFLOW_JOIN_PANEL.getValue());
        sb.append("participateAction invoke");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C569930MGu c569930MGu = (C569930MGu) aLambdaS486S0200000_13.l0;
        c569930MGu.LJIJJ = dismissCallback;
        c569930MGu.LJIJJLI = true;
        STReflowJoinPanelFlowStep sTReflowJoinPanelFlowStep = (STReflowJoinPanelFlowStep) aLambdaS486S0200000_13.l1;
        InterfaceC570160MHr interfaceC570160MHr = sTReflowJoinPanelFlowStep.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZ(sTReflowJoinPanelFlowStep, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        UrlModel avatarSmall;
        IMUser iMUser = (IMUser) obj;
        RemoteImageView remoteImageView = ((ParticipantUserViewHolder) aLambdaS486S0200000_13.l1).a;
        String strLJIILIIL = null;
        if (iMUser != null) {
            avatarSmall = iMUser.getAvatarSmall();
        } else {
            avatarSmall = null;
        }
        ImFrescoHelper.LIZ(remoteImageView, avatarSmall, "ImFrescoHelper.bindAvatar1");
        DuxTextView duxTextView = ((ParticipantUserViewHolder) aLambdaS486S0200000_13.l1).b;
        if (Intrinsics.areEqual(C0FQE.LIZ(), String.valueOf(((C569830MGk) aLambdaS486S0200000_13.l0).LIZLLL.getUid()))) {
            strLJIILIIL = "我";
        } else if (iMUser != null) {
            strLJIILIIL = C1729700v0H.LJIILIIL(iMUser);
        }
        duxTextView.setText(strLJIILIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String secUid;
        IMUser iMUser = (IMUser) obj;
        if (((Message) aLambdaS486S0200000_13.l0).isRecalled()) {
            EllipsizeLayout ellipsizeLayout = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).V1;
            if (ellipsizeLayout != null) {
                C1707880uR5.LJFF(ellipsizeLayout);
            }
            DuxTextView duxTextView = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).b2;
            if (duxTextView != null) {
                duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f11463d));
            }
            DuxTextView duxTextView2 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).b2;
            if (duxTextView2 != null) {
                C1707880uR5.LJFF(duxTextView2);
            }
            DuxTextView duxTextView3 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).g2;
            if (duxTextView3 != null) {
                C1707880uR5.LIZLLL(duxTextView3);
            }
        } else if (CommonExtKt.LJIILIIL((Message) aLambdaS486S0200000_13.l0)) {
            String secSender = ((Message) aLambdaS486S0200000_13.l0).getSecSender();
            String strLJIIJ = null;
            if (iMUser != null) {
                secUid = iMUser.getSecUid();
            } else {
                secUid = null;
            }
            if (Intrinsics.areEqual(secSender, secUid)) {
                IMLog2.LIZ(IMModuleTag.GROUP_PFP, "bindGroupPFPStyle IMChangeStoryVideoAnimFeedViewHolder 该轮次交换完成", null);
                EllipsizeLayout ellipsizeLayout2 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).V1;
                if (ellipsizeLayout2 != null) {
                    C1707880uR5.LJFF(ellipsizeLayout2);
                }
                DuxTextView duxTextView4 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).b2;
                if (duxTextView4 != null) {
                    C1707880uR5.LJFF(duxTextView4);
                }
                DuxTextView duxTextView5 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).b2;
                if (duxTextView5 != null) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    if (iMUser != null) {
                        strLJIIJ = C1729700v0H.LJIIJ((Message) aLambdaS486S0200000_13.l0, iMUser, ((Message) aLambdaS486S0200000_13.l0).getConversationId());
                    }
                    duxTextView5.setText(GroupPFPHelper.LIZJ(strLJIIJ));
                }
                DuxTextView duxTextView6 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).g2;
                if (duxTextView6 != null) {
                    C1707880uR5.LJFF(duxTextView6);
                }
                DuxTextView duxTextView7 = ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS486S0200000_13.l1).g2;
                if (duxTextView7 != null) {
                    duxTextView7.setText(C0FEA.LIZ(R.string.__res_0x7f114637));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String uid;
        MediaMixListState it = (MediaMixListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((MediaMixViewHolder) aLambdaS486S0200000_13.l1).itemView.getContext(), "aweme://mix/detail");
        smartRouteBuildRoute.withParam("mix_id", ((MixStruct) aLambdaS486S0200000_13.l0).mixId);
        smartRouteBuildRoute.withParam("uid", it.getUid());
        smartRouteBuildRoute.withParam("event_type", it.getEnterFrom());
        smartRouteBuildRoute.withParam("enter_method", "click_others_title");
        smartRouteBuildRoute.withParam("structure_enter_method", "compilation_title");
        smartRouteBuildRoute.withParam("event_map_json", ((MediaMixViewHolder) aLambdaS486S0200000_13.l1).b);
        smartRouteBuildRoute.withParam("watched_episode", ((MixStruct) aLambdaS486S0200000_13.l0).watchedEpisode);
        User user = ((MixStruct) aLambdaS486S0200000_13.l0).author;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        smartRouteBuildRoute.withParam("author_id", uid);
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("uid", it.getUid());
        c0vss.LIZ.putString("sec_uid", it.getSuid());
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        MediaMixListState it = (MediaMixListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String enterFrom = it.getEnterFrom();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", it.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("playlet_id", ((SeriesStructV2) aLambdaS486S0200000_13.l0).seriesId);
        eventMapBuilderNewBuilder.appendParam("author_id", it.getUid());
        C1697090u9g.LJIILJJIL(enterFrom, "click_playlet_entrance", eventMapBuilderNewBuilder.builder(), null, null);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C550030Law) aLambdaS486S0200000_13.l1).itemView.getContext(), "aweme://playlet/detail");
        smartRouteBuildRoute.withParam("playlet_id", ((SeriesStructV2) aLambdaS486S0200000_13.l0).seriesId);
        smartRouteBuildRoute.withParam("uid", it.getUid());
        smartRouteBuildRoute.withParam("event_type", it.getEnterFrom());
        smartRouteBuildRoute.withParam("enter_method", "direct_click");
        smartRouteBuildRoute.withParam("event_map_json", ((C550030Law) aLambdaS486S0200000_13.l1).b);
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("uid", it.getUid());
        c0vss.LIZ.putString("sec_uid", it.getSuid());
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS486S0200000_13 r11, java.lang.Object r12) {
        /*
            com.ss.android.ugc.aweme.profile.api.CollectTabCategoryResponse r12 = (com.ss.android.ugc.aweme.profile.api.CollectTabCategoryResponse) r12
            java.util.List r0 = r12.LJJLIIJ()
            r5 = 0
            r2 = 0
            r6 = 1
            if (r0 == 0) goto L50
            java.lang.Object r10 = r11.l0
            java.util.List r10 = (java.util.List) r10
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r9 = r0.iterator()
        L18:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r8 = r9.next()
            X.10Kf r8 = (X.C19269810Kf) r8
            java.util.Iterator r7 = r10.iterator()
        L28:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r3 = r7.next()
            r0 = r3
            X.0Lvd r0 = (X.C562860Lvd) r0
            int r1 = r0.LIZJ
            com.ss.android.ugc.aweme.profile.api.CollectionType r0 = r8.LIZLLL()
            int r0 = r0.getClientType()
            if (r1 != r0) goto L28
            if (r3 == 0) goto L18
            r4.add(r3)
            goto L18
        L47:
            boolean r0 = r4.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L50
            goto L55
        L50:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L55:
            java.lang.Object r0 = r11.l1
            com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter r0 = (com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter) r0
            java.util.List<X.0Lvd> r7 = r0.e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
            if (r0 != 0) goto La9
            if (r7 == 0) goto L6b
            int r0 = r7.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L6b:
            int r0 = r4.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L97
            if (r7 == 0) goto L97
            int r3 = r7.size()
            r2 = 0
        L80:
            if (r2 >= r3) goto La9
            java.lang.Object r0 = r7.get(r2)
            X.0Lvd r0 = (X.C562860Lvd) r0
            int r1 = r0.LIZJ
            java.lang.Object r0 = r4.get(r2)
            X.0Lvd r0 = (X.C562860Lvd) r0
            int r0 = r0.LIZJ
            if (r1 != r0) goto L97
            int r2 = r2 + 1
            goto L80
        L97:
            java.lang.Object r1 = r11.l1
            com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter r1 = (com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter) r1
            r1.e = r4
            K extends X.08jI r0 = r1.mView
            X.0M8e r0 = (X.InterfaceC567690M8e) r0
            if (r0 == 0) goto La7
            r0.ih0(r4)
            r6 = 0
        La7:
            r1.f = r6
        La9:
            java.lang.Object r0 = r11.l1
            com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter r0 = (com.ss.android.ugc.aweme.collection.CollectCategorySortPresenter) r0
            r0.g = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS486S0200000_13.invoke$27(kotlin.jvm.internal.ALambdaS486S0200000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        int maxCoins;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedTreasureBoxLiveViewHolder feedTreasureBoxLiveViewHolder = (FeedTreasureBoxLiveViewHolder) aLambdaS486S0200000_13.l1;
        if (feedTreasureBoxLiveViewHolder.o) {
            return Observable.just(Unit.INSTANCE);
        }
        RollingCoinNumber rollingCoinNumber = (RollingCoinNumber) aLambdaS486S0200000_13.l0;
        Random.Default r3 = Random.Default;
        GrowthTask growthTask = feedTreasureBoxLiveViewHolder.l;
        if (growthTask != null) {
            maxCoins = growthTask.getMaxCoins();
        } else {
            maxCoins = 9999;
        }
        int i = 0;
        int iNextInt = RandomKt.nextInt(r3, new IntRange(0, maxCoins));
        List<RollingDigitView> list = rollingCoinNumber.a;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final RollingDigitView rollingDigitView = (RollingDigitView) next;
            final int iLIZ = RollingCoinNumber.LIZ(iNextInt, i);
            final long j = i * 100;
            rollingDigitView.getClass();
            Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0MA1
                public final /* synthetic */ long LIZJ = 1000;

                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<Unit> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ImageView imageView = rollingDigitView.a;
                    int i3 = RollingDigitView.d;
                    final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", -C566230M2o.LIZ(r1.b, 1), -C566230M2o.LIZ(iLIZ, 0));
                    RollingDigitView rollingDigitView2 = rollingDigitView;
                    int i4 = iLIZ;
                    long j2 = this.LIZJ;
                    long j3 = j;
                    rollingDigitView2.b = i4;
                    objectAnimatorOfFloat.setDuration(j2);
                    objectAnimatorOfFloat.setStartDelay(j3);
                    objectAnimatorOfFloat.setRepeatCount(0);
                    objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.1f, 1.0f));
                    objectAnimatorOfFloat.start();
                    emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0MA4
                        @Override // X.InterfaceC1630620sQT
                        public final void cancel() {
                            objectAnimatorOfFloat.cancel();
                        }
                    });
                    Intrinsics.checkNotNull(objectAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0MA3
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            emitter.onSuccess(Unit.INSTANCE);
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0MA2
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            emitter.onSuccess(Unit.INSTANCE);
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
            arrayList.add(singleCreate);
            i = i2;
        }
        final Flowable flowableMerge = Single.merge(arrayList);
        final Unit unit = Unit.INSTANCE;
        flowableMerge.getClass();
        ObjectHelper.requireNonNull(unit, "defaultItem");
        return new Single<T>(flowableMerge, unit) { // from class: X.0sQd
            public final Publisher<T> a;
            public final T b;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new C1630710sQc(singleObserver, this.b));
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = flowableMerge;
                this.b = unit;
            }
        }.toObservable();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068 A[PHI: r6
      0x0068: PHI (r6v3 boolean) = (r6v1 boolean), (r6v0 boolean), (r6v0 boolean) binds: [B:28:0x0066, B:20:0x0057, B:19:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS486S0200000_13 r7, java.lang.Object r8) {
        /*
            android.view.View r8 = (android.view.View) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l1
            com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType r0 = (com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType) r0
            boolean r0 = X.C563420LwX.LIZ(r0)
            r6 = 0
            if (r0 != 0) goto L87
            java.lang.Object r0 = r7.l0
            java.util.WeakHashMap r0 = (java.util.WeakHashMap) r0
            boolean r0 = r0.containsKey(r8)
            if (r0 == 0) goto L87
            r5 = 0
        L1d:
            boolean r0 = X.C563370LwS.LIZ
            if (r0 != 0) goto L65
            kotlin.Lazy r0 = com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0LwV r0 = (X.C563400LwV) r0
            boolean r4 = X.C563400LwV.LIZJ(r0, r8)
            java.util.ArrayList<com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig> r0 = com.bytedance.android.accessibilityLib_Core.engine.AccessibilityConfigEngine.LIZLLL
            java.util.Iterator r3 = r0.iterator()
        L33:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig r0 = (com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig) r0
            java.lang.Integer r0 = X.C563220LwD.LIZIZ(r0)
            int r1 = r8.getId()
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            if (r0 != r1) goto L33
            if (r2 == 0) goto L5f
        L52:
            r0 = 1
        L53:
            if (r4 != 0) goto L57
            if (r0 == 0) goto L68
        L57:
            if (r5 == 0) goto L68
            r6 = 1
        L5a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        L5f:
            boolean r0 = com.bytedance.android.accessibilityLib_Core.engine.AccessibilityConfigEngine.LIZJ
            if (r0 == 0) goto L52
            r0 = 0
            goto L53
        L65:
            r6 = r5
            if (r6 != 0) goto L5a
        L68:
            int r1 = r8.getId()
            int r0 = X.C563480Lwd.LIZ(r8)
            X.0Lw5 r2 = com.bytedance.android.accessibilityLib_Core.engine.AccessibilityConfigEngine.LIZ(r1, r0)
            if (r2 == 0) goto L5a
            kotlin.Lazy r0 = com.bytedance.android.accessibilityLib_Core.processor.ViewTraverseProcessor.LIZIZ
            java.lang.Object r1 = r0.getValue()
            X.0LwV r1 = (X.C563400LwV) r1
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r8)
            r1.LIZIZ(r0, r2)
            goto L5a
        L87:
            r5 = 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS486S0200000_13.invoke$4(kotlin.jvm.internal.ALambdaS486S0200000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        C568890MCu c568890MCu = (C568890MCu) obj;
        if (c568890MCu.LIZ) {
            IMViewExtKt.LJ((View) aLambdaS486S0200000_13.l0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            IMViewExtKt.LJ((View) aLambdaS486S0200000_13.l0, 0);
        }
        if (c568890MCu.LIZIZ) {
            ((View) aLambdaS486S0200000_13.l0).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) ((IdleTipsUI) aLambdaS486S0200000_13.l1).getInjectionAware().get(Context.class, null)).getResources(), R.color.Transparent));
        } else {
            View view = (View) aLambdaS486S0200000_13.l0;
            if (ABIMExperienceOptPart1.LJIILJJIL()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = ABIMExperienceOptPart1.LIZIZ();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) ((IdleTipsUI) aLambdaS486S0200000_13.l1).getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
            }
            view.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            String str = C1720520ulT.LIZ;
            C1720520ulT.LIZIZ((View) aLambdaS486S0200000_13.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        List<C0MP9> listFilterNotNull;
        ChapterShareContent chapterShareContent;
        String awemeId;
        ChapterInfo chapterInfo;
        AnonymousClass0847 anonymousClass0847LJJLIIIJLJLI = ((ChapterMessageResponse) obj).LJJLIIIJLJLI();
        if (anonymousClass0847LJJLIIIJLJLI != null && anonymousClass0847LJJLIIIJLJLI.LIZIZ() == 0) {
            ArrayList arrayList = new ArrayList();
            List<C0MP9> listLIZ = anonymousClass0847LJJLIIIJLJLI.LIZ();
            if (listLIZ != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) != null) {
                List<Message> list = (List) aLambdaS486S0200000_13.l0;
                ChapterShareMessageUpdateHandler chapterShareMessageUpdateHandler = (ChapterShareMessageUpdateHandler) aLambdaS486S0200000_13.l1;
                for (C0MP9 c0mp9 : listFilterNotNull) {
                    for (Message message : list) {
                        chapterShareMessageUpdateHandler.getClass();
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                        if ((baseContentLIZ instanceof ChapterShareContent) && (chapterShareContent = (ChapterShareContent) baseContentLIZ) != null && (awemeId = chapterShareContent.getAwemeId()) != null && Long.parseLong(awemeId) == c0mp9.LIZIZ() && (chapterInfo = chapterShareContent.getChapterInfo()) != null && chapterInfo.getIndex() == c0mp9.LIZ()) {
                            arrayList.add(new C20453114tq(chapterShareMessageUpdateHandler, message, c0mp9, true, 0L, 56));
                        }
                    }
                }
            }
            ((ChapterShareMessageUpdateHandler) aLambdaS486S0200000_13.l1).LJIILJJIL(arrayList);
            String str = ((ChapterShareMessageUpdateHandler) aLambdaS486S0200000_13.l1).LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chapter requestUpdateMessage ");
            sb.append(arrayList.size());
            IMLog.LIZIZ(str, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Integer numLIZIZ;
        IncentiveContent incentiveContent;
        C563040Lvv c563040LvvLJJLIIIJLJLI = ((IncentiveCardResponseWrapper) obj).LJJLIIIJLJLI();
        if (c563040LvvLJJLIIIJLJLI != null && (numLIZIZ = c563040LvvLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            ArrayList arrayList = new ArrayList();
            String strLIZ = c563040LvvLJJLIIIJLJLI.LIZ();
            if (strLIZ != null) {
                List<Message> list = (List) aLambdaS486S0200000_13.l0;
                IncentiveInviteCardHandler incentiveInviteCardHandler = (IncentiveInviteCardHandler) aLambdaS486S0200000_13.l1;
                try {
                    HashMap map = (HashMap) GsonUtil.LJFF(strLIZ, new TypeToken<HashMap<String, C20456714uQ>>() { // from class: X.08BV
                    }.getType());
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            for (Message message : list) {
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                                String cardId = null;
                                if ((baseContentLIZ instanceof IncentiveContent) && (incentiveContent = (IncentiveContent) baseContentLIZ) != null) {
                                    cardId = incentiveContent.getCardId();
                                }
                                if (Intrinsics.areEqual(cardId, entry.getKey())) {
                                    arrayList.add(new C20453114tq(incentiveInviteCardHandler, message, entry.getValue(), true, 0L, 56));
                                }
                            }
                        }
                    }
                    ((IncentiveInviteCardHandler) aLambdaS486S0200000_13.l1).LJIILJJIL(arrayList);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("incentive card request ");
                    sb.append(arrayList.size());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.car3.inc.IncentiveInviteCardHandler$requestUpdateMessage$disposable$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("incentive card request ");
                    sb2.append(e);
                    C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
                }
            } else {
                ((IncentiveInviteCardHandler) aLambdaS486S0200000_13.l1).LJIILJJIL(arrayList);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("incentive card request ");
                sb3.append(arrayList.size());
                IMLog.LIZ(StringBuilderCache.release(sb3));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        C0MPY c0mpyLJJLIIIJLJLI = ((CommentShareStatusResponse) obj).LJJLIIIJLJLI();
        if (c0mpyLJJLIIIJLJLI != null) {
            C0MPX c0mpx = (C0MPX) aLambdaS486S0200000_13.l1;
            List<Message> list = (List) aLambdaS486S0200000_13.l0;
            Integer numLIZIZ = c0mpyLJJLIIIJLJLI.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                ArrayList arrayList = new ArrayList();
                List<C0MPZ> listLIZ = c0mpyLJJLIIIJLJLI.LIZ();
                if (listLIZ != null) {
                    for (C0MPZ c0mpz : listLIZ) {
                        for (Message message : list) {
                            c0mpx.getClass();
                            Pair pairLJIILL = C0MPX.LJIILL(message);
                            Object first = pairLJIILL.getFirst();
                            Intrinsics.checkNotNullExpressionValue(first, "component1(...)");
                            Intrinsics.checkNotNullExpressionValue(pairLJIILL.getSecond(), "component2(...)");
                            if (Intrinsics.areEqual(first, c0mpz.LIZ())) {
                                arrayList.add(new C20453114tq(c0mpx, message, c0mpz, true, 0L, 56));
                            }
                        }
                    }
                }
                c0mpx.LJIILJJIL(arrayList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("comment requestUpdateMessage ");
                sb.append(arrayList.size());
                StringBuilderCache.release(sb);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Integer numLIZIZ;
        List<C572090MPc> listFilterNotNull;
        String string;
        HotspotCommentShareContent hotspotCommentShareContent;
        C572080MPb c572080MPbLJJLIIIJLJLI = ((HotspotCommentResponseWrapper) obj).LJJLIIIJLJLI();
        if (c572080MPbLJJLIIIJLJLI != null && (numLIZIZ = c572080MPbLJJLIIIJLJLI.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
            ArrayList arrayList = new ArrayList();
            List<C572090MPc> listLIZ = c572080MPbLJJLIIIJLJLI.LIZ();
            if (listLIZ != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) != null) {
                List<Message> list = (List) aLambdaS486S0200000_13.l0;
                C572070MPa c572070MPa = (C572070MPa) aLambdaS486S0200000_13.l1;
                for (C572090MPc c572090MPc : listFilterNotNull) {
                    Long lLIZ = c572090MPc.LIZ();
                    if (lLIZ != null && (string = lLIZ.toString()) != null) {
                        for (Message message : list) {
                            c572070MPa.getClass();
                            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                            String commentId = null;
                            if ((baseContentLIZ instanceof HotspotCommentShareContent) && (hotspotCommentShareContent = (HotspotCommentShareContent) baseContentLIZ) != null) {
                                commentId = hotspotCommentShareContent.getCommentId();
                            }
                            if (Intrinsics.areEqual(commentId, string)) {
                                arrayList.add(new C20453114tq(c572070MPa, message, c572090MPc, true, 0L, 56));
                            }
                        }
                    }
                }
            }
            ((C572070MPa) aLambdaS486S0200000_13.l1).LJIILJJIL(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("comment requestUpdateMessage ");
            sb.append(arrayList.size());
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String userName;
        String uid;
        Long lValueOf;
        String strLJIIJJI;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && (userName = iMUser.getUserName()) != null && userName.length() != 0) {
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            C527780Kg9 c527780Kg9 = (C527780Kg9) aLambdaS486S0200000_13.l0;
            if (c527780Kg9 != null) {
                lValueOf = Long.valueOf(c527780Kg9.LIZIZ());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(uid, String.valueOf(lValueOf))) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                String strLIZJ = GroupPFPHelper.LIZJ(C1729700v0H.LJIIJ(null, iMUser, ((StoryGroupPFPMessageTipsCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage().getConversationId()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(strLIZJ);
                sb.append(' ');
                String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, StringBuilderCache.release(sb));
                Object[] objArr = new Object[1];
                StoryGroupPFPMessageTipsCellLogic storyGroupPFPMessageTipsCellLogic = (StoryGroupPFPMessageTipsCellLogic) aLambdaS486S0200000_13.l1;
                if (storyGroupPFPMessageTipsCellLogic.isLocationMsg(storyGroupPFPMessageTipsCellLogic.storyPictureContent)) {
                    strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c38);
                } else {
                    strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c46);
                }
                objArr[0] = strLJIIJJI;
                String strLJIIL2 = CommonExtKt.LJIIL(R.string.__res_0x7f11463c, objArr);
                NameCellLogic nameCellLogic = (NameCellLogic) ((StoryGroupPFPMessageTipsCellLogic) aLambdaS486S0200000_13.l1).getCellInteract().LJIJI(NameCellLogic.class);
                if (nameCellLogic != null) {
                    nameCellLogic.hideNameCell();
                }
                StoryGroupPFPMessageTipsCellLogic storyGroupPFPMessageTipsCellLogic2 = (StoryGroupPFPMessageTipsCellLogic) aLambdaS486S0200000_13.l1;
                storyGroupPFPMessageTipsCellLogic2.setState(new ALambdaS35S2100000_13(strLJIIL, strLJIIL2, storyGroupPFPMessageTipsCellLogic2, 2));
            }
        } else {
            ((StoryGroupPFPMessageTipsCellLogic) aLambdaS486S0200000_13.l1).setState(AFLambdaS367S0000000_13.get$arr$(100));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String userName;
        String uid;
        IMUser iMUser = (IMUser) obj;
        Long lValueOf = null;
        if (iMUser != null && (userName = iMUser.getUserName()) != null && userName.length() != 0) {
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            C527780Kg9 c527780Kg9 = (C527780Kg9) aLambdaS486S0200000_13.l0;
            if (c527780Kg9 != null) {
                lValueOf = Long.valueOf(c527780Kg9.LIZIZ());
            }
            if (Intrinsics.areEqual(uid, String.valueOf(lValueOf))) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                String strLIZJ = GroupPFPHelper.LIZJ(C1729700v0H.LJIIJ(((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage(), iMUser, ((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS486S0200000_13.l1).getCurrentMessage().getConversationId()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(strLIZJ);
                sb.append(' ');
                String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, StringBuilderCache.release(sb));
                String strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
                NameCellLogic nameCellLogic = (NameCellLogic) ((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS486S0200000_13.l1).getCellInteract().LJIJI(NameCellLogic.class);
                if (nameCellLogic != null) {
                    nameCellLogic.hideNameCell();
                }
                StoryGroupPFPVideoMessageTipsCellLogic storyGroupPFPVideoMessageTipsCellLogic = (StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS486S0200000_13.l1;
                storyGroupPFPVideoMessageTipsCellLogic.setState(new ALambdaS35S2100000_13(strLJIIL, strLJIIJJI, storyGroupPFPVideoMessageTipsCellLogic, 4));
            }
        } else {
            ((StoryGroupPFPVideoMessageTipsCellLogic) aLambdaS486S0200000_13.l1).setState(AFLambdaS367S0000000_13.get$arr$(101));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String userName;
        String uid;
        Long lValueOf;
        String strLJIIJJI;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && (userName = iMUser.getUserName()) != null && userName.length() != 0) {
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            C527780Kg9 c527780Kg9 = (C527780Kg9) aLambdaS486S0200000_13.l0;
            if (c527780Kg9 != null) {
                lValueOf = Long.valueOf(c527780Kg9.LIZIZ());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(uid, String.valueOf(lValueOf))) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                String strLIZJ = GroupPFPHelper.LIZJ(C1729700v0H.LJIIJ(null, iMUser, ((StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1).Z2().getConversationId()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(strLIZJ);
                sb.append(' ');
                String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, StringBuilderCache.release(sb));
                Object[] objArr = new Object[1];
                StoryGroupPFPViewHolder storyGroupPFPViewHolder = (StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1;
                if (storyGroupPFPViewHolder.r4(storyGroupPFPViewHolder.S4)) {
                    strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c38);
                } else {
                    strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f113c46);
                }
                objArr[0] = strLJIIJJI;
                String strLJIIL2 = CommonExtKt.LJIIL(R.string.__res_0x7f11463c, objArr);
                DuxTextView duxTextView = ((StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1).l;
                if (duxTextView != null) {
                    duxTextView.setText(strLJIIL);
                }
                DuxTextView duxTextView2 = ((StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1).f10482m;
                if (duxTextView2 != null) {
                    duxTextView2.setText(strLJIIL2);
                }
                StoryGroupPFPViewHolder storyGroupPFPViewHolder2 = (StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1;
                storyGroupPFPViewHolder2.m4(storyGroupPFPViewHolder2.l, null);
                StoryGroupPFPViewHolder storyGroupPFPViewHolder3 = (StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1;
                storyGroupPFPViewHolder3.m4(storyGroupPFPViewHolder3.f10482m, null);
                EllipsizeLayout ellipsizeLayout = ((StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1).k;
                if (ellipsizeLayout != null) {
                    C1707880uR5.LJFF(ellipsizeLayout);
                }
                DuxTextView duxTextView3 = ((StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1).f10482m;
                if (duxTextView3 != null) {
                    C1707880uR5.LJFF(duxTextView3);
                }
            }
        } else {
            EllipsizeLayout ellipsizeLayout2 = ((StoryGroupPFPViewHolder) aLambdaS486S0200000_13.l1).k;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LIZLLL(ellipsizeLayout2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String userName;
        String uid;
        Long lValueOf;
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && (userName = iMUser.getUserName()) != null && userName.length() != 0) {
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            C527780Kg9 c527780Kg9 = (C527780Kg9) aLambdaS486S0200000_13.l0;
            if (c527780Kg9 != null) {
                lValueOf = Long.valueOf(c527780Kg9.LIZIZ());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(uid, String.valueOf(lValueOf))) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                String strLIZJ = GroupPFPHelper.LIZJ(C1729700v0H.LJIIJ(((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).Z2(), iMUser, ((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).Z2().getConversationId()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(strLIZJ);
                sb.append(' ');
                String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, StringBuilderCache.release(sb));
                String strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
                EllipsizeLayout ellipsizeLayout = ((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).k;
                if (ellipsizeLayout != null) {
                    C1707880uR5.LJFF(ellipsizeLayout);
                }
                DuxTextView duxTextView = ((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).l;
                if (duxTextView != null) {
                    duxTextView.setText(strLJIIL);
                }
                DuxTextView duxTextView2 = ((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).f10482m;
                if (duxTextView2 != null) {
                    duxTextView2.setText(strLJIIJJI);
                }
                StoryGroupPFPVideoViewHolder storyGroupPFPVideoViewHolder = (StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1;
                storyGroupPFPVideoViewHolder.m4(storyGroupPFPVideoViewHolder.l, null);
                StoryGroupPFPVideoViewHolder storyGroupPFPVideoViewHolder2 = (StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1;
                storyGroupPFPVideoViewHolder2.m4(storyGroupPFPVideoViewHolder2.f10482m, null);
                DuxTextView duxTextView3 = ((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).f10482m;
                if (duxTextView3 != null) {
                    C1707880uR5.LJFF(duxTextView3);
                }
            }
        } else {
            EllipsizeLayout ellipsizeLayout2 = ((StoryGroupPFPVideoViewHolder) aLambdaS486S0200000_13.l1).k;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LIZLLL(ellipsizeLayout2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.ALambdaS486S0200000_13 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r6 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent) r6
            java.lang.Object r0 = r5.l0
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            java.util.Map r2 = r0.getExt()
            r1 = 0
            if (r2 == 0) goto L1e
            java.lang.String r0 = "a:mix_photo_notice_type"
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L1e
            int r0 = r2.hashCode()
            switch(r0) {
                case 49: goto L65;
                case 50: goto L70;
                case 51: goto L7b;
                case 52: goto L86;
                case 53: goto L91;
                case 54: goto L9c;
                case 55: goto La8;
                default: goto L1e;
            }
        L1e:
            java.lang.String r4 = "go_visit"
        L20:
            java.lang.String r0 = X.C1848800y6N.LIZ
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r0
            r2 = 1
            if (r0 == 0) goto L62
            boolean r0 = r0.isSingleChat()
            if (r0 != r2) goto L62
            java.lang.String r3 = "private"
        L31:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r0
            if (r0 == 0) goto L5f
            boolean r0 = r0.isSingleChat()
            if (r0 != r2) goto L5f
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r0
            if (r0 == 0) goto L5d
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            if (r0 == 0) goto L5d
            java.lang.String r2 = r0.getUid()
        L4d:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r0
            if (r0 == 0) goto L57
            java.lang.String r1 = r0.getConversationId()
        L57:
            X.C1848800y6N.LLIFFJFJJ(r3, r2, r1, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5d:
            r2 = r1
            goto L4d
        L5f:
            java.lang.String r2 = ""
            goto L4d
        L62:
            java.lang.String r3 = "group"
            goto L31
        L65:
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "go_invite"
            goto L20
        L70:
            java.lang.String r0 = "2"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "go_initiate"
            goto L20
        L7b:
            java.lang.String r0 = "3"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "new_participator"
            goto L20
        L86:
            java.lang.String r0 = "4"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "generating"
            goto L20
        L91:
            java.lang.String r0 = "5"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "done"
            goto L20
        L9c:
            java.lang.String r0 = "6"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "failure"
            goto L20
        La8:
            java.lang.String r0 = "7"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L1e
            java.lang.String r4 = "reflux_chat_notice"
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS486S0200000_13.invoke$75(kotlin.jvm.internal.ALambdaS486S0200000_13, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        Pair pair;
        int i;
        int i2;
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMMediaEditThumbViewHolder iMMediaEditThumbViewHolder = (IMMediaEditThumbViewHolder) aLambdaS486S0200000_13.l1;
        int width = it.getWidth();
        int height = it.getHeight();
        iMMediaEditThumbViewHolder.getClass();
        RemoteImageView remoteImageView = null;
        if (width > 0 && height > 0) {
            float f = height / width;
            if (f > 1) {
                i2 = iMMediaEditThumbViewHolder.b;
                i = (int) (i2 / f);
            } else {
                i = iMMediaEditThumbViewHolder.b;
                i2 = (int) (i * f);
            }
            pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            pair = TuplesKt.to(-1, -1);
        }
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = (MediaModel) aLambdaS486S0200000_13.l0;
        mediaHelper.getClass();
        String strLIZLLL = MediaHelper.LIZLLL(mediaModel);
        RemoteImageView remoteImageView2 = ((IMMediaEditThumbViewHolder) aLambdaS486S0200000_13.l1).d;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        } else {
            remoteImageView = remoteImageView2;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ.LJFF = ((Number) pair.getFirst()).intValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJI = iIntValue;
        frescoLoadParams.LIZLLL = strLIZLLL;
        c555440Ljf.LIZ("cause_IMMediaEditThumbViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C560520Lrr c560520Lrr = (C560520Lrr) aLambdaS486S0200000_13.l1;
        RemoteImageView remoteImageView = c560520Lrr.i;
        RemoteImageView remoteImageView2 = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            remoteImageView = null;
        }
        Pair pairS2 = c560520Lrr.s2(it.getWidth(), it.getHeight(), remoteImageView);
        if (pairS2 == null) {
            pairS2 = TuplesKt.to(-1, -1);
        }
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = ((C560520Lrr) aLambdaS486S0200000_13.l1).b;
        mediaHelper.getClass();
        final String strLIZLLL = MediaHelper.LIZLLL(mediaModel);
        if (strLIZLLL != null) {
            final C560520Lrr c560520Lrr2 = (C560520Lrr) aLambdaS486S0200000_13.l1;
            final MediaModel mediaModel2 = (MediaModel) aLambdaS486S0200000_13.l0;
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ch.kb bind image url ");
            sb.append(strLIZLLL);
            sb.append(' ');
            sb.append(((Number) pairS2.getFirst()).intValue());
            sb.append(' ');
            sb.append(((Number) pairS2.getSecond()).intValue());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            RemoteImageView remoteImageView3 = c560520Lrr2.i;
            if (remoteImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            } else {
                remoteImageView2 = remoteImageView3;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView2);
            c555440Ljf.LIZ.LJFF = ((Number) pairS2.getFirst()).intValue();
            int iIntValue = ((Number) pairS2.getSecond()).intValue();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = iIntValue;
            frescoLoadParams.LIZLLL = strLIZLLL;
            c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Lrx
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.MEDIA_CHOOSE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bindOriginMedia path = ");
                    sb2.append(strLIZLLL);
                    sb2.append(", trace = ");
                    sb2.append(Log.getStackTraceString(th));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                    MediaModel mediaModelLIZIZ;
                    super.onFinalImageSet(str, obj2, animatable);
                    InterfaceC560570Lrw interfaceC560570Lrw = c560520Lrr2.a.B;
                    if (interfaceC560570Lrw != null && (mediaModelLIZIZ = interfaceC560570Lrw.LIZIZ()) != null && mediaModelLIZIZ.getId() == mediaModel2.getId()) {
                        String enterMethod = c560520Lrr2.a.A.getEnterMethod();
                        if (enterMethod == null) {
                            enterMethod = "";
                        }
                        C560630Ls2.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, c560520Lrr2.a.A.getStartClickTime(), enterMethod);
                    }
                }
            });
            c555440Ljf.LIZ.setConfig(Bitmap.Config.RGB_565);
            c555440Ljf.LIZ("cause_IMEditImageViewHolder");
            if (mediaModel2.isGif()) {
                c555440Ljf.LIZ.setAutoPlayAnimations(true);
            }
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        MediaModel it = (MediaModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMEditVideoViewHolder iMEditVideoViewHolder = (IMEditVideoViewHolder) aLambdaS486S0200000_13.l1;
        View view = iMEditVideoViewHolder.i;
        RemoteImageView remoteImageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layout");
            view = null;
        }
        Pair pairS2 = iMEditVideoViewHolder.s2(it.getWidth(), it.getHeight(), view);
        if (pairS2 == null) {
            pairS2 = TuplesKt.to(-1, -1);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = ((IMEditVideoViewHolder) aLambdaS486S0200000_13.l1).b;
        mediaHelper.getClass();
        final String strLIZLLL = MediaHelper.LIZLLL(mediaModel);
        if (strLIZLLL != null) {
            final IMEditVideoViewHolder iMEditVideoViewHolder2 = (IMEditVideoViewHolder) aLambdaS486S0200000_13.l1;
            final MediaModel mediaModel2 = (MediaModel) aLambdaS486S0200000_13.l0;
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ch.kb bind video url ");
            sb.append(strLIZLLL);
            sb.append(' ');
            sb.append(((Number) pairS2.getFirst()).intValue());
            sb.append(' ');
            sb.append(((Number) pairS2.getSecond()).intValue());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            RemoteImageView remoteImageView2 = iMEditVideoViewHolder2.j;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            } else {
                remoteImageView = remoteImageView2;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.LJFF = ((Number) pairS2.getFirst()).intValue();
            int iIntValue = ((Number) pairS2.getSecond()).intValue();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = iIntValue;
            frescoLoadParams.LIZLLL = strLIZLLL;
            c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Lry
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.MEDIA_CHOOSE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bindOriginMedia coverPath = ");
                    sb2.append(strLIZLLL);
                    sb2.append(", trace = ");
                    sb2.append(Log.getStackTraceString(th));
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                    MediaModel mediaModelLIZIZ;
                    super.onFinalImageSet(str, obj2, animatable);
                    InterfaceC560570Lrw interfaceC560570Lrw = iMEditVideoViewHolder2.a.B;
                    if (interfaceC560570Lrw != null && (mediaModelLIZIZ = interfaceC560570Lrw.LIZIZ()) != null && mediaModelLIZIZ.getId() == mediaModel2.getId()) {
                        String enterMethod = iMEditVideoViewHolder2.a.A.getEnterMethod();
                        if (enterMethod == null) {
                            enterMethod = "";
                        }
                        C560630Ls2.LIZIZ(System.currentTimeMillis() - jCurrentTimeMillis, iMEditVideoViewHolder2.a.A.getStartClickTime(), enterMethod);
                    }
                }
            });
            c555440Ljf.LIZ("cause_IMEditVideoViewHolder");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[EDGE_INSN: B:37:0x009c->B:38:0x00a6 BREAK  A[LOOP:1: B:31:0x0084->B:48:0x0084]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.ALambdaS486S0200000_13 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse r7 = (com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse) r7
            java.util.List r3 = r7.LJJLIIIJLJLI()
            if (r3 != 0) goto L17
            X.0Lft r0 = new X.0Lft
            java.lang.String r1 = ""
            r2 = r1
            r3 = r1
            r4 = r1
            r5 = r1
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r0)
        L17:
            java.lang.Object r4 = r6.l0
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse r4 = (com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse) r4
            if (r4 == 0) goto L9c
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity r0 = (com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity) r0
            r0.getClass()
            java.util.List r0 = r7.LJJLIIIJLJLI()
            if (r0 == 0) goto L9c
            int r0 = r0.size()
            if (r0 <= 0) goto L9c
            java.util.List r0 = r7.LJJLIIIJLJLI()
            r2 = 0
            if (r0 == 0) goto L78
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L3f:
            java.util.List r0 = r4.LJJLIIIJLJLI()
            if (r0 == 0) goto L4d
            int r0 = r0.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L4d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto L9c
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.List r0 = r7.LJJLIIIJLJLI()
            if (r0 == 0) goto L7a
            java.util.Iterator r1 = r0.iterator()
        L62:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.next()
            X.0Lft r0 = (X.C553100Lft) r0
            java.lang.String r0 = r0.LIZLLL()
            if (r0 == 0) goto L62
            r2.add(r0)
            goto L62
        L78:
            r1 = r2
            goto L3f
        L7a:
            java.util.List r0 = r4.LJJLIIIJLJLI()
            if (r0 == 0) goto La6
            java.util.Iterator r1 = r0.iterator()
        L84:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r1.next()
            X.0Lft r0 = (X.C553100Lft) r0
            java.lang.String r0 = r0.LIZLLL()
            if (r0 == 0) goto L84
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L84
        L9c:
            X.C553310LgE.LIZLLL(r7)
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity r0 = (com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity) r0
            r0.X3(r3)
        La6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS486S0200000_13.invoke$89(kotlin.jvm.internal.ALambdaS486S0200000_13, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        List<InterfaceC568000M9j> materialList = (List) obj;
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        InterfaceC567510M7m interfaceC567510M7m = ((DefaultFolderItemIterator) aLambdaS486S0200000_13.l1).e;
        if (interfaceC567510M7m != null) {
            interfaceC567510M7m.LJI(materialList.size(), true);
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        DefaultFolderItemIterator defaultFolderItemIterator = (DefaultFolderItemIterator) aLambdaS486S0200000_13.l1;
        for (InterfaceC568000M9j materialItem : materialList) {
            defaultFolderItemIterator.l.lock();
            Intrinsics.checkNotNullParameter(materialItem, "materialItem");
            InterfaceC567820M8r folderStrategy = defaultFolderItemIterator.i;
            Map<C567520M7n, FolderItemInternal> folderItemMap = defaultFolderItemIterator.j;
            final InterfaceC567760M8l categoryStrategy = defaultFolderItemIterator.h;
            final Map<InterfaceC546960LQl, C567720M8h> categoryTypeToWrapperMap = defaultFolderItemIterator.k;
            final InterfaceC567830M8s groupStrategyProvider = defaultFolderItemIterator.g;
            Intrinsics.checkNotNullParameter(folderStrategy, "folderStrategy");
            Intrinsics.checkNotNullParameter(folderItemMap, "folderItemMap");
            Intrinsics.checkNotNullParameter(categoryStrategy, "categoryStrategy");
            Intrinsics.checkNotNullParameter(categoryTypeToWrapperMap, "categoryTypeToWrapperMap");
            Intrinsics.checkNotNullParameter(groupStrategyProvider, "groupStrategyProvider");
            IteratorFunctionsKt.LIZIZ(materialItem, new ALambdaS486S0200000_13(folderStrategy, materialItem, 12), new ALambdaS486S0200000_13((Map) folderItemMap, (Map<C567520M7n, FolderItemInternal>) categoryStrategy, (InterfaceC567760M8l) 13), new Function3<InterfaceC568000M9j, C567520M7n, FolderItemInternal, Unit>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.IteratorFunctionsKt$addToFolder$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC568000M9j interfaceC568000M9j, C567520M7n c567520M7n, FolderItemInternal folderItemInternal) {
                    InterfaceC568000M9j materialItem2 = interfaceC568000M9j;
                    final C567520M7n folderKey = c567520M7n;
                    FolderItemInternal folderItem = folderItemInternal;
                    Intrinsics.checkNotNullParameter(materialItem2, "materialItem");
                    Intrinsics.checkNotNullParameter(folderKey, "folderKey");
                    Intrinsics.checkNotNullParameter(folderItem, "folderItem");
                    ((ArrayList) folderItem.c).add(materialItem2);
                    InterfaceC567760M8l categoryStrategy2 = categoryStrategy;
                    ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(folderItem, 33);
                    final Map<InterfaceC546960LQl, C567720M8h> categoryTypeToWrapperMap2 = categoryTypeToWrapperMap;
                    final InterfaceC567830M8s groupStrategyProvider2 = groupStrategyProvider;
                    final Map<C0X2I<C567520M7n, InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>, C567780M8n>, GroupItemInternal> changedGroups = linkedHashMap;
                    final AnonymousClass2 mapKeyProvider = (AnonymousClass2) new Function4<C567520M7n, InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>, C567780M8n, C0X2I<? extends C567520M7n, ? extends InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>, ? extends C567780M8n>>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.IteratorFunctionsKt$addToFolder$3.2
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ C0X2I<? extends C567520M7n, ? extends InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>, ? extends C567780M8n> invoke(C567520M7n c567520M7n2, InterfaceC546960LQl interfaceC546960LQl, Class<? extends InterfaceC567750M8k> cls, C567780M8n c567780M8n) {
                            C567520M7n folderKeySame = c567520M7n2;
                            InterfaceC546960LQl categoryType = interfaceC546960LQl;
                            Class<? extends InterfaceC567750M8k> groupStrategyClazz = cls;
                            C567780M8n groupKey = c567780M8n;
                            Intrinsics.checkNotNullParameter(folderKeySame, "folderKeySame");
                            Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                            Intrinsics.checkNotNullParameter(groupStrategyClazz, "groupStrategyClazz");
                            Intrinsics.checkNotNullParameter(groupKey, "groupKey");
                            return new C0X2I<>(folderKeySame, categoryType, groupStrategyClazz, groupKey);
                        }
                    };
                    Intrinsics.checkNotNullParameter(categoryStrategy2, "categoryStrategy");
                    Intrinsics.checkNotNullParameter(categoryTypeToWrapperMap2, "categoryTypeToWrapperMap");
                    Intrinsics.checkNotNullParameter(groupStrategyProvider2, "groupStrategyProvider");
                    Intrinsics.checkNotNullParameter(changedGroups, "changedGroups");
                    Intrinsics.checkNotNullParameter(mapKeyProvider, "mapKeyProvider");
                    IteratorFunctionsKt.LIZIZ(materialItem2, new ALambdaS486S0200000_13(categoryStrategy2, materialItem2, 11), aLambdaS897S0100000_13, new Function3<InterfaceC568000M9j, InterfaceC546960LQl, CategoryItemInternal, Unit>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.iterablesource.IteratorFunctionsKt$addToCategory$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC568000M9j interfaceC568000M9j2, InterfaceC546960LQl interfaceC546960LQl, CategoryItemInternal categoryItemInternal) {
                            InterfaceC568000M9j materialItem3 = interfaceC568000M9j2;
                            InterfaceC546960LQl categoryType = interfaceC546960LQl;
                            CategoryItemInternal categoryItem = categoryItemInternal;
                            Intrinsics.checkNotNullParameter(materialItem3, "materialItem");
                            Intrinsics.checkNotNullParameter(categoryType, "categoryType");
                            Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
                            ((ArrayList) categoryItem.d).add(materialItem3);
                            C567720M8h c567720M8h = categoryTypeToWrapperMap2.get(categoryType);
                            if (c567720M8h != null) {
                                InterfaceC567830M8s interfaceC567830M8s = groupStrategyProvider2;
                                Object obj2 = folderKey;
                                Map<Object, GroupItemInternal> map = changedGroups;
                                Function4<Object, InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>, C567780M8n, Object> function4 = mapKeyProvider;
                                for (Class<? extends InterfaceC567750M8k> cls : c567720M8h.LIZIZ) {
                                    IteratorFunctionsKt.LIZ(materialItem3, interfaceC567830M8s.LIZ(cls), new ALambdaS236S0300000_13(categoryItem, (CategoryItemInternal) cls, (Class<? extends InterfaceC567750M8k>) interfaceC567830M8s, (InterfaceC567830M8s) 5), cls, obj2, categoryType, map, function4);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            defaultFolderItemIterator.l.unlock();
        }
        DefaultFolderItemIterator defaultFolderItemIterator2 = (DefaultFolderItemIterator) aLambdaS486S0200000_13.l1;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C0X2I c0x2i = (C0X2I) entry.getKey();
            GroupItemInternal groupItemInternal = (GroupItemInternal) entry.getValue();
            Class<? extends InterfaceC567750M8k> cls = (Class) c0x2i.LIZJ;
            Comparator<InterfaceC568000M9j> comparatorLIZ = defaultFolderItemIterator2.g.LIZ(cls).LIZ((C567780M8n) c0x2i.LIZLLL);
            if (comparatorLIZ != null) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(groupItemInternal.c, comparatorLIZ);
            }
        }
        ((DefaultFolderItemIterator) aLambdaS486S0200000_13.l1).LJ();
        InterfaceC567510M7m interfaceC567510M7m2 = ((DefaultFolderItemIterator) aLambdaS486S0200000_13.l1).e;
        if (interfaceC567510M7m2 != null) {
            interfaceC567510M7m2.LJI(materialList.size(), false);
        }
        return TuplesKt.to(new C0IFC(((C0IFC) aLambdaS486S0200000_13.l0).LIZ + materialList.size(), ((DefaultFolderItemIterator) aLambdaS486S0200000_13.l1).f.hasNext()), TuplesKt.to(CollectionsKt___CollectionsKt.toList(((DefaultFolderItemIterator) aLambdaS486S0200000_13.l1).j.values()), Unit.INSTANCE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) throws JSONException {
        C1351240l9r c1351240l9r;
        C0LMC c0lmc;
        C554880Lil it = (C554880Lil) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((SeriesDetailOperator) aLambdaS486S0200000_13.l1).f;
        if (str != null && !Intrinsics.areEqual(str, it.LIZ.LJ)) {
            ((InterfaceC2264641Ddj) aLambdaS486S0200000_13.l0).onRefreshResult(it.LIZ.LIZIZ, ((SeriesDetailOperator) aLambdaS486S0200000_13.l1).a.F.LIZ);
            SeriesDetailOperator seriesDetailOperator = (SeriesDetailOperator) aLambdaS486S0200000_13.l1;
            FragmentActivity fragmentActivity = seriesDetailOperator.b;
            if (fragmentActivity != null) {
                C554890Lim.LIZ(fragmentActivity).a.setValue(Boolean.valueOf(seriesDetailOperator.a.F.LIZIZ));
            }
            ((SeriesDetailOperator) aLambdaS486S0200000_13.l1).f = it.LIZ.LJ;
        } else {
            SeriesDetailOperator seriesDetailOperator2 = (SeriesDetailOperator) aLambdaS486S0200000_13.l1;
            SeriesFlowDataSet seriesFlowDataSet = it.LIZ;
            seriesDetailOperator2.f = seriesFlowDataSet.LJ;
            Object obj2 = seriesFlowDataSet.LIZJ.LIZIZ;
            InterfaceC2264641Ddj interfaceC2264641Ddj = (InterfaceC2264641Ddj) aLambdaS486S0200000_13.l0;
            if (!seriesDetailOperator2.e) {
                seriesDetailOperator2.e = true;
                interfaceC2264641Ddj.onRefreshResult(seriesFlowDataSet.LIZIZ, seriesDetailOperator2.a.F.LIZ);
                FragmentActivity fragmentActivity2 = seriesDetailOperator2.b;
                if (fragmentActivity2 != null) {
                    C554890Lim.LIZ(fragmentActivity2).a.setValue(Boolean.valueOf(seriesDetailOperator2.a.F.LIZIZ));
                }
            } else if (!(obj2 instanceof C554410Li0) && !(obj2 instanceof C554420Li1)) {
                if (obj2 instanceof C554330Lhs) {
                    Collection collection = ((C554330Lhs) obj2).LIZ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        String aid = ((Aweme) it2.next()).getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        arrayList.add(aid);
                    }
                    interfaceC2264641Ddj.E71(new C0LO7(arrayList));
                } else if (obj2 instanceof C554340Lht) {
                    Fragment fragment = interfaceC2264641Ddj.getFragment();
                    if ((fragment instanceof C1351240l9r) && (c1351240l9r = (C1351240l9r) fragment) != null && (c0lmc = c1351240l9r.u) != null) {
                        c0lmc.onItemDeleted(((C554340Lht) obj2).LIZ);
                    }
                } else if (obj2 instanceof C554400Lhz) {
                    if (((C554400Lhz) obj2).LIZJ) {
                        interfaceC2264641Ddj.onLoadLatestResult(seriesFlowDataSet.LIZIZ, seriesDetailOperator2.a.F.LIZ);
                    } else {
                        interfaceC2264641Ddj.onLoadMoreResult(seriesFlowDataSet.LIZIZ, seriesDetailOperator2.a.F.LIZ);
                    }
                    FragmentActivity fragmentActivity3 = seriesDetailOperator2.b;
                    if (fragmentActivity3 != null) {
                        C554890Lim.LIZ(fragmentActivity3).a.setValue(Boolean.valueOf(seriesDetailOperator2.a.F.LIZIZ));
                    }
                }
            } else {
                interfaceC2264641Ddj.onRefreshResult(seriesFlowDataSet.LIZIZ, seriesDetailOperator2.a.F.LIZ);
                FragmentActivity fragmentActivity4 = seriesDetailOperator2.b;
                if (fragmentActivity4 != null) {
                    C554890Lim.LIZ(fragmentActivity4).a.setValue(Boolean.valueOf(seriesDetailOperator2.a.F.LIZIZ));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS486S0200000_13 aLambdaS486S0200000_13, Object obj) {
        String strJoinToString$default;
        SystemContent.Key key;
        Long longOrNull;
        String strLJIL;
        String str;
        String link;
        int length;
        String str2;
        String str3;
        SystemViewHolder systemViewHolder = (SystemViewHolder) aLambdaS486S0200000_13.l1;
        SystemContent content = (SystemContent) aLambdaS486S0200000_13.l0;
        systemViewHolder.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        SystemContent.Key[] template = content.getTemplate();
        if (template != null) {
            ArrayList arrayList = new ArrayList();
            for (SystemContent.Key key2 : template) {
                Map<String, String> extra = key2.getExtra();
                if (extra != null) {
                    str3 = extra.get("a:spring_notice_type");
                } else {
                    str3 = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str3)) {
                    arrayList.add(key2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map<String, String> extra2 = ((SystemContent.Key) it.next()).getExtra();
                if (extra2 != null) {
                    str2 = extra2.get("a:spring_notice_type");
                } else {
                    str2 = null;
                }
                arrayList2.add(str2);
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        SystemContent.Key[] template2 = content.getTemplate();
        if (template2 != null && template2.length - 1 >= 0) {
            while (true) {
                int i = length - 1;
                key = template2[length];
                if (key.getAction() == 6 && IMExtensionsKt.isNonNullOrEmpty(key.getLink())) {
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        } else {
            key = null;
        }
        if (key != null && (link = key.getLink()) != null) {
            Uri uri = Uri.parse(C581710Mkw.LIZIZ(link, String.valueOf(systemViewHolder.Z2().getConversationShortId()), MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "click_chat_notice"))));
            String queryParameter = uri.getQueryParameter("chat_type");
            String queryParameter2 = uri.getQueryParameter("to_user_id");
            String queryParameter3 = uri.getQueryParameter("cid");
            String queryParameter4 = uri.getQueryParameter("chat_game_type");
            String queryParameter5 = uri.getQueryParameter("task_type");
            String queryParameter6 = uri.getQueryParameter("task_id");
            String queryParameter7 = uri.getQueryParameter("enter_from");
            String queryParameter8 = uri.getQueryParameter("enter_method");
            if (strJoinToString$default == null || strJoinToString$default.length() == 0) {
                strJoinToString$default = systemViewHolder.Z2().getExt().get("a:spring_notice_type");
            }
            C1866710yZG.LJFF("sf_2024_chat_task_notice_show", MapsKt__MapsKt.mapOf(TuplesKt.to("params_for_activity", "ug_activity"), TuplesKt.to("enter_from", queryParameter7), TuplesKt.to("enter_method", queryParameter8), TuplesKt.to("chat_type", queryParameter), TuplesKt.to("to_user_id", queryParameter2), TuplesKt.to("conversation_id", queryParameter3), TuplesKt.to("chat_game_type", queryParameter4), TuplesKt.to("task_type", queryParameter5), TuplesKt.to("task_id", queryParameter6), TuplesKt.to("notice_type", strJoinToString$default)));
        } else {
            String str4 = systemViewHolder.Z2().getExt().get("a:spring_notice_task_type");
            if (str4 != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4);
            } else {
                longOrNull = null;
            }
            String str5 = systemViewHolder.Z2().getExt().get("a:spring_notice_task_id");
            String str6 = systemViewHolder.Z2().getExt().get("a:spring_notice_type");
            if (str6 == null) {
                str6 = "others";
            }
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(systemViewHolder.Z2().getConversationShortId()));
            if (conversationLJI != null) {
                if (conversationLJI.isSingleChat()) {
                    str = "private";
                } else {
                    str = "group";
                }
                if (conversationLJI.isSingleChat()) {
                    strLJIL = ConversationExtKt.LJIL(conversationLJI);
                } else {
                    strLJIL = "";
                }
            } else {
                strLJIL = null;
                str = null;
            }
            C1866710yZG.LJFF("sf_2024_chat_task_notice_show", MapsKt__MapsKt.mapOf(TuplesKt.to("params_for_activity", "ug_activity"), TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "click_chat_notice"), TuplesKt.to("chat_type", String.valueOf(str)), TuplesKt.to("to_user_id", String.valueOf(strLJIL)), TuplesKt.to("conversation_id", String.valueOf(systemViewHolder.Z2().getConversationId())), TuplesKt.to("chat_game_type", C1842380xw1.LIZ(longOrNull)), TuplesKt.to("task_type", String.valueOf(longOrNull)), TuplesKt.to("task_id", String.valueOf(str5)), TuplesKt.to("notice_type", str6)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(MediaModel mediaModel, MediaModel mediaModel2, Function1<? super MediaModel, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = mediaModel;
        this.l0 = mediaModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(DefaultBroadcastSource defaultBroadcastSource, C567770M8m c567770M8m, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultBroadcastSource;
        this.l0 = c567770M8m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(MFMsgReachComponent mFMsgReachComponent, C1021510ca2 c1021510ca2, int i) {
        super(1);
        this.$t = i;
        this.l1 = mFMsgReachComponent;
        this.l0 = c1021510ca2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(Function1 function1, Function1<? super List<? extends C099G>, ? extends List<MyMediaModel>> function12, Comparator<MyMediaModel> comparator) {
        super(1);
        this.$t = comparator;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(IMEditVideoViewHolder iMEditVideoViewHolder, MediaModel mediaModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = iMEditVideoViewHolder;
        this.l0 = mediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(Uploader.AnonymousClass3 anonymousClass3, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = anonymousClass3;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS486S0200000_13(SharedAlbumFeedPresenter sharedAlbumFeedPresenter, C556930Lm4 c556930Lm4, int i) {
        super(1);
        this.$t = i;
        this.l1 = sharedAlbumFeedPresenter;
        this.l0 = c556930Lm4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS486S0200000_13(CollectsCardHandler collectsCardHandler, CollectsCardHandler collectsCardHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = collectsCardHandler;
        this.l0 = collectsCardHandler2;
    }
}
