package kotlin.jvm.internal;

import X.AbstractC844450Wxk;
import X.AbstractC844520Wxr;
import X.AnonymousClass1160;
import X.C023B;
import X.C023D;
import X.C023E;
import X.C05DQ;
import X.C05FW;
import X.C095Q;
import X.C0CV1;
import X.C0X89;
import X.C0X8C;
import X.C0X8G;
import X.C0X8I;
import X.C0X8N;
import X.C0X9C;
import X.C0XAI;
import X.C0XAJ;
import X.C0XD3;
import X.C0XF7;
import X.C0XFA;
import X.C0XFH;
import X.C0XIM;
import X.C0XJ1;
import X.C0XJ5;
import X.C0XKK;
import X.C0XKL;
import X.C0XKN;
import X.C0XKS;
import X.C0XL1;
import X.C0XM7;
import X.C0XNL;
import X.C0XOL;
import X.C0XZ0;
import X.C0XZ2;
import X.C10IO;
import X.C1214150hak;
import X.C1302604wX;
import X.C1489270okU;
import X.C16H1;
import X.C1791600wc7;
import X.C19348710g6;
import X.C19512111Fk;
import X.C19545211Sd;
import X.C1972707hK;
import X.C20788216Gf;
import X.C21629519e6;
import X.C23646098f;
import X.C2384121IEl;
import X.C383960Eul;
import X.C827060WPt;
import X.C828200WUd;
import X.C829270WYg;
import X.C829300WYj;
import X.C829390WYs;
import X.C829490WZc;
import X.C830190Wak;
import X.C830200Wal;
import X.C832270We6;
import X.C838810Woe;
import X.C840660Wrd;
import X.C840670Wre;
import X.C840690Wrg;
import X.C841060WsH;
import X.C841080WsJ;
import X.C841600Wt9;
import X.C842180Wu5;
import X.C842950WvK;
import X.C844230WxO;
import X.C844440Wxj;
import X.C844460Wxl;
import X.C844470Wxm;
import X.C844480Wxn;
import X.C844500Wxp;
import X.C844510Wxq;
import X.C844630Wy2;
import X.C846240X1n;
import X.C847700X7d;
import X.C849530XEe;
import X.C851100XKf;
import X.C854150XVy;
import X.C854750XYg;
import X.C855850Xb2;
import X.C859430Xgo;
import X.C882420Ycn;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC835660WjZ;
import X.InterfaceC844280WxT;
import X.InterfaceC845230Wz0;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.android.live.broadcastgame.xplay.screendetect.XplayAudienceScreenDetector;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.classroom.classroom_base.performance.ClassroomPageMonitorEvent;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.JoinVipImGroupResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.bean.UserInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.BottomBarPresenter;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.AbsLabelLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultNoMoreLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.LiveLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.outline.CourseServiceViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomInitialRequestResultViewModel;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.bytedance.ies.ugc.aweme.classroom.outline.LoadState;
import com.bytedance.ies.ugc.aweme.classroom.outline.OutlineLoadState;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.dito.data.DitoToolbarStyle;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.lynx.audio.LuckyCatXResourceLoader;
import com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatCommonResourceLoader;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.BaseEntranceConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.DoubleCheckDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.GuideShowLimits;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanEntStyle3Presenter$onBind$2$inputFragment$1$1;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuDislikeUtil;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuRemoteGuideUtil;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchDownloadVideoModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchOperationModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPControlSpeedModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPLLMRecommendModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.subtitle.LPPSubtitleModule;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper;
import com.ss.android.ugc.aweme.following.group.DeleteFollowingGroupResponse;
import com.ss.android.ugc.aweme.following.group.FollowGroup;
import com.ss.android.ugc.aweme.following.group.FollowGroupDetailActivity;
import com.ss.android.ugc.aweme.following.group.FollowingCustomGroupFragment;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupUserListResponse;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupDetailViewModel;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerUtil;
import com.ss.android.ugc.aweme.following.qa.ask.QATextPublishResponse;
import com.ss.android.ugc.aweme.following.qa.ask.QuestionAskApi;
import com.ss.android.ugc.aweme.following.qa.ask.QuestionAskDialog;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyAppViewBinder;
import com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp.RecentlyUseAppsComponent;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.AlbumCollectPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.segment.PanelSegmentPresenter;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHighLightPicVH;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumVideoViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleBackBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleCloseBtn;
import com.ss.android.ugc.aweme.qrcode.aigc.ui.QRPreviewDialogFragment;
import com.ss.android.ugc.aweme.school.model.FeedSchoolResponse;
import com.ss.android.ugc.aweme.school.model.PullType;
import com.ss.android.ugc.aweme.school.model.SchoolAwemeModel;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListViewHolder;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.recentgame.RecommendGameComponent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.notice.message.BasicNoticeViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.QaUserInfo;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ALambdaS493S0200000_20 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(C827060WPt c827060WPt, C827060WPt<C0XF7> c827060WPt2, BaseListCellComponentProxy baseListCellComponentProxy) {
        super(1);
        this.$t = baseListCellComponentProxy;
        this.l0 = c827060WPt;
        this.l1 = c827060WPt2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C841060WsH c841060WsH, QuestionAskDialog questionAskDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = c841060WsH;
        this.l1 = questionAskDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(AbstractC844520Wxr abstractC844520Wxr, InitRequestPresenter initRequestPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = abstractC844520Wxr;
        this.l1 = initRequestPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C846240X1n c846240X1n, Animator.AnimatorListener animatorListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = c846240X1n;
        this.l0 = animatorListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C0X8N c0x8n, DanmakuBlockingWordsListLandscapePanel danmakuBlockingWordsListLandscapePanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0x8n;
        this.l1 = danmakuBlockingWordsListLandscapePanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C0X8N c0x8n, DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0x8n;
        this.l1 = danmakuBlockingWordsListPortraitPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C0XAI c0xai, C095Q c095q, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0xai;
        this.l0 = c095q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C0XAI c0xai, C0X8C c0x8c, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0xai;
        this.l0 = c0x8c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(InterfaceC1791130wbM interfaceC1791130wbM, InterfaceC1790950wb4 interfaceC1790950wb4, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1791130wbM;
        this.l0 = interfaceC1790950wb4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(C10IO c10io, C10IO c10io2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = c10io;
        this.l0 = c10io2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(AnonymousClass1160 anonymousClass1160, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = anonymousClass1160;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Activity activity, C05FW c05fw, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c05fw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Activity activity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Activity activity, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Context context, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Context context, LPPLLMRecommendModule lPPLLMRecommendModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = lPPLLMRecommendModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Spannable spannable, TextView textView, int i) {
        super(1);
        this.$t = i;
        this.l0 = spannable;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(FragmentActivity fragmentActivity, MoleBackBtn moleBackBtn, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = moleBackBtn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(FragmentActivity fragmentActivity, MoleCloseBtn moleCloseBtn, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = moleCloseBtn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(XplayAudienceScreenDetector xplayAudienceScreenDetector, Bitmap bitmap, int i) {
        super(1);
        this.$t = i;
        this.l1 = xplayAudienceScreenDetector;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(EzPagingEvent.Success.Refresh refresh, EzPagingEvent.Success.Refresh<InterfaceC844280WxT> refresh2, AnchorInfo anchorInfo) {
        super(1);
        this.$t = anchorInfo;
        this.l1 = refresh;
        this.l0 = refresh2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(ServiceEntrance serviceEntrance, CourseServiceViewHolder courseServiceViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = serviceEntrance;
        this.l1 = courseServiceViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(BottomBarPresenter bottomBarPresenter, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l1 = bottomBarPresenter;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(InitRequestPresenter initRequestPresenter, AbstractC844520Wxr abstractC844520Wxr, int i) {
        super(1);
        this.$t = i;
        this.l1 = initRequestPresenter;
        this.l0 = abstractC844520Wxr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(ClassroomLessonViewHolder classroomLessonViewHolder, LessonState lessonState, int i) {
        super(1);
        this.$t = i;
        this.l1 = classroomLessonViewHolder;
        this.l0 = lessonState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(DefaultLessonComponentBinder defaultLessonComponentBinder, KProperty1 kProperty1, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultLessonComponentBinder;
        this.l0 = kProperty1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(DefaultNoMoreLessonComponentBinder defaultNoMoreLessonComponentBinder, KProperty1 kProperty1, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultNoMoreLessonComponentBinder;
        this.l0 = kProperty1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LessonVideoPlayState lessonVideoPlayState, DefaultLessonComponentBinder defaultLessonComponentBinder, int i) {
        super(1);
        this.$t = i;
        this.l0 = lessonVideoPlayState;
        this.l1 = defaultLessonComponentBinder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LoadState loadState, AbstractC844520Wxr abstractC844520Wxr, int i) {
        super(1);
        this.$t = i;
        this.l0 = loadState;
        this.l1 = abstractC844520Wxr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(DitoToolbarStyle ditoToolbarStyle, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = ditoToolbarStyle;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(CompletionBlock completionBlock, CompletionBlock<C023E> completionBlock2, C023D c023d) {
        super(1);
        this.$t = c023d;
        this.l0 = completionBlock;
        this.l1 = completionBlock2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LuckyCatXResourceLoader luckyCatXResourceLoader, Function2 function2, int i) {
        super(1);
        this.$t = i;
        this.l1 = luckyCatXResourceLoader;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LuckyCatCommonResourceLoader luckyCatCommonResourceLoader, Function2 function2, int i) {
        super(1);
        this.$t = i;
        this.l1 = luckyCatCommonResourceLoader;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader luckyCatXResourceLoader, Function2 function2, int i) {
        super(1);
        this.$t = i;
        this.l1 = luckyCatXResourceLoader;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(BaseEntranceConfig baseEntranceConfig, BaseEntranceConfig baseEntranceConfig2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = baseEntranceConfig;
        this.l0 = baseEntranceConfig2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LPPBatchDownloadVideoModule lPPBatchDownloadVideoModule, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPBatchDownloadVideoModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LPPBatchOperationModule lPPBatchOperationModule, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPBatchOperationModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LPPControlSpeedModule lPPControlSpeedModule, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPControlSpeedModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LPPSubtitleModule lPPSubtitleModule, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = lPPSubtitleModule;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(FollowingCustomGroupFragment followingCustomGroupFragment, C0XL1 c0xl1, int i) {
        super(1);
        this.$t = i;
        this.l1 = followingCustomGroupFragment;
        this.l0 = c0xl1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(RecentlyAppViewBinder recentlyAppViewBinder, RecentlyAppViewBinder.ViewHolder viewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = recentlyAppViewBinder;
        this.l1 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(RecentlyUseAppsComponent recentlyUseAppsComponent, C830190Wak c830190Wak, int i) {
        super(1);
        this.$t = i;
        this.l1 = recentlyUseAppsComponent;
        this.l0 = c830190Wak;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(AlbumCollectPresenter albumCollectPresenter, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = albumCollectPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(BaseEzListPresenter baseEzListPresenter, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseEzListPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(PanelSegmentPresenter panelSegmentPresenter, QModel qModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = panelSegmentPresenter;
        this.l0 = qModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(PhotoData photoData, PoiAlbumFragment poiAlbumFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoData;
        this.l1 = poiAlbumFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(PhotoData photoData, PoiAlbumHighLightPicVH poiAlbumHighLightPicVH, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoData;
        this.l1 = poiAlbumHighLightPicVH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(PhotoData photoData, PoiAlbumVideoViewHolder poiAlbumVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = photoData;
        this.l1 = poiAlbumVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(MoleBackBtn moleBackBtn, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = moleBackBtn;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(QRPreviewDialogFragment qRPreviewDialogFragment, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = qRPreviewDialogFragment;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(SchoolAwemeModel schoolAwemeModel, C859430Xgo c859430Xgo, int i) {
        super(1);
        this.$t = i;
        this.l1 = schoolAwemeModel;
        this.l0 = c859430Xgo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(PrivacyListViewHolder privacyListViewHolder, C0XKL c0xkl, int i) {
        super(1);
        this.$t = i;
        this.l1 = privacyListViewHolder;
        this.l0 = c0xkl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(BaseListCellComponentProxy baseListCellComponentProxy, HomeSideBarDataViewModel homeSideBarDataViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseListCellComponentProxy;
        this.l0 = homeSideBarDataViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(BaseSideBarCellComponent baseSideBarCellComponent, BaseSideBarCellComponent baseSideBarCellComponent2, List<String> list) {
        super(1);
        this.$t = list;
        this.l0 = baseSideBarCellComponent;
        this.l1 = baseSideBarCellComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(RecommendGameComponent recommendGameComponent, C830200Wal c830200Wal, int i) {
        super(1);
        this.$t = i;
        this.l1 = recommendGameComponent;
        this.l0 = c830200Wal;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(BasicNoticeViewHolder basicNoticeViewHolder, BaseNotice baseNotice, int i) {
        super(1);
        this.$t = i;
        this.l1 = basicNoticeViewHolder;
        this.l0 = baseNotice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(List list, List<String> list2, HomeSideBarDataViewModel homeSideBarDataViewModel) {
        super(1);
        this.$t = homeSideBarDataViewModel;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(Function1 function1, Function1<? super T, Unit> function12, T t2) {
        super(1);
        this.$t = t2;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(Function1 function1, Function1<? super T, Boolean> function12, Function1<? super T, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(Function2 function2, Function2<? super Boolean, ? super Pair<Integer, String>, Unit> function22, C19545211Sd c19545211Sd) {
        super(1);
        this.$t = c19545211Sd;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<DuxPopupNotice> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(KProperty1 kProperty1, AbsLabelLessonComponentBinder absLabelLessonComponentBinder, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l1 = absLabelLessonComponentBinder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(KProperty1 kProperty1, DefaultLessonComponentBinder defaultLessonComponentBinder, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l1 = defaultLessonComponentBinder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(KProperty1 kProperty1, LiveLessonComponentBinder liveLessonComponentBinder, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l1 = liveLessonComponentBinder;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS493S0200000_20.l0, (Intent) aLambdaS493S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS493S0200000_20.l0, (Intent) aLambdaS493S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        OutlineLoadState setState = (OutlineLoadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(new C844440Wxj((LoadState) aLambdaS493S0200000_20.l0, (AbstractC844520Wxr) aLambdaS493S0200000_20.l1), setState.recommendListLoadState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((BaseEntranceConfig) aLambdaS493S0200000_20.l1).LJFF = Boolean.valueOf(zBooleanValue);
        ((Function1) aLambdaS493S0200000_20.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        ((Boolean) obj).booleanValue();
        ((Function1) aLambdaS493S0200000_20.l0).invoke(aLambdaS493S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((RecentlyAppViewBinder) aLambdaS493S0200000_20.l0).d.LIZLLL(((RecentlyAppViewBinder.ViewHolder) aLambdaS493S0200000_20.l1).f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C0XIM c0xim;
        ((Boolean) obj).booleanValue();
        Aweme aweme = (Aweme) aLambdaS493S0200000_20.l1;
        if (aweme != null && (c0xim = (C0XIM) aLambdaS493S0200000_20.l0) != null) {
            c0xim.rt0(aweme, "select_panel");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        MetaInfo2 metaInfo2 = (MetaInfo2) obj;
        BaseEzListPresenter baseEzListPresenter = (BaseEzListPresenter) aLambdaS493S0200000_20.l1;
        AlbumQModel albumQModel = (AlbumQModel) ((QModel) aLambdaS493S0200000_20.l0);
        Intrinsics.checkNotNull(metaInfo2);
        baseEzListPresenter.LLJZ(metaInfo2, albumQModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C829490WZc c829490WZc = (C829490WZc) obj;
        if (c829490WZc != null) {
            ((BaseSideBarCellComponent) aLambdaS493S0200000_20.l0).LJIJJLI((List) aLambdaS493S0200000_20.l1, c829490WZc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BasicNoticeViewHolder) aLambdaS493S0200000_20.l1).i2((BaseNotice) aLambdaS493S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BasicNoticeViewHolder) aLambdaS493S0200000_20.l1).i2((BaseNotice) aLambdaS493S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BasicNoticeViewHolder) aLambdaS493S0200000_20.l1).i2((BaseNotice) aLambdaS493S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BasicNoticeViewHolder) aLambdaS493S0200000_20.l1).i2((BaseNotice) aLambdaS493S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ((Function2) aLambdaS493S0200000_20.l0).invoke(Boolean.FALSE, new Pair(4, "need login"));
        String message = throwable.getMessage();
        if (message != null) {
            GameCPLogger.LIZIZ("DownloadView", message);
        }
        GamePromoteTrack.LJIILLIIL((C19545211Sd) aLambdaS493S0200000_20.l1, "fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        ClassroomPageState setState = (ClassroomPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.course, (List) aLambdaS493S0200000_20.l1, setState.currentCategory, setState.categories, (LessonState) aLambdaS493S0200000_20.l0, setState.currentAnchorInfo, setState.orientationType, setState.isTrialMode, setState.epStudentUidStr, setState.isUserBanned);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) it;
        if (C844230WxO.LIZ[((LessonStatus) ((KProperty1) aLambdaS493S0200000_20.l0).get(((AbsLabelLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZ)).getLessonType().ordinal()] == 1) {
            imageView.setImageResource(R.drawable.__res_0x7f081021);
            ViewExtensionsKt.LJIIIIZZ(imageView);
        } else {
            ViewExtensionsKt.makeGone(imageView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.5f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZJ)))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.6f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIILLIIL())))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        int i;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView imageView = (ImageView) it;
        if (((LessonStatus) ((KProperty1) aLambdaS493S0200000_20.l0).get(((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZ)).getLessonType() == LessonType.LiveLesson) {
            i = R.drawable.__res_0x7f082a75;
        } else {
            i = R.drawable.__res_0x7f082ac7;
        }
        imageView.setImageResource(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ImageViewCompat.setImageTintList((ImageView) it, ColorStateList.valueOf(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.5f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZJ)))).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ImageViewCompat.setImageTintList((ImageView) it, ColorStateList.valueOf(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.6f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIILLIIL())))).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.5f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZJ)))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.6f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIILLIIL())))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        try {
            Intrinsics.checkNotNull(bitmap);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                C854150XVy.LIZ((Spannable) aLambdaS493S0200000_20.l0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                ((TextView) aLambdaS493S0200000_20.l1).setText((Spannable) aLambdaS493S0200000_20.l0);
            }
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.msg21.GameMsgRecyclerView$Companion$loadGiftIconIntoTextView$1", "inv1", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) it;
        lottieAnimationView.setRepeatCount(-1);
        C829390WYs.LIZIZ(lottieAnimationView, ((LessonVideoPlayState) aLambdaS493S0200000_20.l0).isSelected());
        lottieAnimationView.setAnimation(((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIIZILJ());
        lottieAnimationView.setImageAssetsFolder("player_anim");
        if (((LessonVideoPlayState) aLambdaS493S0200000_20.l0) == LessonVideoPlayState.PLAY) {
            lottieAnimationView.playAnimation();
        } else {
            lottieAnimationView.pauseAnimation();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        it.setBackgroundResource(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJ()), Integer.valueOf(((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIJI()))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.9f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZJ)))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(C842950WvK.LIZ(0.75f, ((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIILLIIL())))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DefaultLessonComponentBinder defaultLessonComponentBinder = (DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) defaultLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(defaultLessonComponentBinder.LJIJJ()), Integer.valueOf(((DefaultLessonComponentBinder) aLambdaS493S0200000_20.l1).LJIILLIIL()))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        int i;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) it;
        if (((DefaultNoMoreLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZ.d) {
            i = 17;
        } else {
            i = 8388611;
        }
        textView.setGravity(i);
        textView.setText((CharSequence) ((KProperty1) aLambdaS493S0200000_20.l0).get(((DefaultNoMoreLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLessonComponentBinder liveLessonComponentBinder = (LiveLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) liveLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(liveLessonComponentBinder.LJ), Integer.valueOf(C842950WvK.LIZ(0.6f, ((LiveLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZJ)))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLessonComponentBinder liveLessonComponentBinder = (LiveLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ((TextView) it).setTextColor(((Number) liveLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(liveLessonComponentBinder.LJ), Integer.valueOf(C842950WvK.LIZ(0.6f, ((LiveLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZLLL)))).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLessonComponentBinder liveLessonComponentBinder = (LiveLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ImageViewCompat.setImageTintList((ImageView) it, ColorStateList.valueOf(((Number) liveLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(liveLessonComponentBinder.LJ), Integer.valueOf(C842950WvK.LIZ(0.5f, ((LiveLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZJ)))).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLessonComponentBinder liveLessonComponentBinder = (LiveLessonComponentBinder) aLambdaS493S0200000_20.l1;
        ImageViewCompat.setImageTintList((ImageView) it, ColorStateList.valueOf(((Number) liveLessonComponentBinder.LJIL((KProperty1) aLambdaS493S0200000_20.l0, Integer.valueOf(liveLessonComponentBinder.LJ), Integer.valueOf(C842950WvK.LIZ(0.6f, ((LiveLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZLLL)))).intValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Function2 function2 = (Function2) aLambdaS493S0200000_20.l0;
        ((LuckyCatXResourceLoader) aLambdaS493S0200000_20.l1).getClass();
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        function2.invoke((Throwable) obj, Boolean.valueOf(luckyCatConfigManager.isDebug()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Function2 function2 = (Function2) aLambdaS493S0200000_20.l0;
        ((LuckyCatCommonResourceLoader) aLambdaS493S0200000_20.l1).getClass();
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        function2.invoke((Throwable) obj, Boolean.valueOf(luckyCatConfigManager.isDebug()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Function2 function2 = (Function2) aLambdaS493S0200000_20.l0;
        ((com.bytedance.ug.sdk.luckycat.lynx.behavior.LuckyCatXResourceLoader) aLambdaS493S0200000_20.l1).getClass();
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        function2.invoke((Throwable) obj, Boolean.valueOf(luckyCatConfigManager.isDebug()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Function2 function2 = (Function2) aLambdaS493S0200000_20.l0;
        ((com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader) aLambdaS493S0200000_20.l1).getClass();
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        function2.invoke((Throwable) obj, Boolean.valueOf(luckyCatConfigManager.isDebug()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isInit()) {
            it.init(AppContextManager.INSTANCE.getApplicationContext());
        }
        it.navigationTo((Activity) aLambdaS493S0200000_20.l0, (Uri) aLambdaS493S0200000_20.l1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        C0X8N c0x8n = (C0X8N) aLambdaS493S0200000_20.l0;
        builder.LIZIZ = c0x8n.LIZIZ;
        builder.LJIJJ = c0x8n;
        builder.LJIIZILJ = false;
        builder.LJIJ = "添加";
        builder.LIZLLL = "可以输入10个字以内的屏蔽词";
        builder.LJIJI = 10;
        DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel = (DanmakuBlockingWordsListPortraitPanel) aLambdaS493S0200000_20.l1;
        builder.LJIILL = danmakuBlockingWordsListPortraitPanel.enterFrom;
        builder.LJIIIIZZ = false;
        builder.LJIL = new ALambdaS339S0300000_20((C0X8N) aLambdaS493S0200000_20.l0, danmakuBlockingWordsListPortraitPanel, builder, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        C855850Xb2 c855850Xb2 = C855850Xb2.LIZ;
        Activity activity = (Activity) aLambdaS493S0200000_20.l1;
        Aweme aweme = (Aweme) aLambdaS493S0200000_20.l0;
        c855850Xb2.getClass();
        C855850Xb2.LIZ(activity, aweme, "delete_toast");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuDislikeUtil.LIZLLL--;
        ((Ref.BooleanRef) aLambdaS493S0200000_20.l0).element = true;
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) ((Ref.ObjectRef) aLambdaS493S0200000_20.l1).element;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText("该弹幕已隐藏 取消不喜欢");
        C05DQ.LIZ(textView, "取消不喜欢", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0601f4), new ALambdaS493S0200000_20((Ref.BooleanRef) aLambdaS493S0200000_20.l0, (Ref.BooleanRef) aLambdaS493S0200000_20.l1, (Ref.ObjectRef<DuxPopupNotice>) 45), AFLambdaS378S0000000_20.get$arr$(125), 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(LPPControlSpeedModule.k, iIntValue);
        if (f != null) {
            ((LPPControlSpeedModule) aLambdaS493S0200000_20.l1).LJJJIL((Context) aLambdaS493S0200000_20.l0, f.floatValue(), iIntValue);
            ((LPPControlSpeedModule) aLambdaS493S0200000_20.l1).LJJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C1791600wc7 verifyResult = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
        if (verifyResult.LJ()) {
            ((InterfaceC1791130wbM) aLambdaS493S0200000_20.l1).ka((InterfaceC1790950wb4) aLambdaS493S0200000_20.l0);
            ((InterfaceC1791130wbM) aLambdaS493S0200000_20.l1).M7((InterfaceC1790950wb4) aLambdaS493S0200000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        boolean zBooleanValue = ((Boolean) ((Function1) aLambdaS493S0200000_20.l1).invoke(obj)).booleanValue();
        ExtsKt.onFalse(zBooleanValue, new ALambdaS493S0200000_20((Function1) aLambdaS493S0200000_20.l0, (Function1<? super int, Unit>) obj, 60));
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        ClassroomPageState setState = (ClassroomPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.course, ((EzPagingEvent.Success.Refresh) aLambdaS493S0200000_20.l1).getData(), setState.currentCategory, setState.categories, setState.currentLesson, (AnchorInfo) aLambdaS493S0200000_20.l0, setState.orientationType, setState.isTrialMode, setState.epStudentUidStr, setState.isUserBanned);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        InterfaceC829820Wa9 interfaceC829820Wa9LIZLLL = ((C849530XEe) aLambdaS493S0200000_20.l1).LIZLLL();
        if (interfaceC829820Wa9LIZLLL != null) {
            interfaceC829820Wa9LIZLLL.LJJJJI(new C829270WYg(((C829300WYj) aLambdaS493S0200000_20.l0).LIZLLL(), false), ((C849530XEe) aLambdaS493S0200000_20.l1).a.LIZIZ, "show_outer_dot");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("module_location", "top_collection");
        it.appendParam("pic_length", ((PhotoData) aLambdaS493S0200000_20.l0).getVideoHeight());
        it.appendParam("pic_width", ((PhotoData) aLambdaS493S0200000_20.l0).getVideoWidth());
        if (((PoiAlbumHighLightPicVH) aLambdaS493S0200000_20.l1).a.h) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        it.appendParam("is_video", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("module_location", "top_collection");
        it.appendParam("pic_length", ((PhotoData) aLambdaS493S0200000_20.l0).getVideoHeight());
        it.appendParam("pic_width", ((PhotoData) aLambdaS493S0200000_20.l0).getVideoWidth());
        if (((PoiAlbumVideoViewHolder) aLambdaS493S0200000_20.l1).a.h) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        it.appendParam("is_video", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C10IO) aLambdaS493S0200000_20.l1).LJJLJLI("name_panel");
        ((C10IO) aLambdaS493S0200000_20.l1).getClass();
        C10IO.LJLI("copy_nick_name");
        ((Function0) aLambdaS493S0200000_20.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        if (Intrinsics.areEqual(((C0XZ0) obj).LIZIZ, "profile_split_container")) {
            ((MoleBackBtn) aLambdaS493S0200000_20.l1).h = IPadMultiScreenDelegate.INSTANCE.LJJ((FragmentActivity) aLambdaS493S0200000_20.l0);
            MoleBackBtn moleBackBtn = (MoleBackBtn) aLambdaS493S0200000_20.l1;
            if (moleBackBtn.a != moleBackBtn.h) {
                moleBackBtn.LJFF().onResume();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0XM7.LIZ(((QRPreviewDialogFragment) aLambdaS493S0200000_20.l1).getContext(), "qc_code_page_preview", (User) aLambdaS493S0200000_20.l0, TokenCert.Companion.with("bpea-qr_code_copy_douyin_id"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0XM7.LIZ(((AnonymousClass1160) aLambdaS493S0200000_20.l1).a, "qr_code_page", (User) aLambdaS493S0200000_20.l0, TokenCert.Companion.with("bpea-qr_code_copy_douyin_id"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String uid;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((PrivacyListViewHolder) aLambdaS493S0200000_20.l1).getContext(), "aweme://user/profile/");
        User user = ((C0XKL) aLambdaS493S0200000_20.l0).LIZ;
        String secUid = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        smartRouteBuildRoute.withParam("uid", uid);
        User user2 = ((C0XKL) aLambdaS493S0200000_20.l0).LIZ;
        if (user2 != null) {
            secUid = user2.getSecUid();
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        LinkedHashMap result = (LinkedHashMap) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        CommentEditViewModel commentEditViewModel = (CommentEditViewModel) aLambdaS493S0200000_20.l1;
        List list = (List) aLambdaS493S0200000_20.l0;
        commentEditViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            C828200WUd c828200WUd = (C828200WUd) obj2;
            if (result.containsKey(c828200WUd.f)) {
                c828200WUd.g = (String) result.get(c828200WUd.f);
                arrayList2.add(obj2);
            } else {
                arrayList.add(c828200WUd);
            }
        }
        Pair pair = TuplesKt.to(arrayList2, arrayList);
        List list2 = (List) pair.getFirst();
        pair.getSecond();
        CommentEditViewModel commentEditViewModel2 = (CommentEditViewModel) aLambdaS493S0200000_20.l1;
        ALambdaS545S0200000_20 aLambdaS545S0200000_20 = new ALambdaS545S0200000_20(commentEditViewModel2, (CommentEditViewModel) list2, (List<? extends C828200WUd>) 0);
        commentEditViewModel2.getClass();
        aLambdaS545S0200000_20.invoke();
        MutableLiveData<ArrayList<C828200WUd>> mutableLiveData = commentEditViewModel2.d;
        mutableLiveData.postValue(mutableLiveData.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        Object objLLLLLLLLLL;
        List<InterfaceC844280WxT> listEmptyList;
        Object objLLLLLLLLLL2;
        C847700X7d c847700X7d;
        C847700X7d c847700X7d2;
        ClassroomPageState setState = (ClassroomPageState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        EzListAdapter<Object, InterfaceC844280WxT> adapter = ((ClassroomLessonViewHolder) aLambdaS493S0200000_20.l1).getAdapter();
        Long lA = null;
        if ((adapter instanceof C847700X7d) && (c847700X7d2 = (C847700X7d) adapter) != null) {
            objLLLLLLLLLL = c847700X7d2.LLLLLLLLLL(InterfaceC845230Wz0.class);
        } else {
            objLLLLLLLLLL = null;
        }
        InterfaceC845230Wz0 interfaceC845230Wz0 = (InterfaceC845230Wz0) objLLLLLLLLLL;
        if (interfaceC845230Wz0 == null || (listEmptyList = interfaceC845230Wz0.LLZZLLIL()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        EzListAdapter<Object, InterfaceC844280WxT> adapter2 = ((ClassroomLessonViewHolder) aLambdaS493S0200000_20.l1).getAdapter();
        if ((adapter2 instanceof C847700X7d) && (c847700X7d = (C847700X7d) adapter2) != null) {
            objLLLLLLLLLL2 = c847700X7d.LLLLLLLLLL(InterfaceC845230Wz0.class);
        } else {
            objLLLLLLLLLL2 = null;
        }
        InterfaceC845230Wz0 interfaceC845230Wz02 = (InterfaceC845230Wz0) objLLLLLLLLLL2;
        if (interfaceC845230Wz02 != null) {
            lA = interfaceC845230Wz02.a();
        }
        return setState.copy(setState.course, listEmptyList, setState.currentCategory, setState.categories, setState.currentLesson, new AnchorInfo(lA, StringsKt__StringNumberConversionsKt.toLongOrNull(((LessonState) aLambdaS493S0200000_20.l0).getUniqueId()), 2), setState.orientationType, setState.isTrialMode, setState.epStudentUidStr, setState.isUserBanned);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String strRelease;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TextView textView = (TextView) it;
        UserInfo userInfo = (UserInfo) ((KProperty1) aLambdaS493S0200000_20.l0).get(((LiveLessonComponentBinder) aLambdaS493S0200000_20.l1).LIZ);
        if (userInfo == null || (strRelease = userInfo.getUserName()) == null) {
            strRelease = "";
        }
        if (strRelease.length() > 4) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strRelease.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strRelease = StringBuilderCache.release(sb);
        }
        textView.setText(strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws JSONException {
        Object objCreateFailure;
        JSONObject json = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(json, "$this$json");
        if (((XplayAudienceScreenDetector) aLambdaS493S0200000_20.l1).LJI().LJ()) {
            XplayAudienceScreenDetector xplayAudienceScreenDetector = (XplayAudienceScreenDetector) aLambdaS493S0200000_20.l1;
            Bitmap bitmap = (Bitmap) aLambdaS493S0200000_20.l0;
            xplayAudienceScreenDetector.getClass();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                objCreateFailure = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.scr15.xpl3", "exp4tstr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
            json.put("bitmap", objCreateFailure);
        }
        return json;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        JoinVipImGroupResponse it = (JoinVipImGroupResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ServiceEntrance) aLambdaS493S0200000_20.l0).setSchema(it.getSchema());
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(it.getSchema())) {
            ((CourseServiceViewHolder) aLambdaS493S0200000_20.l1).i2((ServiceEntrance) aLambdaS493S0200000_20.l0);
        } else if (loaderUtil.isNotNullOrEmpty(it.getReason())) {
            DuxToast.showText(((CourseServiceViewHolder) aLambdaS493S0200000_20.l1).getContext(), it.getReason());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        float fLIZ;
        Number number;
        Integer numLJ;
        InterfaceC835660WjZ shapeDrawable = (InterfaceC835660WjZ) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        String backgroundColor = ((DitoToolbarStyle) aLambdaS493S0200000_20.l0).getBackgroundColor();
        if (backgroundColor != null && (numLJ = DitoUIUtils.LJ(DitoUIUtils.INSTANCE, backgroundColor)) != null) {
            shapeDrawable.setSolidColor(numLJ.intValue());
        }
        ((View) aLambdaS493S0200000_20.l1).setPadding(DimensUtilKt.LIZ(12), 0, DimensUtilKt.LIZ(12), 0);
        List<Float> radius = ((DitoToolbarStyle) aLambdaS493S0200000_20.l0).getRadius();
        if (radius != null && (number = (Number) CollectionsKt___CollectionsKt.firstOrNull((List) radius)) != null) {
            fLIZ = DimensUtilKt.LIZ(number);
        } else {
            fLIZ = 0.0f;
        }
        shapeDrawable.setCornerRadius(fLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LIZJ = 2;
        builder.LIZIZ = ((C0X8N) aLambdaS493S0200000_20.l0).LIZIZ;
        builder.LJIIZILJ = false;
        builder.LJIJ = "添加";
        builder.LJIILL = ((DanmakuBlockingWordsListLandscapePanel) aLambdaS493S0200000_20.l1).enterFrom;
        builder.LIZLLL = "可以输入10个字以内的屏蔽词";
        builder.LJIJI = 10;
        builder.LJIIIIZZ = false;
        builder.LJFF = "请先输入屏蔽词";
        builder.LJIJJ = (C0X8N) aLambdaS493S0200000_20.l0;
        builder.LJIL = new ALambdaS596S0200000_20((DanmakuBlockingWordsListLandscapePanel) aLambdaS493S0200000_20.l1, builder, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        FragmentActivity fragmentActivity;
        Bundle bundle;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((LPPBatchDownloadVideoModule) aLambdaS493S0200000_20.l1).LJIL().f9894t;
        if (str != null) {
            Context context = (Context) aLambdaS493S0200000_20.l0;
            LPPBatchDownloadVideoModule lPPBatchDownloadVideoModule = (LPPBatchDownloadVideoModule) aLambdaS493S0200000_20.l1;
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                DialogFragment dialogFragmentCreateProfileTabBatchDownloadFragment = C19512111Fk.LIZIZ.createProfileTabBatchDownloadFragment(str);
                if (dialogFragmentCreateProfileTabBatchDownloadFragment == null || (bundle = dialogFragmentCreateProfileTabBatchDownloadFragment.getArguments()) == null) {
                    bundle = new Bundle();
                }
                bundle.putString("enter_from", lPPBatchDownloadVideoModule.LJIL().b);
                if (dialogFragmentCreateProfileTabBatchDownloadFragment != null) {
                    dialogFragmentCreateProfileTabBatchDownloadFragment.setArguments(bundle);
                }
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                if (dialogFragmentCreateProfileTabBatchDownloadFragment != null) {
                    dialogFragmentCreateProfileTabBatchDownloadFragment.show(supportFragmentManager, "");
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tab_name", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("batch_download_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchDownloadVideoModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchDownloadVideoModule$onCreateViewNormal$1$1", "invoke", "(Landroid/view/View;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        FragmentActivity fragmentActivity;
        Bundle bundle;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((LPPBatchOperationModule) aLambdaS493S0200000_20.l1).LJIL().f9894t;
        if (str != null) {
            Context context = (Context) aLambdaS493S0200000_20.l0;
            LPPBatchOperationModule lPPBatchOperationModule = (LPPBatchOperationModule) aLambdaS493S0200000_20.l1;
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                DialogFragment dialogFragmentCreateProfileTabBatchManageFragment = C19512111Fk.LIZIZ.createProfileTabBatchManageFragment(str);
                if (dialogFragmentCreateProfileTabBatchManageFragment == null || (bundle = dialogFragmentCreateProfileTabBatchManageFragment.getArguments()) == null) {
                    bundle = new Bundle();
                }
                bundle.putString("enter_from", lPPBatchOperationModule.LJIL().b);
                if (dialogFragmentCreateProfileTabBatchManageFragment != null) {
                    dialogFragmentCreateProfileTabBatchManageFragment.setArguments(bundle);
                }
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                if (dialogFragmentCreateProfileTabBatchManageFragment != null) {
                    dialogFragmentCreateProfileTabBatchManageFragment.show(supportFragmentManager, "");
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tab_name", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("batch_management_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchOperationModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPBatchOperationModule$onCreateViewNormal$1$1", "invoke", "(Landroid/view/View;)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        AbstractC844450Wxk c844480Wxn;
        EzPagingEvent.Success.Refresh event = (EzPagingEvent.Success.Refresh) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zIsEmpty = event.getData().isEmpty();
        C844510Wxq c844510Wxq = new C844510Wxq(((AbstractC844520Wxr) aLambdaS493S0200000_20.l0).LIZ, false);
        ClassroomInitialRequestResultViewModel classroomInitialRequestResultViewModelD0 = ((InitRequestPresenter) aLambdaS493S0200000_20.l1).d0();
        if (zIsEmpty) {
            c844480Wxn = new C844460Wxl(c844510Wxq);
        } else {
            c844480Wxn = new C844480Wxn(c844510Wxq);
        }
        classroomInitialRequestResultViewModelD0.gl1(c844480Wxn);
        Collection data = event.getData();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : data) {
            if (obj2 instanceof LessonCategoryState) {
                arrayList.add(obj2);
            }
        }
        ((InitRequestPresenter) aLambdaS493S0200000_20.l1).m0().il1(new ALambdaS904S0100000_20(arrayList, (List<LessonCategoryState>) 62));
        ClassroomPageMonitorEvent.Companion.getPageMonitorEvent(QPresenterKt.getContext((InitRequestPresenter) aLambdaS493S0200000_20.l1)).markCategoryNetEnd();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        DuxTextView duxTextView = new DuxTextView((Context) aLambdaS493S0200000_20.l0, null, 0);
        Context context = (Context) aLambdaS493S0200000_20.l0;
        LPPLLMRecommendModule lPPLLMRecommendModule = (LPPLLMRecommendModule) aLambdaS493S0200000_20.l1;
        duxTextView.setTextSpec(DuxTextView.TextSpec.P2);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80595959"));
        duxTextView.setText(context.getString(R.string.__res_0x7f111afb));
        if (lPPLLMRecommendModule.LJIL().LIZ()) {
            LongPressPanelUtils.LIZ.getClass();
            LongPressPanelUtils.LJIILLIIL(duxTextView, null);
        }
        customTail.addView(duxTextView);
        C1214150hak.LJII(customTail, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText("去设置");
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS493S0200000_20.l0, R.color.__res_0x7f060280));
        IMExtKt.LJIIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxButton);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS33S0200000_20((Activity) aLambdaS493S0200000_20.l0, (C05FW) aLambdaS493S0200000_20.l1, 55));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws Throwable {
        Observable<DeleteFollowingGroupResponse> observableDeleteFollowingGroup;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((FollowGroupDetailActivity) aLambdaS493S0200000_20.l1).c4("delete_group");
        final FollowingGroupDetailViewModel followingGroupDetailViewModelZ3 = ((FollowGroupDetailActivity) aLambdaS493S0200000_20.l1).Z3();
        Long l = followingGroupDetailViewModelZ3.h;
        if (l != null) {
            long jLongValue = l.longValue();
            FollowingGroupApi.LIZ.getClass();
            observableDeleteFollowingGroup = C1489270okU.LIZ().deleteFollowingGroup(jLongValue);
        } else {
            observableDeleteFollowingGroup = null;
        }
        Single.fromObservable(observableDeleteFollowingGroup).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<DeleteFollowingGroupResponse>() { // from class: X.0XL6
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                followingGroupDetailViewModelZ3.f.setValue(new C0XLY(e));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(DeleteFollowingGroupResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                followingGroupDetailViewModelZ3.f.setValue(new C0XLX(new C0XLP(t2, null, false, false, 14)));
            }
        });
        ((DoubleCheckDialog) aLambdaS493S0200000_20.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws JSONException {
        C383960Eul event = (C383960Eul) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        C844630Wy2 c844630Wy2W0 = ((InitRequestPresenter) aLambdaS493S0200000_20.l1).w0();
        if (c844630Wy2W0 != null) {
            c844630Wy2W0.LIZJ(event.LIZIZ);
        }
        ((InitRequestPresenter) aLambdaS493S0200000_20.l1).d0().gl1(new C844470Wxm(new C844510Wxq(((AbstractC844520Wxr) aLambdaS493S0200000_20.l0).LIZ, true)));
        InitRequestPresenter initRequestPresenter = (InitRequestPresenter) aLambdaS493S0200000_20.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category_request_error");
        sb.append(event.LIZIZ.getMessage());
        initRequestPresenter.y0(-3002, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String string;
        CharSequence text;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SmartRouter.buildRoute(((RecentlyUseAppsComponent) aLambdaS493S0200000_20.l1).a.LIZ.requireContext(), ((C830190Wak) aLambdaS493S0200000_20.l0).LIZLLL()).open();
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        C0XD3 c0xd3 = new C0XD3();
        c0xd3.LIZLLL(((RecentlyUseAppsComponent) aLambdaS493S0200000_20.l1).a.LIZJ);
        String strLIZIZ = ((C830190Wak) aLambdaS493S0200000_20.l0).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "null";
        }
        c0xd3.LIZJ = strLIZIZ;
        c0xd3.LJ(((C830190Wak) aLambdaS493S0200000_20.l0).LIZLLL());
        DuxTextView duxTextView = ((RecentlyUseAppsComponent) aLambdaS493S0200000_20.l1).F;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        c0xd3.LIZIZ = string;
        homeSideBarServiceProxy.mobSideBarCellClick(c0xd3.LIZ(), false, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        MetaInfo2 metaInfo2 = (MetaInfo2) obj;
        C2384121IEl albumInfo = metaInfo2.getAlbumInfo();
        if (albumInfo != null) {
            if (metaInfo2.getEpisodePageType() == 2) {
                DuxButton duxButton = ((AlbumCollectPresenter) aLambdaS493S0200000_20.l1).a;
                if (duxButton != null) {
                    ViewExtensionsKt.makeGone(duxButton);
                }
                View view = (View) aLambdaS493S0200000_20.l0;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
            } else {
                DuxButton duxButton2 = ((AlbumCollectPresenter) aLambdaS493S0200000_20.l1).a;
                if (duxButton2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxButton2);
                }
                View view2 = (View) aLambdaS493S0200000_20.l0;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                AlbumCollectPresenter albumCollectPresenter = (AlbumCollectPresenter) aLambdaS493S0200000_20.l1;
                DuxButton duxButton3 = albumCollectPresenter.a;
                if (duxButton3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS16S0200000_2(duxButton3, albumCollectPresenter, 811));
                }
                boolean z = true;
                if (albumInfo.LJIJJLI != 1) {
                    z = false;
                }
                ((AlbumCollectPresenter) aLambdaS493S0200000_20.l1).LLJL(z);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String url;
        String str;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PhotoData photoData = (PhotoData) aLambdaS493S0200000_20.l0;
        if (photoData != null) {
            url = photoData.getUrl();
        } else {
            url = null;
        }
        it.appendParam("uri", url);
        it.appendParam("module_location", "top_collection");
        it.appendParam("pic_length", UIUtils.getScreenHeight(((PoiAlbumFragment) aLambdaS493S0200000_20.l1).getContext()));
        it.appendParam("pic_width", UIUtils.getScreenWidth(((PoiAlbumFragment) aLambdaS493S0200000_20.l1).getContext()));
        C16H1 c16h1 = ((PoiAlbumFragment) aLambdaS493S0200000_20.l1).d;
        if (c16h1 != null && c16h1.h) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        it.appendParam("is_video", str);
        it.appendParam("top_tab_name", C20788216Gf.LIZIZ(((PoiAlbumFragment) aLambdaS493S0200000_20.l1).d));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C10IO) aLambdaS493S0200000_20.l1).getClass();
        C10IO.LJLI("edit_remarks");
        C10IO c10io = (C10IO) aLambdaS493S0200000_20.l1;
        User user = c10io.f;
        if (user != null && c10io.LJJIJIIJI() != null) {
            RemarkEditDialogConfig.Builder builder = new RemarkEditDialogConfig.Builder();
            builder.LIZ = user;
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = builder.LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            c854750XYg.LIZ = "others_homepage";
            C19348710g6 c19348710g6LJJJJLL = c10io.LJJJJLL();
            if (c19348710g6LJJJJLL != null) {
                str = c19348710g6LJJJJLL.LJIJ;
            } else {
                str = null;
            }
            c854750XYg.LIZIZ = str;
            c854750XYg.LIZJ = "name_panel";
            RelationService.INSTANCE.socialProfileService().LIZIZ(remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
        ((Function0) aLambdaS493S0200000_20.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C0XZ2 c0xz2 = (C0XZ2) obj;
        if (c0xz2.LIZ > 0) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LJIILIIL((FragmentActivity) aLambdaS493S0200000_20.l0, ((MoleBackBtn) aLambdaS493S0200000_20.l1).LJII())) {
                MoleBackBtn moleBackBtn = (MoleBackBtn) aLambdaS493S0200000_20.l1;
                if (c0xz2.LIZ < c0xz2.LIZIZ) {
                    moleBackBtn.getClass();
                    boolean zLJJ = iPadMultiScreenDelegate.LJJ(moleBackBtn.LIZJ());
                    moleBackBtn.h = zLJJ;
                    if (moleBackBtn.a && !zLJJ) {
                        moleBackBtn.LJFF().onResume();
                    }
                } else {
                    moleBackBtn.h = true;
                    if (!moleBackBtn.a) {
                        moleBackBtn.LJFF().onResume();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C0XZ2 c0xz2 = (C0XZ2) obj;
        if (c0xz2.LIZ > 0) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LJIILIIL((FragmentActivity) aLambdaS493S0200000_20.l0, ((MoleCloseBtn) aLambdaS493S0200000_20.l1).LJII())) {
                MoleCloseBtn moleCloseBtn = (MoleCloseBtn) aLambdaS493S0200000_20.l1;
                if (c0xz2.LIZ < c0xz2.LIZIZ) {
                    moleCloseBtn.getClass();
                    boolean z = !iPadMultiScreenDelegate.LJJ(moleCloseBtn.LIZJ());
                    moleCloseBtn.h = z;
                    if (!moleCloseBtn.a && z) {
                        moleCloseBtn.LJFF().onResume();
                    }
                } else {
                    moleCloseBtn.h = false;
                    if (moleCloseBtn.a) {
                        moleCloseBtn.LJFF().onResume();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        int i;
        C0XKN c0xkn;
        C0XKK c0xkk;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LifecycleOwner lifecycleOwner = ((PrivacyListViewHolder) aLambdaS493S0200000_20.l1).getAdapter().c;
        if ((lifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) lifecycleOwner) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            C0XKL c0xkl = (C0XKL) aLambdaS493S0200000_20.l0;
            PrivacyListViewHolder privacyListViewHolder = (PrivacyListViewHolder) aLambdaS493S0200000_20.l1;
            C0XKS c0xks = PrivacyUserPermissionDialogFragment.Companion;
            User user = c0xkl.LIZ;
            EzListAdapter<Object, C0XKL> adapter = privacyListViewHolder.getAdapter();
            if ((adapter instanceof C0XKN) && (c0xkn = (C0XKN) adapter) != null && (c0xkk = c0xkn.f2437m) != null) {
                i = c0xkk.d;
            } else {
                i = 0;
            }
            PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragmentLIZ = C0XKS.LIZ(c0xks, user, i, "privacy_setting");
            if (privacyUserPermissionDialogFragmentLIZ != null) {
                privacyUserPermissionDialogFragmentLIZ.show(supportFragmentManager, "privacy_user_permission_dialog");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        C023B c023b = (C023B) obj;
        ((BaseListCellComponentProxy) aLambdaS493S0200000_20.l1).LJIIIIZZ = c023b;
        if (TextUtils.isEmpty(c023b.LIZ())) {
            ((BaseListCellComponentProxy) aLambdaS493S0200000_20.l1).LJIJJ("sidebar_dot");
        } else {
            Keva kevaAl1 = ((HomeSideBarDataViewModel) aLambdaS493S0200000_20.l0).al1();
            BaseListCellComponentProxy baseListCellComponentProxy = (BaseListCellComponentProxy) aLambdaS493S0200000_20.l1;
            baseListCellComponentProxy.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inner_dot_");
            sb.append(baseListCellComponentProxy.LIZIZ.LIZJ);
            boolean z = !Intrinsics.areEqual(kevaAl1.getString(StringBuilderCache.release(sb), ""), c023b.LIZ());
            if (z) {
                ((BaseListCellComponentProxy) aLambdaS493S0200000_20.l1).LJJI("sidebar_dot");
            } else {
                ((BaseListCellComponentProxy) aLambdaS493S0200000_20.l1).LJIJJ("sidebar_dot");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can show sidebar redDot:");
            sb2.append(z);
            ALog.i("BaseListCellComponent", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String string;
        CharSequence text;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RecommendGameComponent recommendGameComponent = (RecommendGameComponent) aLambdaS493S0200000_20.l1;
        recommendGameComponent.H = true;
        SmartRouter.buildRoute(recommendGameComponent.a.LIZ.requireContext(), ((C830200Wal) aLambdaS493S0200000_20.l0).LIZLLL()).open();
        C0XD3 c0xd3 = new C0XD3();
        String strLIZIZ = ((C830200Wal) aLambdaS493S0200000_20.l0).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "null";
        }
        c0xd3.LIZJ = strLIZIZ;
        c0xd3.LJ(((C830200Wal) aLambdaS493S0200000_20.l0).LIZLLL());
        c0xd3.LIZLLL(((RecommendGameComponent) aLambdaS493S0200000_20.l1).a.LIZJ);
        DuxTextView duxTextView = ((RecommendGameComponent) aLambdaS493S0200000_20.l1).C;
        if (duxTextView == null || (text = duxTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        c0xd3.LIZIZ = string;
        SideBarMobHelper.LJIILLIIL(c0xd3.LIZ(), false, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws JSONException {
        C383960Eul event = (C383960Eul) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        C844630Wy2 c844630Wy2W0 = ((InitRequestPresenter) aLambdaS493S0200000_20.l1).w0();
        if (c844630Wy2W0 != null) {
            c844630Wy2W0.LIZJ(event.LIZIZ);
        }
        ((InitRequestPresenter) aLambdaS493S0200000_20.l1).d0().gl1(new C844470Wxm(new C844500Wxp(((AbstractC844520Wxr) aLambdaS493S0200000_20.l0).LIZ, true, ((InitRequestPresenter) aLambdaS493S0200000_20.l1).m0().hl1().getCurrentAnchorInfo())));
        InitRequestPresenter initRequestPresenter = (InitRequestPresenter) aLambdaS493S0200000_20.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lesson_request_error");
        sb.append(event.LIZIZ.getMessage());
        initRequestPresenter.y0(-3003, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$93(kotlin.jvm.internal.ALambdaS493S0200000_20 r4, java.lang.Object r5) {
        /*
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            r3 = 0
            if (r0 == 0) goto L4e
            java.lang.Object r2 = r4.l1
            X.0X1n r2 = (X.C846240X1n) r2
            com.airbnb.lottie.LottieAnimationView r0 = r2.LIZ
            if (r0 == 0) goto L4c
            boolean r1 = r0.isAnimating()
            r0 = 1
            if (r1 != r0) goto L4c
        L18:
            r1 = 0
            if (r0 == 0) goto L25
            com.airbnb.lottie.LottieAnimationView r0 = r2.LIZ
            r0.cancelAnimation()
            com.airbnb.lottie.LottieAnimationView r0 = r2.LIZ
            r0.setProgress(r1)
        L25:
            java.lang.Object r0 = r4.l1
            X.0X1n r0 = (X.C846240X1n) r0
            com.airbnb.lottie.LottieAnimationView r0 = r0.LIZ
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r3)
            java.lang.Object r0 = r4.l1
            X.0X1n r0 = (X.C846240X1n) r0
            com.airbnb.lottie.LottieAnimationView r0 = r0.LIZ
            r0.setProgress(r1)
            java.lang.Object r0 = r4.l1
            X.0X1n r0 = (X.C846240X1n) r0
            com.airbnb.lottie.LottieAnimationView r0 = r0.LIZ
            r0.setRepeatCount(r3)
            java.lang.Object r0 = r4.l1
            X.0X1n r0 = (X.C846240X1n) r0
            com.airbnb.lottie.LottieAnimationView r0 = r0.LIZ
            r0.playAnimation()
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            r0 = 0
            goto L18
        L4e:
            java.lang.Object r1 = r4.l0
            android.animation.Animator$AnimatorListener r1 = (android.animation.Animator.AnimatorListener) r1
            if (r1 == 0) goto L49
            int[] r0 = new int[r3]
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r0)
            r1.onAnimationCancel(r0)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS493S0200000_20.invoke$93(kotlin.jvm.internal.ALambdaS493S0200000_20, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        ViewGroup.MarginLayoutParams it = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C842180Wu5.LJIIIZ((BottomBarPresenter) aLambdaS493S0200000_20.l1, (Integer) aLambdaS493S0200000_20.l0)) {
            if (PadUtils.LIZJ()) {
                f = 16;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 40;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            it.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            if (PadUtils.LIZJ()) {
                f2 = 16;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f2 = 40;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            it.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
        } else {
            float f3 = 6;
            it.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            it.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        long currentPosition;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        DanmakuControlStruct danmakuControlStruct;
        String str;
        C0X9C builder = (C0X9C) obj;
        Intrinsics.checkNotNullParameter(builder, "$this$builder");
        builder.LJIILL = ((C0XAI) aLambdaS493S0200000_20.l1).getEventType();
        ((C0XAI) aLambdaS493S0200000_20.l1).getPageType();
        final C095Q c095q = (C095Q) aLambdaS493S0200000_20.l0;
        builder.LJIILIIL = new DanEntStyle3Presenter$onBind$2$inputFragment$1$1(new MutablePropertyReference0Impl(c095q) { // from class: com.ss.android.ugc.aweme.feed.danmaku.presenter.DanEntStyle3Presenter$onBind$2$inputFragment$1$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((C095Q) this.receiver).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj2) {
                C095Q c095q2 = (C095Q) this.receiver;
                String str2 = (String) obj2;
                c095q2.getClass();
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c095q2.LIZIZ = str2;
            }
        });
        builder.LIZIZ = ((C095Q) aLambdaS493S0200000_20.l0).LIZIZ;
        Aweme aweme = builder.LIZ;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.isPostDenied) {
            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
            if (danmakuControlStruct2 == null || (str = danmakuControlStruct2.postDeniedReason) == null) {
                str = "当前视频禁止发送弹幕";
            }
            builder.LIZ(str, str);
        } else {
            ISimPlayer iSimPlayerLLIIJLIL = ((C0XAI) aLambdaS493S0200000_20.l1).LLIIJLIL();
            if (iSimPlayerLLIIJLIL != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            builder.LIZIZ(iDanmakuServiceLIZ.K(currentPosition, builder.LIZ));
        }
        builder.LJIJJLI = ((C0XAI) aLambdaS493S0200000_20.l1).getMobExtra();
        builder.LJIIJJI = new ALambdaS835S0100000_4((C0XAI) aLambdaS493S0200000_20.l1, 201);
        builder.LJIIL = new ALambdaS835S0100000_4((C0XAI) aLambdaS493S0200000_20.l1, 202);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = it.getTag();
        if (Intrinsics.areEqual(tag, "modify_group_name")) {
            ((FollowGroupDetailActivity) aLambdaS493S0200000_20.l1).a4("edit_name");
            C1302604wX c1302604wX = C1302604wX.LIZ;
            FollowGroupDetailActivity followGroupDetailActivity = (FollowGroupDetailActivity) aLambdaS493S0200000_20.l1;
            String str = followGroupDetailActivity.e;
            ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(followGroupDetailActivity, 173);
            c1302604wX.getClass();
            C1302604wX.LIZ(followGroupDetailActivity, str, "", 1, aLambdaS904S0100000_20);
        } else if (Intrinsics.areEqual(tag, "delete_group")) {
            ((FollowGroupDetailActivity) aLambdaS493S0200000_20.l1).a4("delete_group");
            FollowGroupDetailActivity followGroupDetailActivity2 = (FollowGroupDetailActivity) aLambdaS493S0200000_20.l1;
            followGroupDetailActivity2.getClass();
            ArrayList arrayList = new ArrayList();
            arrayList.add(C832270We6.LIZ(new ALambdaS904S0100000_20(followGroupDetailActivity2, 170)));
            DoubleCheckDialog doubleCheckDialog = new DoubleCheckDialog(followGroupDetailActivity2);
            doubleCheckDialog.bindView(followGroupDetailActivity2.getResources().getString(R.string.__res_0x7f116ef9), arrayList, new ALambdaS493S0200000_20(followGroupDetailActivity2, doubleCheckDialog, 54));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleCheckDialog);
        }
        ((DoubleCheckDialog) aLambdaS493S0200000_20.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        List mutableList;
        QueryFollowingGroupUserListResponse queryFollowingGroupUserListResponse = (QueryFollowingGroupUserListResponse) obj;
        if (queryFollowingGroupUserListResponse.getStatusCode() == 0) {
            C851100XKf c851100XKfVV = ((FollowingCustomGroupFragment) aLambdaS493S0200000_20.l1).vV();
            C0XL1 c0xl1 = (C0XL1) aLambdaS493S0200000_20.l0;
            List<T> list = c851100XKfVV.mItems;
            Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (((FollowGroup) it.next()).getGroupId() == c0xl1.LIZIZ) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            List<T> list2 = c851100XKfVV.mItems;
            long groupId = ((FollowGroup) list2.get(i)).getGroupId();
            String name = ((FollowGroup) c851100XKfVV.mItems.get(i)).getName();
            String desc = ((FollowGroup) c851100XKfVV.mItems.get(i)).getDesc();
            int total = queryFollowingGroupUserListResponse.getTotal();
            if (queryFollowingGroupUserListResponse.getUserList() == null) {
                mutableList = new ArrayList();
            } else {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) queryFollowingGroupUserListResponse.getUserList());
            }
            list2.set(i, new FollowGroup(groupId, name, desc, total, mutableList));
            c851100XKfVV.notifyItemChanged(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        int iIntValue;
        String textInput = (String) obj;
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        Integer source = ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getSource();
        String str = "wenda_detail";
        if (source != null) {
            iIntValue = source.intValue();
        } else {
            iIntValue = !Intrinsics.areEqual(((QuestionAskDialog) aLambdaS493S0200000_20.l1).getEnterFrom(), "wenda_detail") ? 1 : 0;
        }
        QaUserInfo qaUserInfo = new QaUserInfo();
        qaUserInfo.uid = AccountProxyService.userService().getCurUserId();
        qaUserInfo.authorNickname = AccountProxyService.userService().getCurUser().getNickname();
        qaUserInfo.authorAvatar = AccountProxyService.userService().getCurUser().getAvatarThumb();
        QaUserInfo qaUserInfo2 = new QaUserInfo();
        qaUserInfo2.uid = String.valueOf(((QuestionAskDialog) aLambdaS493S0200000_20.l1).getAskedUserId());
        String enterFrom = ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getEnterFrom();
        if (!Intrinsics.areEqual(enterFrom, "wenda_detail")) {
            if (!Intrinsics.areEqual(enterFrom, "wenda_page_personal") && !Intrinsics.areEqual(enterFrom, "wenda_page_others")) {
                str = "";
            } else {
                str = "wenda_page";
            }
        }
        QuestionInfoModel questionInfoModel = new QuestionInfoModel("", textInput, 1, iIntValue, false, qaUserInfo, qaUserInfo2, null, -1L, 0, null, str, ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getPreviousPage());
        Context context = ((C841060WsH) aLambdaS493S0200000_20.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        QuestionAnswerUtil.LIZIZ(context, questionInfoModel, ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getEnterFrom(), ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getAwemeId());
        ((QuestionAskDialog) aLambdaS493S0200000_20.l1).hasJumpRecord = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r6 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$62(kotlin.jvm.internal.ALambdaS493S0200000_20 r8, java.lang.Object r9) {
        /*
            java.util.List r9 = (java.util.List) r9
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L1d
            java.lang.String r2 = "empty user list"
            java.lang.String r0 = "EnterFreqVisitedUnreadFeed"
            com.ss.android.agilelogger.ALog.e(r0, r2)
            java.lang.Object r0 = r8.l0
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r0 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) r0
            r1 = -3
            r3 = 0
            r4 = 4
            r5 = r3
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r0, r1, r2, r3, r4, r5)
        L1a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            java.lang.Object r3 = r8.l1
            X.023D r3 = (X.C023D) r3
            java.util.Iterator r2 = r9.iterator()
            r4 = 0
            r6 = 0
        L2a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = r3.getInitialUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lce
            if (r6 >= 0) goto L47
        L46:
            r6 = 0
        L47:
            java.lang.Object r0 = r9.get(r6)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r5 = r0.getUid()
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter$Companion r2 = com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter.Companion
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            java.lang.String r0 = "getValidTopActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter r3 = r2.buildRoute(r1)
            java.lang.Class<com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension> r7 = com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedDataExtension.class
            X.0EiG r2 = new X.0EiG
            java.lang.Object r0 = r8.l1
            X.023D r0 = (X.C023D) r0
            java.lang.String r1 = r0.getNextCursor()
            java.lang.Object r0 = r8.l1
            X.023D r0 = (X.C023D) r0
            java.lang.Boolean r0 = r0.getHasMoreUser()
            if (r0 == 0) goto Lcc
            boolean r0 = r0.booleanValue()
        L7a:
            r2.<init>(r1, r0, r9)
            r3.dataExtension(r7, r2)
            java.lang.Class<com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadUIExtension> r0 = com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadUIExtension.class
            r3.uiExtension(r0)
            java.lang.Class<com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadFeedComponentExtension> r0 = com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedUnreadFeedComponentExtension.class
            r3.componentExtension(r0)
            com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedFeedParam r2 = new com.ss.android.ugc.aweme.sidebar.component.recentlyuser.detailfeed.HPFreqVisitedFeedParam
            r2.<init>()
            java.lang.Object r1 = r8.l1
            X.023D r1 = (X.C023D) r1
            java.lang.String r0 = "homepage_frequent"
            r2.setEnterFrom(r0)
            r2.setInitialIndex(r6)
            r2.setUid(r5)
            java.lang.String r0 = r1.getSource()
            r2.setSource(r0)
            java.lang.String r0 = r1.getTitle()
            if (r0 != 0) goto Lad
            java.lang.String r0 = ""
        Lad:
            r2.setTitle(r0)
            r2.setFetchUserRecentVideo(r4)
            r3.feedParam(r2)
            r3.open()
            java.lang.Object r3 = r8.l0
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r3 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) r3
            java.lang.Class<X.023E> r0 = X.C023E.class
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r2 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r2 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r2
            r1 = 2
            r0 = 0
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r3, r2, r0, r1, r0)
            goto L1a
        Lcc:
            r0 = 0
            goto L7a
        Lce:
            int r6 = r6 + 1
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS493S0200000_20.invoke$62(kotlin.jvm.internal.ALambdaS493S0200000_20, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws JSONException {
        boolean z;
        String uniqueId;
        FeedSchoolResponse response = (FeedSchoolResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---school--->>> msg = ");
        sb.append("onResultSuccess");
        System.out.println((Object) StringBuilderCache.release(sb));
        SchoolAwemeModel schoolAwemeModel = (SchoolAwemeModel) aLambdaS493S0200000_20.l1;
        boolean z2 = false;
        schoolAwemeModel.getClass();
        if (response.getHasMore() == 1) {
            z = true;
        } else {
            z = false;
        }
        schoolAwemeModel.a = z;
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = response;
        schoolAwemeModel.handleMsg(messageObtain);
        C859430Xgo c859430Xgo = (C859430Xgo) aLambdaS493S0200000_20.l0;
        if (c859430Xgo.LIZJ == PullType.REFRESH) {
            EventBusWrapper.post(new C0CV1(c859430Xgo.LIZ));
        }
        if (response.getCursor() == 0 && response.LJJLIIIJLLLLLLLZ() == null) {
            z2 = true;
        }
        ((SchoolAwemeModel) aLambdaS493S0200000_20.l1).getClass();
        JSONObject jSONObject = new JSONObject();
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uniqueId = curUser.getUniqueId()) == null) {
            uniqueId = "";
        }
        try {
            jSONObject.put("log_pb", C1972707hK.LIZ.LJI(uniqueId));
            jSONObject.put("is_empty", z2);
            jSONObject.put("enterFrom", "group");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.mo.sch24", "rapmag", "java/lang/Exception", ProfileManager.VERSION);
        }
        ApmAgent.monitorEvent("fetch_school_feed_list", jSONObject, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            List<String> list = (List) aLambdaS493S0200000_20.l0;
            HomeSideBarDataViewModel homeSideBarDataViewModel = (HomeSideBarDataViewModel) aLambdaS493S0200000_20.l1;
            for (String str : list) {
                JSONObject jSONObjectOptJSONObject = it.optJSONObject(str);
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                HomeSideBarServiceProxy.INSTANCE.setDynamicDataByBizId(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (((LinkedHashMap) homeSideBarDataViewModel.a).get(str) == null) {
                    homeSideBarDataViewModel.a.put(str, new MutableLiveData<>());
                }
                MutableLiveData mutableLiveData = (MutableLiveData) ((LinkedHashMap) homeSideBarDataViewModel.a).get(str);
                if (mutableLiveData != null) {
                    mutableLiveData.postValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
            C0XOL.LIZIZ.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.HomeSideBarDataViewModel$fetchSideBarDynamicData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C0XJ5.LIZLLL.LJII(e, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("businessIds", (List) aLambdaS493S0200000_20.l0)), false);
            C0XJ1 c0xj1 = C0XJ1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchSideBarDynamicData onSuccess e:");
            sb.append(e);
            String msg = StringBuilderCache.release(sb);
            c0xj1.getClass();
            Intrinsics.checkNotNullParameter(msg, "msg");
            c0xj1.LIZ.LIZ("HomeSideBarDataViewModel", msg);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, X.0XF7, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String strLIZJ;
        ?? r10 = (C0XF7) obj;
        C827060WPt c827060WPt = (C827060WPt) aLambdaS493S0200000_20.l0;
        if (c827060WPt == null) {
            BaseListCellComponentProxy baseListCellComponentProxy = (BaseListCellComponentProxy) aLambdaS493S0200000_20.l1;
            baseListCellComponentProxy.LJIIIZ = r10;
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd = baseListCellComponentProxy.LJII;
            if (interfaceC828980WXd != 0) {
                Intrinsics.checkNotNull(r10);
                interfaceC828980WXd.updateData(r10);
            }
        } else {
            c827060WPt.LJFF = r10;
            InterfaceC828980WXd<T> interfaceC828980WXd2 = c827060WPt.LJ;
            if (interfaceC828980WXd2 != 0) {
                Intrinsics.checkNotNull(r10);
                interfaceC828980WXd2.updateData(r10);
            }
        }
        BaseListCellComponentProxy baseListCellComponentProxy2 = (BaseListCellComponentProxy) aLambdaS493S0200000_20.l1;
        if (baseListCellComponentProxy2.LJIL) {
            C0XFA c0xfaLJ = r10.LJ();
            if (c0xfaLJ != null) {
                Keva keva = C838810Woe.LIZ;
                if (!C838810Woe.LIZ(c0xfaLJ.LIZLLL(), baseListCellComponentProxy2.LIZIZ.LIZJ)) {
                    long serverTime = HomeSideBarServiceProxy.INSTANCE.getServerTime();
                    if (serverTime > 0 && serverTime >= c0xfaLJ.LIZJ() && serverTime <= c0xfaLJ.LIZ()) {
                        ((BaseListCellComponentProxy) aLambdaS493S0200000_20.l1).LJJI("render_dot");
                    }
                }
            }
            BaseListCellComponentProxy baseListCellComponentProxy3 = (BaseListCellComponentProxy) aLambdaS493S0200000_20.l1;
            C0XFH c0xfhLJFF = r10.LJFF();
            baseListCellComponentProxy3.getClass();
            if (c0xfhLJFF != null) {
                Keva keva2 = C838810Woe.LIZ;
                if (!C838810Woe.LIZJ(c0xfhLJFF.LIZLLL(), baseListCellComponentProxy3.LIZIZ.LIZJ)) {
                    long serverTime2 = HomeSideBarServiceProxy.INSTANCE.getServerTime();
                    if (serverTime2 > 0 && serverTime2 >= c0xfhLJFF.LIZIZ() && serverTime2 <= c0xfhLJFF.LIZ()) {
                        BaseListCellComponentProxy baseListCellComponentProxy4 = (BaseListCellComponentProxy) aLambdaS493S0200000_20.l1;
                        C0XFH c0xfhLJFF2 = r10.LJFF();
                        if (c0xfhLJFF2 != null) {
                            strLIZJ = c0xfhLJFF2.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                        baseListCellComponentProxy4.updateSubTitle(strLIZJ);
                    }
                }
            }
            ((BaseListCellComponentProxy) aLambdaS493S0200000_20.l1).LJIL = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        String aid;
        String authorUid;
        List<Long> mutableList;
        if (((Boolean) obj).booleanValue()) {
            Keva keva = DanmakuRemoteGuideUtil.LIZ;
            C0XAI model = (C0XAI) aLambdaS493S0200000_20.l1;
            String strLIZLLL = ((C0X8C) aLambdaS493S0200000_20.l0).LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            Intrinsics.checkNotNullParameter(model, "model");
            GuideShowLimits.Scene sceneLIZ = C0XAJ.LIZ(model);
            C0X8G c0x8g = DanmakuRemoteGuideUtil.LIZLLL.get(strLIZLLL);
            String requestId = null;
            if (c0x8g != null && c0x8g.LIZ.LJ().LJ(sceneLIZ)) {
                c0x8g.LIZLLL = true;
            }
            C0X89 c0x89 = DanmakuRemoteGuideUtil.LJ.get(strLIZLLL);
            if (c0x89 != null && c0x89.LIZ.LJ().LJ(sceneLIZ) && c0x89.LIZ.LIZJ().LIZJ() > 0) {
                c0x89.LIZIZ.LIZ();
                if (c0x89.LIZ.LIZJ().LJII() > 0 && c0x89.LIZIZ.LIZIZ()) {
                    C0X89.LIZLLL.storeLong(c0x89.LIZJ, System.currentTimeMillis());
                }
            }
            C0X8I c0x8i = DanmakuRemoteGuideUtil.LJI.get(strLIZLLL);
            if (c0x8i != null && c0x8i.LIZ.LJ().LJ(sceneLIZ)) {
                List<Long> list = c0x8i.LIZJ;
                if (list == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c0x8i.LIZ());
                }
                mutableList.add(Long.valueOf(System.currentTimeMillis()));
                while (mutableList.size() > c0x8i.LIZ.LIZJ().LIZLLL()) {
                    mutableList.remove(0);
                }
                c0x8i.LIZJ = mutableList;
                Keva keva2 = C0X8I.LIZLLL;
                String str = c0x8i.LIZIZ;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(mutableList.size() * 8);
                Iterator<T> it = mutableList.iterator();
                while (it.hasNext()) {
                    byteBufferAllocate.putLong(((Number) it.next()).longValue());
                }
                byte[] bArrArray = byteBufferAllocate.array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                keva2.storeBytes(str, bArrArray);
            }
            String eventType = model.getEventType();
            Aweme aweme = model.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme aweme2 = model.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            boolean zIsLandScape = model.isLandScape();
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            Aweme aweme3 = model.getAweme();
            if (aweme3 != null) {
                requestId = aweme3.getRequestId();
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_show_danmaku", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", eventType), TuplesKt.to("group_id", aid), TuplesKt.to("author_id", authorUid), TuplesKt.to("log_pb", c882420Ycn.LIZIZ(requestId)), TuplesKt.to("is_landscape_status", TrackUtils.LJIIZILJ(zIsLandScape)), TuplesKt.to("user_id", AccountProxyService.userService().getCurUserId())), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportGuideDanmakuShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) throws Resources.NotFoundException {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final LPPSubtitleModule lPPSubtitleModule = (LPPSubtitleModule) aLambdaS493S0200000_20.l1;
        final Context context = (Context) aLambdaS493S0200000_20.l0;
        lPPSubtitleModule.getClass();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0948, (ViewGroup) null);
        boolean zLIZ = C23646098f.LIZ();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = C23646098f.LIZIZ();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        final LongPressPanelCommonItemView longPressPanelCommonItemViewLIZIZ = C841600Wt9.LIZIZ(context, lPPSubtitleModule.LJIL());
        int i = 0;
        longPressPanelCommonItemViewLIZIZ.T1(R.drawable.__res_0x7f082f32, false);
        longPressPanelCommonItemViewLIZIZ.d2(R.string.__res_0x7f111afe);
        longPressPanelCommonItemViewLIZIZ.P1(new ALambdaS98S0400000_20(context, (Context) objectRef, (Ref.ObjectRef<DuxTextView>) intRef, (Ref.IntRef) lPPSubtitleModule, (LPPSubtitleModule) 1));
        C1214150hak.LJII(longPressPanelCommonItemViewLIZIZ.Q1(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemViewLIZIZ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.subtitle.LPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(LPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2 lPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2, View view) throws Resources.NotFoundException {
                String simpleName;
                Collection collectionValues;
                final LPPSubtitleModule lPPSubtitleModule2 = lPPSubtitleModule;
                Context context2 = context;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element;
                final ALambdaS243S0300000_20 aLambdaS243S0300000_20 = new ALambdaS243S0300000_20(intRef2, (Ref.IntRef) lPPSubtitleModule2, (LPPSubtitleModule) objectRef, (Ref.ObjectRef<DuxTextView>) 12);
                lPPSubtitleModule2.getClass();
                Map map = (Map) SubtitleAndTranslationExp.LIZLLL.getValue();
                if (map != null && (collectionValues = map.values()) != null) {
                    final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
                    int i3 = 0;
                    int i4 = 0;
                    for (Object obj2 : collectionValues) {
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C840670Wre c840670Wre = (C840670Wre) obj2;
                        if (c840670Wre.LIZIZ() == i2) {
                            i4 = i3;
                        }
                        DuxSelectionPanelView.SelectionItemData selectionItemData = new DuxSelectionPanelView.SelectionItemData(null, c840670Wre.LIZLLL, null, 13);
                        String str = c840670Wre.LIZJ;
                        if (str == null) {
                            str = "";
                        }
                        arrayList.add(new C840660Wrd(selectionItemData, str, c840670Wre.LIZIZ()));
                        i3 = i5;
                    }
                    LongPressPanelUtils.LIZ.getClass();
                    int iLJIIIIZZ = LongPressPanelUtils.LJIIIIZZ(0.6f, context2);
                    View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d0947, (ViewGroup) null);
                    DuxSingleSelectionPanelView duxSingleSelectionPanelView = new DuxSingleSelectionPanelView(lPPSubtitleModule2.LJIJ().LIZIZ()) { // from class: X.08Jz
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0, 52, context, null, Boolean.TRUE, false, false);
                            Intrinsics.checkNotNullParameter(context, "context");
                        }

                        @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sub9.LPPTranslationSelectionPanelView", "com_ss_android_ugc_aweme_feed_subtitle_LPPTranslationSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    };
                    duxSingleSelectionPanelView.showDividers(true);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id.bx0);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    ViewGroup rootView = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    Intrinsics.checkNotNullParameter(rootView, "rootView");
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C840660Wrd) it2.next()).LIZ);
                    }
                    duxSingleSelectionPanelView.setItems(arrayList2);
                    int i6 = 0;
                    for (Object obj3 : duxSingleSelectionPanelView.getItemViews()) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view2 = (View) obj3;
                        if (TextUtils.isEmpty(((C840660Wrd) arrayList.get(i6)).LIZIZ)) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.container), R.id.tv_text);
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            float f = 10;
                            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
                        } else {
                            Context context3 = duxSingleSelectionPanelView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            DuxTextView duxTextView = new DuxTextView(context3, null, 0);
                            duxTextView.setText(((C840660Wrd) arrayList.get(i6)).LIZIZ);
                            duxTextView.setTextSpec(DuxTextView.TextSpec.P2);
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxSingleSelectionPanelView.getContext().getResources(), R.color.TextReverse3));
                            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.container);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_text);
                            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                            layoutParams2.topToBottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getId();
                            layoutParams2.bottomToBottom = 0;
                            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                            layoutParams4.bottomToBottom = -1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams4);
                            viewGroup.addView(duxTextView, layoutParams2);
                        }
                        ViewExtensionsKt.LJIIIZ(view2);
                        rootView.addView(view2);
                        i6 = i7;
                    }
                    duxSingleSelectionPanelView.setScrollViewHeight(-2);
                    duxSingleSelectionPanelView.select(i4);
                    duxSingleSelectionPanelView.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: com.ss.android.ugc.aweme.feed.subtitle.LPPSubtitleModule$showTranslationSelectionPanel$1$1
                        @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
                        public final void onItemSelected(DuxSelectionPanelItemView view3, int i8) throws Resources.NotFoundException {
                            Intrinsics.checkNotNullParameter(view3, "view");
                            DuxBasicPanel duxBasicPanel = lPPSubtitleModule2.h;
                            if (duxBasicPanel != null) {
                                duxBasicPanel.dismiss();
                            }
                            int iLIZIZ = C23646098f.LIZIZ();
                            int i9 = arrayList.get(i8).LIZJ;
                            if (iLIZIZ != i9) {
                                C23646098f.LIZ.storeInt("key_translation", i9);
                                C21629519e6.LIZ = i9;
                                ((C840690Wrg) lPPSubtitleModule2.i.getValue()).b.setValue(Integer.valueOf(i9));
                                aLambdaS243S0300000_20.invoke(Integer.valueOf(i9));
                                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                FragmentActivity fragmentActivityLIZIZ = lPPSubtitleModule2.LJIJ().LIZIZ();
                                String string = lPPSubtitleModule2.LJIJ().LIZIZ().getResources().getString(R.string.__res_0x7f111c4d);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                PopupToast popupToastLIZLLL = duxToastV2.LIZLLL(fragmentActivityLIZIZ, string, true, AFLambdaS378S0000000_20.get$arr$(133));
                                if (popupToastLIZLLL != null) {
                                    popupToastLIZLLL.makeShow(3000, 48);
                                }
                            }
                        }
                    });
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context2, null, null, false, false, 30, null);
                    String string = context2.getResources().getString(R.string.__res_0x7f111afe);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, string, null, Boolean.TRUE, 2, null);
                    ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(lPPSubtitleModule2, 2131);
                    ViewExtensionsKt.LJIIIIZZ(basicPanelDefaultHeader.LJIIIZ);
                    basicPanelDefaultHeader.LJIIIIZZ.setGravity(17);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(basicPanelDefaultHeader.LJIIIZ, aCListenerS40S0100000_2);
                    basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(lPPSubtitleModule2, 2132));
                    builder.header(basicPanelDefaultHeader);
                    Intrinsics.checkNotNull(viewInflate2);
                    builder.content(viewInflate2);
                    builder.maxPanelHeight(iLJIIIIZZ, true);
                    builder.useToneBg(true);
                    DuxBasicPanel duxBasicPanelBuild = builder.build();
                    lPPSubtitleModule2.h = duxBasicPanelBuild;
                    if (duxBasicPanelBuild != null) {
                        duxBasicPanelBuild.show(lPPSubtitleModule2.LJIJ().LIZIZ().getSupportFragmentManager(), "translation_switch_panel");
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(lPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sub9.LPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2", "com_ss_android_ugc_aweme_feed_subtitle_LPPSubtitleModule$showSubtitleSwitchPanel$contentView$1$translationView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZIZ2 = C841600Wt9.LIZIZ(context, lPPSubtitleModule.LJIL());
        Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f082f1f);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        longPressPanelCommonItemViewLIZIZ2.V1(drawable, false);
        longPressPanelCommonItemViewLIZIZ2.d2(R.string.__res_0x7f111afc);
        longPressPanelCommonItemViewLIZIZ2.a2(zLIZ, new CompoundButton.OnCheckedChangeListener() { // from class: X.0Wrf
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2;
                LongPressPanelCommonItemView longPressPanelCommonItemView = longPressPanelCommonItemViewLIZIZ;
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                longPressPanelCommonItemView.setVisibility(i2);
                C23646098f.LIZ.storeBoolean("key_subtitle", z);
                ((C840690Wrg) lPPSubtitleModule.i.getValue()).a.setValue(Boolean.valueOf(z));
                Lazy lazy2 = SubtitleAndTranslationMobHelper.LIZ;
                SubtitleAndTranslationMobHelper.LIZIZ(C23646098f.LIZIZ(), lPPSubtitleModule.getAweme(), lPPSubtitleModule.getEnterFrom(), z);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(longPressPanelCommonItemViewLIZIZ2, new ACListenerS40S0100000_2(longPressPanelCommonItemViewLIZIZ2, 2130));
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.byr);
        if (viewGroup != null) {
            viewGroup.addView(longPressPanelCommonItemViewLIZIZ2);
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.byr);
        if (viewGroup2 != null) {
            viewGroup2.addView(longPressPanelCommonItemViewLIZIZ);
        }
        if (!zLIZ) {
            i = 8;
        }
        longPressPanelCommonItemViewLIZIZ.setVisibility(i);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(lPPSubtitleModule.LJIJ().LIZIZ(), null, null, false, false, 30, null);
        String string = context.getResources().getString(R.string.__res_0x7f111afd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, string, null, Boolean.TRUE, 2, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(lPPSubtitleModule, 2129));
        builder.header(basicPanelDefaultHeader);
        Intrinsics.checkNotNull(viewInflate);
        builder.content(viewInflate);
        builder.useToneBg(true);
        builder.maxPanelHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 215, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: X.098g
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Keva keva = C23646098f.LIZ;
                C23646098f.LIZIZ = false;
            }
        };
        builder.getClass();
        builder.LJIIJJI = onDismissListener;
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        lPPSubtitleModule.g = duxBasicPanelBuild;
        if (duxBasicPanelBuild != null) {
            duxBasicPanelBuild.show(lPPSubtitleModule.LJIJ().LIZIZ().getSupportFragmentManager(), "subtitle_switch_panel");
        }
        C23646098f.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS493S0200000_20 aLambdaS493S0200000_20, Object obj) {
        int iIntValue;
        QaUserInfo qaUserInfo;
        String textInput = (String) obj;
        Intrinsics.checkNotNullParameter(textInput, "textInput");
        final Context context = ((C841060WsH) aLambdaS493S0200000_20.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Long askedUserId = ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getAskedUserId();
        Integer source = ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getSource();
        final String enterFrom = ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getEnterFrom();
        final String previousPage = ((QuestionAskDialog) aLambdaS493S0200000_20.l1).getPreviousPage();
        final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4((C841060WsH) aLambdaS493S0200000_20.l0, (QuestionAskDialog) aLambdaS493S0200000_20.l1, 63);
        if (StringsKt__StringsKt.isBlank(textInput)) {
            DuxToast.showText(context, R.string.__res_0x7f11324c);
        } else if (textInput.length() < C841080WsJ.LIZ.getMin()) {
            DuxToast.showText(context, R.string.__res_0x7f11324e);
        } else {
            if (source != null) {
                iIntValue = source.intValue();
            } else {
                iIntValue = !Intrinsics.areEqual(enterFrom, "wenda_detail") ? 1 : 0;
            }
            QaUserInfo qaUserInfo2 = new QaUserInfo();
            qaUserInfo2.uid = AccountProxyService.userService().getCurUserId();
            qaUserInfo2.authorNickname = AccountProxyService.userService().getCurUser().getNickname();
            qaUserInfo2.authorAvatar = AccountProxyService.userService().getCurUser().getAvatarThumb();
            if (askedUserId != null) {
                qaUserInfo = new QaUserInfo();
                qaUserInfo.uid = askedUserId.toString();
            } else {
                qaUserInfo = null;
            }
            final QuestionInfoModel questionInfoModel = new QuestionInfoModel("", textInput, 2, iIntValue, false, qaUserInfo2, qaUserInfo, null, -1L, 0, null, null, null);
            QuestionAskApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(QuestionAskApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            ((QuestionAskApi) objCreate).publishTextQuestion(textInput, askedUserId, Integer.valueOf(questionInfoModel.getQuestionSource())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<QATextPublishResponse>() { // from class: X.1FJl
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e instanceof ApiServerException) {
                        DuxToast.showText(context, ((ApiServerException) e).getErrorMsg());
                    } else {
                        DuxToast.showText(context, R.string.__res_0x7f116154);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(QATextPublishResponse qATextPublishResponse) {
                    String string;
                    String str;
                    String str2;
                    UrlModel urlModel;
                    Object urlList;
                    QATextPublishResponse t2 = qATextPublishResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.status_code != 0) {
                        DuxToast.showText(context, t2.status_msg);
                        return;
                    }
                    if (Intrinsics.areEqual(enterFrom, "wenda_page_personal")) {
                        DuxToast.showText(context, R.string.__res_0x7f11323d);
                    } else {
                        DuxToast.showText(context, R.string.__res_0x7f11323c);
                    }
                    if (Intrinsics.areEqual(enterFrom, "wenda_page_others")) {
                        QuestionInfoModel questionInfoModel2 = questionInfoModel;
                        String questionId = t2.getQuestionId();
                        Object obj2 = "";
                        if (questionId == null) {
                            questionId = "";
                        }
                        questionInfoModel2.setQuestionId(questionId);
                        QuestionInfoModel questionInfoModel3 = questionInfoModel;
                        Event event = new Event("text_question_published", System.currentTimeMillis(), null);
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("questionText", questionInfoModel3.getQuestionText());
                        pairArr[1] = TuplesKt.to("questionId", questionInfoModel3.getQuestionId());
                        pairArr[2] = TuplesKt.to("questionType", Integer.valueOf(questionInfoModel3.getQuestionType()));
                        pairArr[3] = TuplesKt.to("questionSource", Integer.valueOf(questionInfoModel3.getQuestionSource()));
                        QaUserInfo questionAuthorInfo = questionInfoModel3.getQuestionAuthorInfo();
                        if (questionAuthorInfo == null || (str = questionAuthorInfo.authorNickname) == null) {
                            str = "";
                        }
                        pairArr[4] = TuplesKt.to("questionAuthorNickname", str);
                        pairArr[5] = TuplesKt.to("questionReviewStatus", Integer.valueOf(questionInfoModel3.getQuestionReviewStatus()));
                        QaUserInfo questionAuthorInfo2 = questionInfoModel3.getQuestionAuthorInfo();
                        if (questionAuthorInfo2 == null || (str2 = questionAuthorInfo2.uid) == null) {
                            str2 = "";
                        }
                        pairArr[6] = TuplesKt.to("questionAuthorId", str2);
                        QaUserInfo questionAuthorInfo3 = questionInfoModel3.getQuestionAuthorInfo();
                        if (questionAuthorInfo3 != null && (urlModel = questionAuthorInfo3.authorAvatar) != null && (urlList = urlModel.getUrlList()) != null) {
                            obj2 = urlList;
                        }
                        pairArr[7] = TuplesKt.to("questionAuthorAvatar", obj2);
                        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
                        EventCenter.enqueueEvent(event);
                    }
                    String str3 = enterFrom;
                    Long l = askedUserId;
                    if (l != null) {
                        string = l.toString();
                    } else {
                        string = null;
                    }
                    C1681130tjw.LIZIZ(2, str3, string, t2.getQuestionId(), "", previousPage);
                    Function0<Unit> function0 = aLambdaS529S0200000_4;
                    if (function0 == null) {
                        return;
                    }
                    function0.invoke();
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$69(kotlin.jvm.internal.ALambdaS493S0200000_20 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS493S0200000_20.invoke$69(kotlin.jvm.internal.ALambdaS493S0200000_20, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0128 A[PHI: r6
      0x0128: PHI (r6v9 com.bytedance.ies.ugc.aweme.classroom.model.LessonState) = 
      (r6v8 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
      (r6v14 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
      (r6v16 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
     binds: [B:39:0x0103, B:46:0x011e, B:48:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015a A[PHI: r6
      0x015a: PHI (r6v11 com.bytedance.ies.ugc.aweme.classroom.model.LessonState) = 
      (r6v9 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
      (r6v16 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
     binds: [B:50:0x012c, B:48:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015e A[PHI: r1
      0x015e: PHI (r1v26 java.lang.Long) = (r1v23 java.lang.Long), (r1v27 java.lang.Long) binds: [B:53:0x0136, B:57:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd A[PHI: r8
      0x01dd: PHI (r8v5 com.bytedance.ies.ugc.aweme.classroom.model.LessonState) = 
      (r8v4 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
      (r8v9 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
      (r8v12 com.bytedance.ies.ugc.aweme.classroom.model.LessonState)
     binds: [B:75:0x0197, B:82:0x01b2, B:92:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS493S0200000_20 r14, java.lang.Object r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS493S0200000_20.invoke$8(kotlin.jvm.internal.ALambdaS493S0200000_20, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(LiveLessonComponentBinder liveLessonComponentBinder, KProperty1 kProperty1, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveLessonComponentBinder;
        this.l0 = kProperty1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(List list, List<InterfaceC844280WxT> list2, LessonState lessonState) {
        super(1);
        this.$t = lessonState;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(C849530XEe c849530XEe, C829300WYj c829300WYj, int i) {
        super(1);
        this.$t = i;
        this.l1 = c849530XEe;
        this.l0 = c829300WYj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(QuestionAskDialog questionAskDialog, C841060WsH c841060WsH, int i) {
        super(1);
        this.$t = i;
        this.l1 = questionAskDialog;
        this.l0 = c841060WsH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(FollowGroupDetailActivity followGroupDetailActivity, DoubleCheckDialog doubleCheckDialog, int i) {
        super(1);
        this.$t = i;
        this.l1 = followGroupDetailActivity;
        this.l0 = doubleCheckDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS493S0200000_20(CommentEditViewModel commentEditViewModel, CommentEditViewModel commentEditViewModel2, List<? extends C828200WUd> list) {
        super(1);
        this.$t = list;
        this.l1 = commentEditViewModel;
        this.l0 = commentEditViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(Aweme aweme, C0XIM c0xim, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.l0 = c0xim;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS493S0200000_20(com.bytedance.ug.sdk.luckycat.lynx.video.LuckyCatXResourceLoader luckyCatXResourceLoader, Function2 function2, int i) {
        super(1);
        this.$t = i;
        this.l1 = luckyCatXResourceLoader;
        this.l0 = function2;
    }
}
