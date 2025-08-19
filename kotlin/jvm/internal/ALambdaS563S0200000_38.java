package kotlin.jvm.internal;

import X.AbstractC21647719h2;
import X.AnonymousClass1168;
import X.AnonymousClass1169;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.C01AW;
import X.C01B6;
import X.C03V0;
import X.C03WM;
import X.C098S;
import X.C0CZI;
import X.C0LNW;
import X.C1006730cCC;
import X.C102G;
import X.C102Z;
import X.C1034290cue;
import X.C103M;
import X.C103N;
import X.C103O;
import X.C104F;
import X.C104P;
import X.C105H;
import X.C105I;
import X.C105K;
import X.C105O;
import X.C105U;
import X.C105V;
import X.C105W;
import X.C10AG;
import X.C10BG;
import X.C10GB;
import X.C10GD;
import X.C10GE;
import X.C10GH;
import X.C10GU;
import X.C10GY;
import X.C10RH;
import X.C10TZ;
import X.C10UV;
import X.C10W7;
import X.C10YT;
import X.C112J;
import X.C112K;
import X.C11A8;
import X.C1214150hak;
import X.C1232390i4A;
import X.C1234090i6u;
import X.C1251800iZT;
import X.C1341180ktd;
import X.C1404240mXL;
import X.C16EX;
import X.C1758920vlP;
import X.C1919450zwK;
import X.C192285104i;
import X.C192304105b;
import X.C19244810Ap;
import X.C19252810Dr;
import X.C19252910Ds;
import X.C19253310Dw;
import X.C19259310Ge;
import X.C19262210Hh;
import X.C19265110Ik;
import X.C19273110Lm;
import X.C19273410Lp;
import X.C19273510Lq;
import X.C19273910Lu;
import X.C19274310Ly;
import X.C19281410Or;
import X.C19281510Os;
import X.C19282610Pd;
import X.C19292310Sw;
import X.C19295410Ub;
import X.C19303510Xe;
import X.C19303610Xf;
import X.C19304310Xm;
import X.C19311010a1;
import X.C19312810aJ;
import X.C19320110bU;
import X.C19320310bW;
import X.C19321110be;
import X.C19321610bj;
import X.C19322910bw;
import X.C19323410c1;
import X.C19323610c3;
import X.C19323710c4;
import X.C19323810c5;
import X.C19323910c6;
import X.C19324010c7;
import X.C19324110c8;
import X.C19325210cJ;
import X.C19325310cK;
import X.C19326610cX;
import X.C19326710cY;
import X.C19333310dc;
import X.C19338910eW;
import X.C19342310f4;
import X.C19345410fZ;
import X.C19348710g6;
import X.C19357310hU;
import X.C19358110hc;
import X.C19358510hg;
import X.C19362310iI;
import X.C19362510iK;
import X.C19363210iR;
import X.C19368510jI;
import X.C19369010jN;
import X.C19422310ry;
import X.C19426910si;
import X.C19434410tv;
import X.C19439710um;
import X.C19439810un;
import X.C19442610vF;
import X.C19460210y5;
import X.C19462310yQ;
import X.C19512111Fk;
import X.C1AIX;
import X.C1AVR;
import X.C1AVS;
import X.C1AVY;
import X.C2018807ol;
import X.C2121408Cr;
import X.C2264311DdC;
import X.C379720Env;
import X.C381760ErD;
import X.C382480EsN;
import X.C395360FVj;
import X.C549160LYx;
import X.C556160Lkp;
import X.C565930M1k;
import X.C851400XLj;
import X.C853780XUn;
import X.InterfaceC1025050cfk;
import X.InterfaceC1512505pI;
import X.InterfaceC19299710Vs;
import X.InterfaceC19427010sj;
import X.InterfaceC19443110vK;
import X.InterfaceC854850XYq;
import X.InterfaceC972203kL;
import Y.AConsumerS115S0100000_28;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftOnlineReceiverMVIView;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.learning.base.LearningScene;
import com.bytedance.ies.ugc.aweme.learning.feed.card.view.LearningSimpleVideoView;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.LearningMidVideoCardHolder;
import com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base.LearningBaseNormalCardHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserCardViewV2;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.RecCardFollowButtonView;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.RecCardFriendButtonView;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.bizlogic.relationtag.TagType;
import com.ss.android.ugc.aweme.bizlogic.relationtag.UserRelationTagWidget;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.NearbyC2LPPanel;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsInviteDialog;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.RebuildCloseFriendTask;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.RecommendScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.contact.service.ContactPermissionListenerManager;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.view.StoryFlowEmptyView;
import com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarFeedStatusViewInflate;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseVideos2Favorites;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog$folderHorizontalAdapter$2$1;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog$folderVerticalAdapter$2$1;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2$adapter$2$1;
import com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialogV2$adapter$2$2;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderHorizontalAdapter;
import com.ss.android.ugc.aweme.favorites.folder.ui.adapter.ChooseFavoritesFolderVerticalAdapter;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesListSubFragment$createCollectionFolder$1$1$1;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentFolderList;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.favorites.viewholder.FavoritesFolderInfoViewHolderV2;
import com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideView;
import com.ss.android.ugc.aweme.feed.empty.FeedFamiliarEmptyGuideViewNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenterV2;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter;
import com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareRoomParams;
import com.ss.android.ugc.aweme.feedliveshare.dialog.FlsChallengeDetailListDialog;
import com.ss.android.ugc.aweme.feedliveshare.dialog.FlsMediaDetailListDialog;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager;
import com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupDetailAdapter;
import com.ss.android.ugc.aweme.following.refactor.SelfFollowerItemViewHolderRefactor;
import com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowingCleanListAdapter;
import com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.ImOnlineStatusPanelConfigSetting;
import com.ss.android.ugc.aweme.interaction.digg.vh.LikeUsersViewHolder;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.main.BackToHomepageTrigger;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.GridNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.service.CollectCardEventListener;
import com.ss.android.ugc.aweme.profile.changemusic.ChangeMusicDataExtension;
import com.ss.android.ugc.aweme.profile.clonex.CloneXProfileApiService;
import com.ss.android.ugc.aweme.profile.clonex.ICloneXApi;
import com.ss.android.ugc.aweme.profile.dot.collect.CollectDotKevaManager;
import com.ss.android.ugc.aweme.profile.edit.fragment.module.TabLandingModule;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaFollowReqView;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance;
import com.ss.android.ugc.aweme.profile.panda.utils.ProfileScreenShotListener;
import com.ss.android.ugc.aweme.profile.subtab.CollectSubTabScrollView;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabLayout;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabBatchManageFragment;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreAddMateAction;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.recuser.config.RecUserExitConfig;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.RecUserListModule;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapterFactory;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserHorizontalUserItemView;
import com.ss.android.ugc.aweme.recuser.core.item.view.horizontal.RecUserMateCardView;
import com.ss.android.ugc.aweme.recuser.core.item.view.vertical.widget.RelationActionLayout;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.recuser.decoupling.AbsRecUserBizModule;
import com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper;
import com.ss.android.ugc.aweme.recuser.service.IRecUserDataPreloadScene;
import com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper;
import com.ss.android.ugc.aweme.recuserbiz.familiartab.StoryListRecUserHorizontalHolder;
import com.ss.android.ugc.aweme.recuserbiz.follow.SelfFollowingListRecUserDelegate;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment;
import com.ss.android.ugc.aweme.relation.mate.MateDataServiceImpl;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.popview.PublishSuccessPopViewUtils;
import com.ss.android.ugc.aweme.share.popview.StoryFlowPublishSnackBarTask;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.MateStateCacheWriteParams;
import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userview.RecommendNegativeComponentComposer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.MateRelationStructData;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class ALambdaS563S0200000_38 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(InterfaceC972203kL interfaceC972203kL, StoryListRecUserHorizontalHolder storyListRecUserHorizontalHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC972203kL;
        this.l1 = storyListRecUserHorizontalHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C2121408Cr c2121408Cr, SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2121408Cr;
        this.l1 = selfFollowingListRecUserDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C851400XLj c851400XLj, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c851400XLj;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C1341180ktd c1341180ktd, C10GH c10gh, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1341180ktd;
        this.l1 = c10gh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C192285104i c192285104i, RecUserMateCardView recUserMateCardView, int i) {
        super(0);
        this.$t = i;
        this.l0 = c192285104i;
        this.l1 = recUserMateCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C10AG c10ag, GridNormalSection gridNormalSection, int i) {
        super(0);
        this.$t = i;
        this.l0 = c10ag;
        this.l1 = gridNormalSection;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C10AG c10ag, PadChannelMultiRowGridSection padChannelMultiRowGridSection, int i) {
        super(0);
        this.$t = i;
        this.l0 = c10ag;
        this.l1 = padChannelMultiRowGridSection;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C10GY c10gy, DmtSettingSwitch dmtSettingSwitch, int i) {
        super(0);
        this.$t = i;
        this.l1 = c10gy;
        this.l0 = dmtSettingSwitch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19265110Ik c19265110Ik, FeedShareActionManager feedShareActionManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19265110Ik;
        this.l1 = feedShareActionManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19273410Lp c19273410Lp, FeedShareActionManager feedShareActionManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19273410Lp;
        this.l1 = feedShareActionManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19282610Pd c19282610Pd, C853780XUn c853780XUn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19282610Pd;
        this.l1 = c853780XUn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19295410Ub c19295410Ub, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19295410Ub;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(C19304310Xm c19304310Xm, C19304310Xm c19304310Xm2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c19304310Xm;
        this.l0 = c19304310Xm2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19325310cK c19325310cK, QContext qContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19325310cK;
        this.l0 = qContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19342310f4 c19342310f4, User user, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19342310f4;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C19434410tv c19434410tv, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19434410tv;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(C16EX c16ex, StoryFlowPublishSnackBarTask storyFlowPublishSnackBarTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = c16ex;
        this.l1 = storyFlowPublishSnackBarTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Activity activity, RouteIntent routeIntent, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l0 = routeIntent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, MateSingleUserCardViewV2 mateSingleUserCardViewV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = mateSingleUserCardViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, StoryFlowEmptyView storyFlowEmptyView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = storyFlowEmptyView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, ChooseFavoritesFolderDialog chooseFavoritesFolderDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = chooseFavoritesFolderDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = chooseFavoritesFolderDialogV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, FeedFamiliarEmptyGuideView feedFamiliarEmptyGuideView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = feedFamiliarEmptyGuideView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, FeedFamiliarEmptyGuideViewNew feedFamiliarEmptyGuideViewNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = feedFamiliarEmptyGuideViewNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(Context context, ProfileSubTabScrollView profileSubTabScrollView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = profileSubTabScrollView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Context context, Context context2, AbsRecUserBizModule<T> absRecUserBizModule) {
        super(0);
        this.$t = absRecUserBizModule;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(View view, C1006730cCC c1006730cCC, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c1006730cCC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(View view, C10GU c10gu, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c10gu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(View view, C19281410Or c19281410Or, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c19281410Or;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(View view, LearningMidVideoCardHolder learningMidVideoCardHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = learningMidVideoCardHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(View view, FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = familiarRecommendUsersViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(View view, CollectTabParentFragment collectTabParentFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = collectTabParentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FragmentActivity fragmentActivity, C10GU c10gu, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c10gu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FragmentActivity fragmentActivity, C19259310Ge c19259310Ge, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c19259310Ge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FragmentActivity fragmentActivity, AbstractC21647719h2 abstractC21647719h2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = abstractC21647719h2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FragmentActivity fragmentActivity, FavoritesFolderInfoViewHolderV2 favoritesFolderInfoViewHolderV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = favoritesFolderInfoViewHolderV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, Observer<Boolean> observer) {
        super(0);
        this.$t = observer;
        this.l1 = lifecycleOwner;
        this.l0 = lifecycleOwner2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(LifecycleOwner lifecycleOwner, SelfFollowerItemViewHolderRefactor selfFollowerItemViewHolderRefactor, int i) {
        super(0);
        this.$t = i;
        this.l0 = lifecycleOwner;
        this.l1 = selfFollowerItemViewHolderRefactor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(GiftOnlineReceiverMVIView giftOnlineReceiverMVIView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftOnlineReceiverMVIView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(DuxSingleSelectionPanelView duxSingleSelectionPanelView, TabLandingModule tabLandingModule, int i) {
        super(0);
        this.$t = i;
        this.l0 = duxSingleSelectionPanelView;
        this.l1 = tabLandingModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(DmtSettingSwitch dmtSettingSwitch, C10GY c10gy, int i) {
        super(0);
        this.$t = i;
        this.l0 = dmtSettingSwitch;
        this.l1 = c10gy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(LearningScene learningScene, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = learningScene;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(LearningBaseNormalCardHolder learningBaseNormalCardHolder, C1AIX c1aix, int i) {
        super(0);
        this.$t = i;
        this.l1 = learningBaseNormalCardHolder;
        this.l0 = c1aix;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(CloseFriendsInviteDialog closeFriendsInviteDialog, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l1 = closeFriendsInviteDialog;
        this.l0 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RebuildCloseFriendTask rebuildCloseFriendTask, C112J c112j, int i) {
        super(0);
        this.$t = i;
        this.l1 = rebuildCloseFriendTask;
        this.l0 = c112j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Observer observer, Observer<C382480EsN> observer2, CloseFriendModel closeFriendModel) {
        super(0);
        this.$t = closeFriendModel;
        this.l1 = observer;
        this.l0 = observer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(ChooseFavoritesFolderDialog chooseFavoritesFolderDialog, FavoritesFolderInfo favoritesFolderInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = chooseFavoritesFolderDialog;
        this.l0 = favoritesFolderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2, FavoritesFolderInfo favoritesFolderInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = chooseFavoritesFolderDialogV2;
        this.l0 = favoritesFolderInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FavoritesSubFragmentVideoList favoritesSubFragmentVideoList, C10GE c10ge, int i) {
        super(0);
        this.$t = i;
        this.l1 = favoritesSubFragmentVideoList;
        this.l0 = c10ge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(FavoritesSubFragmentVideoList favoritesSubFragmentVideoList, FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = favoritesSubFragmentVideoList;
        this.l0 = favoritesSubFragmentVideoList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FeedFamiliarEmptyGuideViewNew feedFamiliarEmptyGuideViewNew, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedFamiliarEmptyGuideViewNew;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FamiliarFollowActionPresenter familiarFollowActionPresenter, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = familiarFollowActionPresenter;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FamiliarFollowActionPresenterV2 familiarFollowActionPresenterV2, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = familiarFollowActionPresenterV2;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FamiliarFollowButtonPresenter familiarFollowButtonPresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = familiarFollowButtonPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FeedFamiliarFragment feedFamiliarFragment, FamiliarFeedStatusViewInflate familiarFeedStatusViewInflate, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedFamiliarFragment;
        this.l0 = familiarFeedStatusViewInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(AwemeListPanelParams awemeListPanelParams, FeedShareActionManager feedShareActionManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeListPanelParams;
        this.l1 = feedShareActionManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder, FollowingGroupDetailAdapter followingGroupDetailAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = followingGroupDetailHolder;
        this.l1 = followingGroupDetailAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(AvatarCellBlock avatarCellBlock, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = avatarCellBlock;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FollowerSearchAdapter.ViewHolder viewHolder, FollowerSearchAdapter followerSearchAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewHolder;
        this.l1 = followerSearchAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FollowerSearchAdapter followerSearchAdapter, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = followerSearchAdapter;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FollowingCleanListAdapter.FollowingCleanViewHolder followingCleanViewHolder, FollowingCleanListAdapter followingCleanListAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = followingCleanViewHolder;
        this.l1 = followingCleanListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(SelfFollowerListAdapter selfFollowerListAdapter, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = selfFollowerListAdapter;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(LikeUsersViewHolder likeUsersViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = likeUsersViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(ProfileOutServiceImpl profileOutServiceImpl, C10GH c10gh, int i) {
        super(0);
        this.$t = i;
        this.l1 = profileOutServiceImpl;
        this.l0 = c10gh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(CollectCardEventListener collectCardEventListener, CollectCardEventListener collectCardEventListener2, WeakReference<IProfileCardEntryView> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l1 = collectCardEventListener;
        this.l0 = collectCardEventListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(User user, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = user;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(User user, FamiliarFollowButtonPresenter familiarFollowButtonPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = user;
        this.l1 = familiarFollowButtonPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(User user, User user2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = user;
        this.l0 = user2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther, FollowStatus followStatus, int i) {
        super(0);
        this.$t = i;
        this.l1 = pandaHeaderFunctionFollowOther;
        this.l0 = followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(PandaProfileUserPager pandaProfileUserPager, C10UV c10uv, int i) {
        super(0);
        this.$t = i;
        this.l1 = pandaProfileUserPager;
        this.l0 = c10uv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(ProfileScreenShotListener profileScreenShotListener, ProfileScreenShotListener profileScreenShotListener2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = profileScreenShotListener;
        this.l0 = profileScreenShotListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(CollectTabParentFragment collectTabParentFragment, CollectionType collectionType, int i) {
        super(0);
        this.$t = i;
        this.l1 = collectTabParentFragment;
        this.l0 = collectionType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(CollectTabBatchManageFragment collectTabBatchManageFragment, CollectTabBatchManageFragment collectTabBatchManageFragment2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = collectTabBatchManageFragment;
        this.l0 = collectTabBatchManageFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(ProfileMoreAddMateAction profileMoreAddMateAction, C19348710g6 c19348710g6, int i) {
        super(0);
        this.$t = i;
        this.l1 = profileMoreAddMateAction;
        this.l0 = c19348710g6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecUserListModule recUserListModule, C104P c104p, int i) {
        super(0);
        this.$t = i;
        this.l1 = recUserListModule;
        this.l0 = c104p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecUserHorizontalUserItemView recUserHorizontalUserItemView, FollowStatus followStatus, int i) {
        super(0);
        this.$t = i;
        this.l1 = recUserHorizontalUserItemView;
        this.l0 = followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecUserHorizontalUserItemView recUserHorizontalUserItemView, RecUserUser recUserUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = recUserHorizontalUserItemView;
        this.l0 = recUserUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RelationActionLayout relationActionLayout, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = relationActionLayout;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(BizAdapterFoldModeWrapper bizAdapterFoldModeWrapper, BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper2, Pair<Integer, Integer> pair) {
        super(0);
        this.$t = pair;
        this.l1 = bizAdapterFoldModeWrapper;
        this.l0 = bizAdapterFoldModeWrapper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate, C2121408Cr c2121408Cr, int i) {
        super(0);
        this.$t = i;
        this.l1 = selfFollowingListRecUserDelegate;
        this.l0 = c2121408Cr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecommendUserDialogFragment recommendUserDialogFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = recommendUserDialogFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(MateStateCacheWriteParams mateStateCacheWriteParams, MateStateCacheWriteParams mateStateCacheWriteParams2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = mateStateCacheWriteParams;
        this.l0 = mateStateCacheWriteParams2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecommendNegativeComponentComposer recommendNegativeComponentComposer, RecommendNegativeComponentComposer.UIComposer uIComposer, int i) {
        super(0);
        this.$t = i;
        this.l0 = recommendNegativeComponentComposer;
        this.l1 = uIComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(List list, List<C1251800iZT<?>> list2, C1251800iZT<?> c1251800iZT) {
        super(0);
        this.$t = c1251800iZT;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(List list, List<? extends User> list2, MateMultiUserPagerView mateMultiUserPagerView) {
        super(0);
        this.$t = mateMultiUserPagerView;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Function0 function0, Function0<Unit> function02, C19252810Dr c19252810Dr) {
        super(0);
        this.$t = c19252810Dr;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Function0 function0, Function0<Unit> function02, C10GE c10ge) {
        super(0);
        this.$t = c10ge;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Function1 function1, Function1<? super C19358110hc, Unit> function12, C19358110hc c19358110hc) {
        super(0);
        this.$t = c19358110hc;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Ref.IntRef intRef, Ref.IntRef intRef2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(Ref.ObjectRef objectRef, Ref.ObjectRef<View> objectRef2, PandaFollowReqView pandaFollowReqView) {
        super(0);
        this.$t = pandaFollowReqView;
        this.l0 = objectRef;
        this.l1 = objectRef2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((RelationActionLayout) aLambdaS563S0200000_38.l1).LIZIZ((User) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C549160LYx.LIZ((RebuildCloseFriendTask) aLambdaS563S0200000_38.l1, C1404240mXL.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((FamiliarFollowButtonPresenter) aLambdaS563S0200000_38.l1).LJJZ((View) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((Function1) aLambdaS563S0200000_38.l1).invoke((C19358110hc) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((Function1) aLambdaS563S0200000_38.l1).invoke((C19358110hc) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return new RecCardFriendButtonView((Context) aLambdaS563S0200000_38.l0, ((MateSingleUserCardViewV2) aLambdaS563S0200000_38.l1).j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((AvatarCellBlock) aLambdaS563S0200000_38.l1).LJIIIZ((User) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return new C19358510hg((Context) aLambdaS563S0200000_38.l0, ((MateSingleUserCardViewV2) aLambdaS563S0200000_38.l1).j);
    }

    public static final Object invoke$68(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ProfileOutServiceImpl profileOutServiceImpl = (ProfileOutServiceImpl) aLambdaS563S0200000_38.l1;
        C10GH c10gh = (C10GH) aLambdaS563S0200000_38.l0;
        profileOutServiceImpl.getClass();
        return c10gh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        final CollectCardEventListener collectCardEventListener = (CollectCardEventListener) aLambdaS563S0200000_38.l1;
        final WeakReference weakReference = (WeakReference) aLambdaS563S0200000_38.l0;
        return new InterfaceC854850XYq() { // from class: X.10PA
            @Override // X.InterfaceC854850XYq
            public final boolean LJ() {
                IProfileCardEntryView iProfileCardEntryView = weakReference.get();
                if (iProfileCardEntryView != null) {
                    return iProfileCardEntryView.getPointVisible();
                }
                return false;
            }

            @Override // X.InterfaceC854850XYq
            public final void LIZJ(C0XTT result) {
                Object obj;
                C19282510Pc c19282510Pc;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C853560XTr.LIZ[result.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        collectCardEventListener.a = null;
                        IProfileCardEntryView iProfileCardEntryView = weakReference.get();
                        if (iProfileCardEntryView != null) {
                            iProfileCardEntryView.LJIILLIIL(false);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                CollectCardEventListener collectCardEventListener2 = collectCardEventListener;
                C853780XUn c853780XUn = result.LIZIZ;
                if (c853780XUn != null) {
                    obj = c853780XUn.LJFF;
                } else {
                    obj = null;
                }
                if (obj instanceof C19282510Pc) {
                    c19282510Pc = (C19282510Pc) obj;
                } else {
                    c19282510Pc = null;
                }
                collectCardEventListener2.a = c19282510Pc;
                IProfileCardEntryView iProfileCardEntryView2 = weakReference.get();
                if (iProfileCardEntryView2 != null) {
                    iProfileCardEntryView2.LJIILLIIL(true);
                }
                C19282510Pc c19282510Pc2 = collectCardEventListener.a;
                if (c19282510Pc2 == null || (numValueOf = Integer.valueOf(c19282510Pc2.LIZ)) == null) {
                    return;
                }
                Lazy lazy = CollectDotKevaManager.LIZ;
                CollectDotKevaManager.LJ(numValueOf.intValue());
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return new RecCardFollowButtonView((Context) aLambdaS563S0200000_38.l0, ((MateSingleUserCardViewV2) aLambdaS563S0200000_38.l1).j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return new C19362510iK((Context) aLambdaS563S0200000_38.l0, ((MateSingleUserCardViewV2) aLambdaS563S0200000_38.l1).j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((List) aLambdaS563S0200000_38.l1).add((C1251800iZT) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return new GestureDetectorCompat((Context) aLambdaS563S0200000_38.l0, (ProfileSubTabScrollView) aLambdaS563S0200000_38.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((CollectTabParentFragment) aLambdaS563S0200000_38.l1).NV((CollectionType) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((MyPandaFragment) aLambdaS563S0200000_38.l1).MV((User) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((RecUserHorizontalUserItemView) aLambdaS563S0200000_38.l1).LJFF((RecUserUser) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftOnlineReceiverMVIView) aLambdaS563S0200000_38.l1).LJIIZILJ(), R.id.vi_);
        recyclerView.setLayoutManager(new LinearLayoutManager((Context) aLambdaS563S0200000_38.l0, 0, false));
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return RelationService.INSTANCE.recUserService().LJIIIIZZ((Context) aLambdaS563S0200000_38.l0, ((AbsRecUserBizModule) aLambdaS563S0200000_38.l1).LIZ.LJIILJJIL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        LifecycleOwner lifecycleOwner = ((RecUserVMWrapper) aLambdaS563S0200000_38.l1).LIZ;
        return new RecUserViewModel(lifecycleOwner, ((IRecUserDataPreloadScene) aLambdaS563S0200000_38.l0).LIZ(lifecycleOwner));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return RelationService.INSTANCE.recUserService().LJIIIIZZ(((C2121408Cr) aLambdaS563S0200000_38.l0).LIZ, (C104P) ((SelfFollowingListRecUserDelegate) aLambdaS563S0200000_38.l1).LJI.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((RecommendUserDialogFragment) aLambdaS563S0200000_38.l1).initData();
        ((RecommendUserDialogFragment) aLambdaS563S0200000_38.l1).initView((View) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS563S0200000_38.l1;
        int i = intRef.element - 1;
        intRef.element = i;
        if (i == 0) {
            ((Function0) aLambdaS563S0200000_38.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((Observer) aLambdaS563S0200000_38.l1).onChanged(C381760ErD.LIZ((CloseFriendModel) aLambdaS563S0200000_38.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((ArrayList) ContactPermissionListenerManager.LIZIZ).add(new C03V0((LifecycleOwner) aLambdaS563S0200000_38.l1, (Observer) aLambdaS563S0200000_38.l0, AFLambdaS396S0000000_38.get$arr$(154)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return RelationService.INSTANCE.recUserService().LJIIIIZZ((Context) aLambdaS563S0200000_38.l0, ((StoryFlowEmptyView) aLambdaS563S0200000_38.l1).getRecUserConfig());
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((C19304310Xm) aLambdaS563S0200000_38.l1).LIZ = null;
        Function0 function0 = (Function0) aLambdaS563S0200000_38.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19422310ry c19422310ryLJJLIIIJ = ((FamiliarFollowActionPresenter) aLambdaS563S0200000_38.l1).LJJLIIIJ();
        boolean z = false;
        if (c19422310ryLJJLIIIJ != null && c19422310ryLJJLIIIJ.Yk1(((VideoItemParams) aLambdaS563S0200000_38.l0).getAweme())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19422310ry c19422310ryLJJLIIIJ = ((FamiliarFollowActionPresenterV2) aLambdaS563S0200000_38.l1).LJJLIIIJ();
        boolean z = false;
        if (c19422310ryLJJLIIIJ != null && c19422310ryLJJLIIIJ.Yk1(((VideoItemParams) aLambdaS563S0200000_38.l0).getAweme())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS563S0200000_38.l0;
        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        InterfaceC19299710Vs profileMoreItemViewModel = c19512111Fk.getProfileMoreItemViewModel((Fragment) lifecycleOwner);
        SelfFollowerItemViewHolderRefactor selfFollowerItemViewHolderRefactor = (SelfFollowerItemViewHolderRefactor) aLambdaS563S0200000_38.l1;
        profileMoreItemViewModel.setEnterFrom("fans");
        profileMoreItemViewModel.setPreviousPage(selfFollowerItemViewHolderRefactor.e);
        return profileMoreItemViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C395360FVj.LIZ(new ALambdaS545S0200000_20((C19282610Pd) aLambdaS563S0200000_38.l0, (C853780XUn) aLambdaS563S0200000_38.l1, 81));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C2264311DdC.LIZIZ.LJIILL().LIZJ(((Ref.ObjectRef) aLambdaS563S0200000_38.l0).element, true);
        ((PandaFollowReqView) aLambdaS563S0200000_38.l1).LJJLJ(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((PandaProfileUserPager) aLambdaS563S0200000_38.l1).oc1();
        C10UV c10uv = (C10UV) aLambdaS563S0200000_38.l0;
        if (c10uv != null) {
            c10uv.scrollBy(0, c10uv.getMaxY());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ProfileScreenShotListener profileScreenShotListener = (ProfileScreenShotListener) aLambdaS563S0200000_38.l1;
        Function0<Unit> function0 = profileScreenShotListener.b;
        if (function0 != null) {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).removeUserAgreePrivacyCallback(function0);
            profileScreenShotListener.b = null;
        }
        ((Function0) aLambdaS563S0200000_38.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        List list = (List) aLambdaS563S0200000_38.l1;
        TypeIntrinsics.asMutableCollection(list).remove((C1251800iZT) aLambdaS563S0200000_38.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((CollectTabBatchManageFragment) aLambdaS563S0200000_38.l1).onVideoMovedSuccess(((List) aLambdaS563S0200000_38.l0).size(), C19252910Ds.LIZ().LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((CollectTabBatchManageFragment) aLambdaS563S0200000_38.l1).onVideoMovedSuccess(((List) aLambdaS563S0200000_38.l0).size(), C19252910Ds.LIZ().LJII);
        return Unit.INSTANCE;
    }

    public static final Object invoke$88(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C10GD c10gd = C10GD.LJFF;
        FavoritesExternalKt.LIZ(c10gd, new ALambdaS563S0200000_38((CollectTabBatchManageFragment) aLambdaS563S0200000_38.l1, (CollectTabBatchManageFragment) aLambdaS563S0200000_38.l0, (List<String>) 87), AFLambdaS336S0000000_38.get$arr$(592), null, null);
        return c10gd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C10TZ c10tz = ((MyPandaFragment) aLambdaS563S0200000_38.l1).f;
        if (c10tz != null) {
            c10tz.LJJIFFI((User) aLambdaS563S0200000_38.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Intent extra;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Activity) aLambdaS563S0200000_38.l1, "aweme://qrcodev2");
        RouteIntent routeIntent = (RouteIntent) aLambdaS563S0200000_38.l0;
        if (routeIntent != null) {
            extra = routeIntent.getExtra();
        } else {
            extra = null;
        }
        smartRouteBuildRoute.withParam(extra);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        RecUserAdapter recUserAdapterLIZ = RecUserAdapterFactory.LIZ(((RecUserListModule) aLambdaS563S0200000_38.l1).LIZIZ);
        final C104P c104p = (C104P) aLambdaS563S0200000_38.l0;
        final RecUserListModule recUserListModule = (RecUserListModule) aLambdaS563S0200000_38.l1;
        recUserAdapterLIZ.o = new InterfaceC1512505pI() { // from class: X.104N
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                int i = c104p.LIZLLL.LJJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecUserListModule.recUserAdapter.setLoadMoreListener: delayedRefreshRunnable=");
                sb.append(recUserListModule.LIZLLL);
                C192315105m.LIZIZ(i, StringBuilderCache.release(sb));
                RecUserListModule recUserListModule2 = recUserListModule;
                C104O c104o = recUserListModule2.LIZLLL;
                if (c104o != null) {
                    recUserListModule2.LIZLLL = null;
                    ThreadUtils.runOnUiThread(c104o);
                    return;
                }
                Function0<Unit> function0 = recUserListModule2.LIZIZ.b.LJ.LJIIL;
                if (function0 != null) {
                    function0.invoke();
                }
                recUserListModule2.LIZ.LIZJ("recUserViewModel.loadMore()");
                RecUserViewModel recUserViewModelLIZIZ = recUserListModule2.LIZIZ();
                if (!recUserViewModelLIZIZ.f.LIZLLL()) {
                    return;
                }
                C104I value = recUserViewModelLIZIZ.e.getValue();
                if (value != null && (value instanceof C104H)) {
                    return;
                }
                RecUserUtilsKt.LIZ(recUserViewModelLIZIZ.e, new C104H(true));
                recUserViewModelLIZIZ.f.LJ();
            }
        };
        return recUserAdapterLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19368510jI userComponentContext = ((RecUserMateCardView) aLambdaS563S0200000_38.l1).getUserComponentContext();
        if (userComponentContext == null) {
            return null;
        }
        return C19369010jN.LIZJ(userComponentContext, new ALambdaS511S0200000_38((C192285104i) aLambdaS563S0200000_38.l0, (RecUserMateCardView) aLambdaS563S0200000_38.l1, 132));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS563S0200000_38.l0, R.id._4bi_res_0x7f0ac4e6);
        LearningMidVideoCardHolder learningMidVideoCardHolder = (LearningMidVideoCardHolder) aLambdaS563S0200000_38.l1;
        LearningSimpleVideoView learningSimpleVideoView = (LearningSimpleVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNull(learningSimpleVideoView);
        int screenWidth = ScreenUtils.getScreenWidth(learningMidVideoCardHolder.b) - DuxUnitExtensionKt.dp2px(8);
        learningSimpleVideoView.getLayoutParams().height = (screenWidth * 9) / 16;
        learningSimpleVideoView.getLayoutParams().width = screenWidth;
        return learningSimpleVideoView;
    }

    public static final Object invoke$101(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        RelationActionLayout relationActionLayout = (RelationActionLayout) aLambdaS563S0200000_38.l1;
        FollowStatus followStatus = (FollowStatus) aLambdaS563S0200000_38.l0;
        C19303510Xe c19303510Xe = new C19303510Xe();
        c19303510Xe.LIZ = relationActionLayout.g;
        c19303510Xe.LIZIZ = followStatus;
        String str = relationActionLayout.c.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c19303510Xe.LIZJ = str;
        c19303510Xe.LIZLLL = "recommend_card";
        C19325210cJ.LIZ(null, relationActionLayout.c);
        c19303510Xe.LJI = "recommend_user_dialog";
        return new C19303610Xf(c19303510Xe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((BizAdapterFoldModeWrapper) aLambdaS563S0200000_38.l1).notifyItemRangeChanged(((Number) ((Pair) aLambdaS563S0200000_38.l0).getFirst()).intValue(), ((Number) ((Pair) aLambdaS563S0200000_38.l0).getSecond()).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((BizAdapterFoldModeWrapper) aLambdaS563S0200000_38.l1).notifyItemRangeInserted(((Number) ((Pair) aLambdaS563S0200000_38.l0).getFirst()).intValue(), ((Number) ((Pair) aLambdaS563S0200000_38.l0).getSecond()).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((BizAdapterFoldModeWrapper) aLambdaS563S0200000_38.l1).notifyItemRangeRemoved(((Number) ((Pair) aLambdaS563S0200000_38.l0).getFirst()).intValue(), ((Number) ((Pair) aLambdaS563S0200000_38.l0).getSecond()).intValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Activity activity = ((InterfaceC972203kL) aLambdaS563S0200000_38.l0).getActivity();
        if (activity == null) {
            return null;
        }
        return RelationService.INSTANCE.recUserService().LIZIZ(new C105I(activity, new C105H((C192304105b) ((StoryListRecUserHorizontalHolder) aLambdaS563S0200000_38.l1).j.getValue(), (C104P) ((StoryListRecUserHorizontalHolder) aLambdaS563S0200000_38.l1).k.getValue())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        IUserService iUserService = C556160Lkp.LIZ;
        String uid = ((User) aLambdaS563S0200000_38.l1).getUid();
        if (uid == null) {
            uid = "";
        }
        String secUid = ((User) aLambdaS563S0200000_38.l1).getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        iUserService.LJJJJL(new C10W7(uid, secUid, (String) ((Ref.ObjectRef) aLambdaS563S0200000_38.l0).element, ""));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Integer num = ((C19342310f4) aLambdaS563S0200000_38.l0).LJIIIZ.LIZ;
        IUserService iUserService = C556160Lkp.LIZ;
        String uid = ((User) aLambdaS563S0200000_38.l1).getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        String secUid = ((User) aLambdaS563S0200000_38.l1).getSecUid();
        if (secUid != null) {
            str = secUid;
        }
        int followerStatus = ((User) aLambdaS563S0200000_38.l1).getFollowerStatus();
        Intrinsics.checkNotNull(num);
        iUserService.LJJ(new C19312810aJ(uid, str, followerStatus, num.intValue(), 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS563S0200000_38 aLambdaS563S0200000_38) throws Exception {
        View viewInvoke;
        C19369010jN.LIZIZ();
        C19338910eW c19338910eW = C19338910eW.LIZ;
        Context context = ((RecommendNegativeComponentComposer) aLambdaS563S0200000_38.l0).LIZ.LIZ;
        Function0<? extends View> function0 = ((RecommendNegativeComponentComposer.UIComposer) aLambdaS563S0200000_38.l1).LIZ;
        if (function0 != null && (viewInvoke = function0.invoke()) != null) {
            return c19338910eW.LIZJ(context, viewInvoke);
        }
        throw new Exception("must set view");
    }

    public static final Object invoke$15(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((Function0) aLambdaS563S0200000_38.l0).invoke();
        ((C10GE) aLambdaS563S0200000_38.l1).LJIIZILJ.putString("mob_panel_enter_from", "favorite_tab");
        ((C10GE) aLambdaS563S0200000_38.l1).LJIIZILJ.putString("mob_panel_evoke_by", "create_folder1");
        StepChooseVideos2Favorites stepChooseVideos2Favorites = StepChooseVideos2Favorites.LJFF;
        FavoritesExternalKt.LIZ(stepChooseVideos2Favorites, (Function0) aLambdaS563S0200000_38.l0, null, null, null);
        return stepChooseVideos2Favorites;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Context context = (Context) aLambdaS563S0200000_38.l0;
        ChooseFavoritesFolderDialog chooseFavoritesFolderDialog = (ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1;
        C10GE c10ge = C19253310Dw.LIZ;
        List<FavoritesFolderInfo> listEmptyList = C19253310Dw.LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ChooseFavoritesFolderHorizontalAdapter chooseFavoritesFolderHorizontalAdapter = new ChooseFavoritesFolderHorizontalAdapter(context, chooseFavoritesFolderDialog.filterFolder(listEmptyList), new ChooseFavoritesFolderDialog$folderHorizontalAdapter$2$1((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1));
        chooseFavoritesFolderHorizontalAdapter.d = ((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1).preloadAction;
        return chooseFavoritesFolderHorizontalAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Context context = (Context) aLambdaS563S0200000_38.l0;
        ChooseFavoritesFolderDialog chooseFavoritesFolderDialog = (ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1;
        C10GE c10ge = C19253310Dw.LIZ;
        List<FavoritesFolderInfo> listEmptyList = C19253310Dw.LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ChooseFavoritesFolderVerticalAdapter chooseFavoritesFolderVerticalAdapter = new ChooseFavoritesFolderVerticalAdapter(context, chooseFavoritesFolderDialog.filterFolder(listEmptyList), new ChooseFavoritesFolderDialog$folderVerticalAdapter$2$1((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1));
        chooseFavoritesFolderVerticalAdapter.d = ((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1).preloadAction;
        return chooseFavoritesFolderVerticalAdapter;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Context context = (Context) aLambdaS563S0200000_38.l0;
        ChooseFavoritesFolderDialogV2 chooseFavoritesFolderDialogV2 = (ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1;
        C10GE c10ge = C19253310Dw.LIZ;
        List<FavoritesFolderInfo> listEmptyList = C19253310Dw.LIZIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C19262210Hh c19262210Hh = new C19262210Hh(context, chooseFavoritesFolderDialogV2.filterFolder(listEmptyList), new ChooseFavoritesFolderDialogV2$adapter$2$2((ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1), new ChooseFavoritesFolderDialogV2$adapter$2$1((ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1));
        c19262210Hh.d = ((ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1).preloadAction;
        return c19262210Hh;
    }

    public static final Object invoke$21(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((FavoritesListSubFragment) aLambdaS563S0200000_38.l1).VV();
        ((C10GE) aLambdaS563S0200000_38.l0).LJIIZILJ.putString("mob_panel_enter_from", "favorite_page");
        ((C10GE) aLambdaS563S0200000_38.l0).LJIIZILJ.putString("mob_panel_evoke_by", "create_folder2");
        StepChooseVideos2Favorites stepChooseVideos2Favorites = StepChooseVideos2Favorites.LJFF;
        FavoritesExternalKt.LIZ(stepChooseVideos2Favorites, new FavoritesListSubFragment$createCollectionFolder$1$1$1((FavoritesListSubFragment) aLambdaS563S0200000_38.l1), null, null, null);
        return stepChooseVideos2Favorites;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Integer numValueOf;
        Function0 function0 = (Function0) aLambdaS563S0200000_38.l1;
        if (function0 != null) {
            function0.invoke();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchRemoteData: empty or null: ");
        List<FavoritesFolderInfo> listLJFF = ((C19252810Dr) aLambdaS563S0200000_38.l0).LJFF();
        if (listLJFF != null) {
            numValueOf = Integer.valueOf(listLJFF.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static final Object invoke$23(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((FavoritesSubFragmentFolderList) aLambdaS563S0200000_38.l1).wV();
        ((C10GE) aLambdaS563S0200000_38.l0).LJIIZILJ.putString("mob_panel_enter_from", "favorite_page");
        ((C10GE) aLambdaS563S0200000_38.l0).LJIIZILJ.putString("mob_panel_evoke_by", "create_folder2");
        StepChooseVideos2Favorites stepChooseVideos2Favorites = StepChooseVideos2Favorites.LJFF;
        FavoritesExternalKt.LIZ(stepChooseVideos2Favorites, new ALambdaS869S0100000_38((FavoritesSubFragmentFolderList) aLambdaS563S0200000_38.l1, 222), null, null, null);
        return stepChooseVideos2Favorites;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        int videosCount;
        ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1).onVideoMovedSuccess(((List) aLambdaS563S0200000_38.l0).size(), C19252910Ds.LIZ().LJII);
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
        FavoritesFolderInfo favoritesFolderInfo = favoritesSubFragmentVideoList.Q;
        boolean z = false;
        if (favoritesFolderInfo != null) {
            videosCount = favoritesFolderInfo.getVideosCount();
        } else {
            videosCount = 0;
        }
        if (videosCount - ((List) aLambdaS563S0200000_38.l0).size() > 0) {
            z = true;
        }
        favoritesSubFragmentVideoList.rW(z);
        return Unit.INSTANCE;
    }

    public static final Object invoke$27(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C10GE c10geLIZ = C19252910Ds.LIZ();
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
        c10geLIZ.LJI = favoritesSubFragmentVideoList.Q;
        C10GD c10gd = C10GD.LJFF;
        FavoritesExternalKt.LIZ(c10gd, new ALambdaS563S0200000_38(favoritesSubFragmentVideoList, (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l0, (List<String>) 26), AFLambdaS336S0000000_38.get$arr$(270), null, null);
        return c10gd;
    }

    public static final Object invoke$29(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C2018807ol c2018807olLIZIZ;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        FavoritesFolderInfo favoritesFolderInfo = null;
        if (fragmentActivity == null || (c2018807olLIZIZ = C10GB.LIZIZ(fragmentActivity)) == null) {
            return null;
        }
        FavoritesFolderInfo favoritesFolderInfo2 = ((C19259310Ge) aLambdaS563S0200000_38.l1).i;
        if (favoritesFolderInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
        } else {
            favoritesFolderInfo = favoritesFolderInfo2;
        }
        c2018807olLIZIZ.Yk1(favoritesFolderInfo.getId(), ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS);
        return Unit.INSTANCE;
    }

    public static final Object invoke$30(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C2018807ol c2018807olLIZIZ;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        FavoritesFolderInfo favoritesFolderInfo = null;
        if (fragmentActivity == null || (c2018807olLIZIZ = C10GB.LIZIZ(fragmentActivity)) == null) {
            return null;
        }
        FavoritesFolderInfo favoritesFolderInfo2 = ((FavoritesFolderInfoViewHolderV2) aLambdaS563S0200000_38.l1).i;
        if (favoritesFolderInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
        } else {
            favoritesFolderInfo = favoritesFolderInfo2;
        }
        c2018807olLIZIZ.Yk1(favoritesFolderInfo.getId(), ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ((DmtSettingSwitch) aLambdaS563S0200000_38.l0).setChecked(!r1.isChecked());
        C10GY c10gy = (C10GY) aLambdaS563S0200000_38.l1;
        ((DmtSettingSwitch) aLambdaS563S0200000_38.l0).isChecked();
        ImageView imageView = c10gy.o;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "网络错误").show();
        return Unit.INSTANCE;
    }

    public static final Object invoke$34(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C2018807ol c2018807olLIZIZ;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        FavoritesFolderInfo favoritesFolderInfo = null;
        if (fragmentActivity == null || (c2018807olLIZIZ = C10GB.LIZIZ(fragmentActivity)) == null) {
            return null;
        }
        FavoritesFolderInfo favoritesFolderInfo2 = ((C10GU) aLambdaS563S0200000_38.l1).g;
        if (favoritesFolderInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
        } else {
            favoritesFolderInfo = favoritesFolderInfo2;
        }
        c2018807olLIZIZ.Yk1(favoritesFolderInfo.getId(), ActionsOnFavoritesVideos.ACTION_ADD_VIDEOS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        View viewInflate = LayoutInflater.from((Context) aLambdaS563S0200000_38.l0).inflate(R.layout.__res_0x7f0d447c, (ViewGroup) null);
        FeedFamiliarEmptyGuideView feedFamiliarEmptyGuideView = (FeedFamiliarEmptyGuideView) aLambdaS563S0200000_38.l1;
        feedFamiliarEmptyGuideView.f = (DmtDefaultView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fuj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ldx);
        feedFamiliarEmptyGuideView.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.line).setVisibility(8);
        return viewInflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        if (!C1919450zwK.LIZ().getEmptyRefactorDowngraded()) {
            return RelationService.INSTANCE.recUserService().LJIIIIZZ((Context) aLambdaS563S0200000_38.l0, ((FeedFamiliarEmptyGuideView) aLambdaS563S0200000_38.l1).getRecUserConfig());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FeedFamiliarEmptyGuideViewNew feedFamiliarEmptyGuideViewNew = (FeedFamiliarEmptyGuideViewNew) aLambdaS563S0200000_38.l1;
        if (feedFamiliarEmptyGuideViewNew.e) {
            View viewLJ = feedFamiliarEmptyGuideViewNew.LJ((Context) aLambdaS563S0200000_38.l0, feedFamiliarEmptyGuideViewNew.a.LIZJ, true);
            viewLJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS563S0200000_38.l0, R.color.__res_0x7f060004));
            return viewLJ;
        }
        View viewLJ2 = feedFamiliarEmptyGuideViewNew.LJ((Context) aLambdaS563S0200000_38.l0, feedFamiliarEmptyGuideViewNew.a.LIZJ, true);
        viewLJ2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) aLambdaS563S0200000_38.l0, R.color.__res_0x7f060bcb));
        return viewLJ2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        if (!C1919450zwK.LIZ().getEmptyRefactorDowngraded()) {
            return RelationService.INSTANCE.recUserService().LJIIIIZZ((Context) aLambdaS563S0200000_38.l0, ((FeedFamiliarEmptyGuideViewNew) aLambdaS563S0200000_38.l1).getRecUserConfig());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS563S0200000_38.l0).itemView, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FollowingGroupDetailAdapter followingGroupDetailAdapter = (FollowingGroupDetailAdapter) aLambdaS563S0200000_38.l1;
        FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder = (FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS563S0200000_38.l0;
        AnonymousClass1168 anonymousClass1168 = new AnonymousClass1168();
        anonymousClass1168.LIZ = false;
        anonymousClass1168.LIZIZ = new ALambdaS477S0200000_4(followingGroupDetailAdapter, followingGroupDetailHolder, 34);
        return new C1034290cue((AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AnonymousClass1169(anonymousClass1168));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS563S0200000_38.l0).itemView, R.id._3pz_res_0x7f0ac0e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FollowingGroupDetailAdapter followingGroupDetailAdapter = (FollowingGroupDetailAdapter) aLambdaS563S0200000_38.l1;
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = followingGroupDetailAdapter.y;
        c19439810un.LIZ = true;
        return new RelationUserNameBlock((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, new C19439710um(c19439810un));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        TextView textView = ((C851400XLj) aLambdaS563S0200000_38.l1).f;
        Intrinsics.checkNotNullExpressionValue(textView, "access$getMName$p(...)");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = fragmentActivity;
        c19439810un.LIZ = false;
        return new RelationUserNameBlock(textView, null, c19439810un.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        boolean z;
        final FollowButtonCellBlock followButtonCellBlock = (FollowButtonCellBlock) aLambdaS563S0200000_38.l1;
        FollowUserButton followUserButton = followButtonCellBlock.LJIIIZ;
        final C19462310yQ c19462310yQ = (C19462310yQ) aLambdaS563S0200000_38.l0;
        C19321610bj c19321610bj = new C19321610bj() { // from class: X.10yP
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return c19462310yQ.LIZ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return c19462310yQ.LIZIZ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LJFF() {
                return c19462310yQ.LIZJ;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int getChannelId() {
                return c19462310yQ.LIZLLL;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                String str;
                C19460210y5 c19460210y5 = followButtonCellBlock.LJFF;
                if (c19460210y5 == null || (str = c19460210y5.LIZ) == null) {
                    return "";
                }
                return str;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                String str;
                C19460210y5 c19460210y5 = followButtonCellBlock.LJFF;
                if (c19460210y5 == null || (str = c19460210y5.LIZIZ) == null) {
                    return "";
                }
                return str;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(int r11, com.ss.android.ugc.aweme.profile.model.User r12) throws android.content.res.Resources.NotFoundException {
                /*
                    r10 = this;
                    java.lang.String r0 = "user"
                    r2 = r12
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    boolean r0 = r2.isUserCancelled()
                    r3 = r11
                    if (r0 != 0) goto L18
                    com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock r0 = r1
                    com.ss.android.ugc.aweme.relation.view.FollowUserButton r1 = r0.LJIIIZ
                    int r0 = r2.getFollowerStatus()
                    r1.LJIIIZ(r3, r0)
                L18:
                    com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock r0 = r1
                    T extends X.10yX r0 = r0.LJII
                    r9 = 0
                    if (r0 == 0) goto L60
                    java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r0.LIZJ
                    if (r1 == 0) goto L60
                    java.lang.String r0 = "self_follower_tab_name"
                    java.lang.Object r1 = r1.get(r0)
                L29:
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto L30
                    r9 = r1
                    java.lang.String r9 = (java.lang.String) r9
                L30:
                    X.10yQ r0 = r2
                    boolean r0 = r0.LJ
                    if (r0 == 0) goto L5e
                    com.ss.android.ugc.aweme.userservice.api.IUserService r0 = X.C556160Lkp.LIZ
                    r0.LJJJJLL()
                    X.10aK r0 = X.C19312910aK.LIZ
                    boolean r0 = r0.LIZ(r2)
                    if (r0 == 0) goto L5e
                    r8 = 1
                L44:
                    java.util.Map<java.lang.Integer, java.lang.String> r0 = X.C19460310y6.LIZ
                    java.lang.String r4 = r10.getPreviousPage()
                    java.lang.String r5 = r10.getEnterFrom()
                    java.lang.String r6 = "follow_button"
                    com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock r0 = r1
                    X.10y5 r0 = r0.LJFF
                    if (r0 == 0) goto L5c
                    boolean r7 = r0.LIZJ
                L58:
                    X.C19460310y6.LJIIIZ(r2, r3, r4, r5, r6, r7, r8, r9)
                    return
                L5c:
                    r7 = 0
                    goto L58
                L5e:
                    r8 = 0
                    goto L44
                L60:
                    r1 = r9
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19462210yP.LJ(int, com.ss.android.ugc.aweme.profile.model.User):void");
            }
        };
        C19460210y5 c19460210y5 = ((FollowButtonCellBlock) aLambdaS563S0200000_38.l1).LJFF;
        if (c19460210y5 != null) {
            z = c19460210y5.LIZJ;
        } else {
            z = false;
        }
        C19442610vF c19442610vF = new C19442610vF(followUserButton, c19321610bj, z);
        final FollowButtonCellBlock followButtonCellBlock2 = (FollowButtonCellBlock) aLambdaS563S0200000_38.l1;
        c19442610vF.f = new InterfaceC19443110vK() { // from class: X.10yO
            @Override // X.InterfaceC19443110vK
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC19443110vK
            public final void onFollowFail(Exception exc) {
            }

            @Override // X.InterfaceC19443110vK
            public final void onFollowSuccess(FollowStatus followStatus) {
            }

            @Override // X.InterfaceC19443110vK
            public final void LIZ() {
                User user;
                C19461010yD c19461010yD;
                C19460910yC c19460910yCLIZ;
                FollowButtonCellBlock followButtonCellBlock3 = followButtonCellBlock2;
                T t2 = followButtonCellBlock3.LJII;
                if (t2 != 0 && (user = t2.LIZ) != null && (c19461010yD = followButtonCellBlock3.LJ) != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
                    c19460910yCLIZ.LIZ = C19315810an.LJFF(user);
                }
            }
        };
        return c19442610vF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FollowerSearchAdapter.ViewHolder viewHolder = (FollowerSearchAdapter.ViewHolder) aLambdaS563S0200000_38.l0;
        TextView textView = viewHolder.e;
        RemarkEditViewV2 remarkEditViewV2 = viewHolder.j;
        FollowerSearchAdapter followerSearchAdapter = (FollowerSearchAdapter) aLambdaS563S0200000_38.l1;
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = followerSearchAdapter.x;
        c19439810un.LIZ = true;
        return new RelationUserNameBlock(textView, remarkEditViewV2, c19439810un.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((FollowingCleanListAdapter.FollowingCleanViewHolder) aLambdaS563S0200000_38.l0).itemView, R.id._3pz_res_0x7f0ac0e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RemarkEditViewV2 remarkEditViewV2 = ((FollowingCleanListAdapter.FollowingCleanViewHolder) aLambdaS563S0200000_38.l0).c;
        FollowingCleanListAdapter followingCleanListAdapter = (FollowingCleanListAdapter) aLambdaS563S0200000_38.l1;
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = followingCleanListAdapter.x;
        c19439810un.LIZ = true;
        return new RelationUserNameBlock((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, remarkEditViewV2, c19439810un.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        AbstractC21647719h2 abstractC21647719h2;
        Fragment fragmentYk1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        if (fragmentActivity != null && (abstractC21647719h2 = (AbstractC21647719h2) aLambdaS563S0200000_38.l1) != null && (fragmentYk1 = abstractC21647719h2.Yk1()) != null) {
            BackToHomepageTrigger backToHomepageTrigger = BackToHomepageTrigger.LIZ;
            backToHomepageTrigger.getClass();
            PopViewManager.LJIIIIZZ(fragmentYk1, new String[]{C0LNW.LIZ(backToHomepageTrigger)}, AFLambdaS336S0000000_38.get$arr$(352));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivity, fragmentYk1), backToHomepageTrigger);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$67(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C10GD c10gd = C10GD.LJFF;
        Function0<Unit> function0 = ((C1341180ktd) aLambdaS563S0200000_38.l0).LIZ;
        c10gd.getClass();
        C10GD.LJII = function0;
        FavoritesExternalKt.LIZ(c10gd, new ALambdaS869S0100000_38((C10GH) aLambdaS563S0200000_38.l1, 525), null, null, new ALambdaS553S0200000_28((C1341180ktd) aLambdaS563S0200000_38.l0, (C10GH) aLambdaS563S0200000_38.l1, 66));
        return c10gd;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19434410tv c19434410tv = (C19434410tv) aLambdaS563S0200000_38.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        List<Aweme> list = c19434410tv.e;
        c19434410tv.getClass();
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setVideoType(0);
        detailFeedParam.setTabName(C19292310Sw.LIZIZ(0));
        detailFeedParam.setFrom("from_profile_self");
        detailFeedParam.setEnterFrom("replace_music");
        detailFeedParam.setEventRefer("personal_homepage");
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(fragmentActivity);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.dataExtension(ChangeMusicDataExtension.class, list);
        detailFeedRouterBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        DuxSingleSelectionPanelView duxSingleSelectionPanelView = (DuxSingleSelectionPanelView) aLambdaS563S0200000_38.l0;
        int i = ((TabLandingModule) aLambdaS563S0200000_38.l1).i;
        if (i == -1) {
            i = 0;
        }
        duxSingleSelectionPanelView.select(i);
        PopupWindow popupWindow = ((TabLandingModule) aLambdaS563S0200000_38.l1).g;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context context = ((TabLandingModule) aLambdaS563S0200000_38.l1).LIZJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "网络错误，请重试", null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19295410Ub c19295410Ub = (C19295410Ub) aLambdaS563S0200000_38.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        View view = c19295410Ub.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view = null;
        }
        ((C19295410Ub) aLambdaS563S0200000_38.l1).LJJZ(c19295410Ub.LJJLIIIIJ(C19273910Lu.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0x)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19295410Ub c19295410Ub = (C19295410Ub) aLambdaS563S0200000_38.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        View view = c19295410Ub.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view = null;
        }
        ((C19295410Ub) aLambdaS563S0200000_38.l1).LJJZ(c19295410Ub.LJJLIIIIJ(C10RH.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0__res_0x7f0a7d3d)));
        return Unit.INSTANCE;
    }

    public static final Object invoke$76(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther = (PandaHeaderFunctionFollowOther) aLambdaS563S0200000_38.l1;
        FollowStatus followStatus = (FollowStatus) aLambdaS563S0200000_38.l0;
        pandaHeaderFunctionFollowOther.getClass();
        C10YT c10yt = new C10YT(pandaHeaderFunctionFollowOther.LJJIZ().LJFF(), pandaHeaderFunctionFollowOther.e);
        C19348710g6 c19348710g6LJJJJLL = pandaHeaderFunctionFollowOther.LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            c10yt.LJFF = C19311010a1.LIZIZ(c19348710g6LJJJJLL);
        }
        c10yt.LIZJ = "others_homepage";
        c10yt.LIZLLL = followStatus;
        return c10yt;
    }

    public static final Object invoke$77(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther = (PandaHeaderFunctionFollowOther) aLambdaS563S0200000_38.l1;
        FollowStatus followStatus = (FollowStatus) aLambdaS563S0200000_38.l0;
        pandaHeaderFunctionFollowOther.getClass();
        C19303510Xe c19303510Xe = new C19303510Xe();
        c19303510Xe.LIZ = pandaHeaderFunctionFollowOther.e;
        c19303510Xe.LIZIZ = followStatus;
        String strLJJIJL = pandaHeaderFunctionFollowOther.LJJIJL();
        Intrinsics.checkNotNullParameter(strLJJIJL, "<set-?>");
        c19303510Xe.LIZJ = strLJJIJL;
        c19303510Xe.LIZLLL = "others_homepage_follow_btn";
        return c19303510Xe.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        HashMap map = new HashMap();
        User user = ((ProfileMoreAddMateAction) aLambdaS563S0200000_38.l1).c;
        if (user == null || TextUtils.isEmpty(user.getRecommendReason())) {
            String str = ((C19348710g6) aLambdaS563S0200000_38.l0).LJJLIIIIJ;
            if (str == null) {
                str = "";
            }
            map.put("rec_reason", str);
        }
        return map;
    }

    public static final Object invoke$96(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        RecUserHorizontalUserItemView recUserHorizontalUserItemView = (RecUserHorizontalUserItemView) aLambdaS563S0200000_38.l1;
        FollowStatus followStatus = (FollowStatus) aLambdaS563S0200000_38.l0;
        C19303510Xe c19303510Xe = new C19303510Xe();
        c19303510Xe.LIZ = recUserHorizontalUserItemView.r;
        c19303510Xe.LIZIZ = followStatus;
        String str = recUserHorizontalUserItemView.y;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c19303510Xe.LIZJ = str;
        c19303510Xe.LIZLLL = "recommend_card";
        return new C19303610Xf(c19303510Xe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        return new C19357310hU(((C192285104i) aLambdaS563S0200000_38.l0).b.LJ.LJ.LJII.LJIIJJI, new ALambdaS869S0100000_38((RecUserMateCardView) aLambdaS563S0200000_38.l1, 656), "", null, 24);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        String title;
        String title2;
        if (Intrinsics.areEqual(((CloseFriendsInviteDialog) aLambdaS563S0200000_38.l1).config.getScene(), "im_online_setting") && (title2 = ImOnlineStatusPanelConfigSetting.LIZ().getTitle()) != null && title2.length() != 0) {
            title = ImOnlineStatusPanelConfigSetting.LIZ().getTitle();
        } else {
            title = "我的密友";
        }
        TextView textView = (TextView) aLambdaS563S0200000_38.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(title);
        sb.append(" · ");
        sb.append(CloseFriendsDataService.INSTANCE.getMyCfCount());
        sb.append((char) 20154);
        textView.setText(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryFlowPublishSnackBarTask canShowBySync PublishSuccessPopViewUtils.getAweme(event)?.aid = ");
        Aweme awemeLIZJ = PublishSuccessPopViewUtils.LIZJ((C16EX) aLambdaS563S0200000_38.l0);
        String aid2 = null;
        if (awemeLIZJ != null) {
            aid = awemeLIZJ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", FamiliarStoryFlowService.getAnchoredPlayAid() = ");
        sb.append(FamiliarStoryFlowService.INSTANCE.getAnchoredPlayAid());
        StringBuilderCache.release(sb);
        StoryFlowPublishSnackBarTask storyFlowPublishSnackBarTask = (StoryFlowPublishSnackBarTask) aLambdaS563S0200000_38.l1;
        Aweme awemeLIZJ2 = PublishSuccessPopViewUtils.LIZJ((C16EX) aLambdaS563S0200000_38.l0);
        if (awemeLIZJ2 != null) {
            aid2 = awemeLIZJ2.getAid();
        }
        C549160LYx.LIZ(storyFlowPublishSnackBarTask, !Intrinsics.areEqual(aid2, r2.getAnchoredPlayAid()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FavoritesApiWrapper.LIZ().subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(181), 51), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(318), 51));
        ((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1).setFavorDisposable(FavoritesApiWrapper.LJI(false, (FavoritesFolderInfo) aLambdaS563S0200000_38.l0).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1, 304), 51), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38((ChooseFavoritesFolderDialog) aLambdaS563S0200000_38.l1, 305), 51)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        LearningBaseNormalCardHolder learningBaseNormalCardHolder = (LearningBaseNormalCardHolder) aLambdaS563S0200000_38.l1;
        C1AIX c1aix = (C1AIX) aLambdaS563S0200000_38.l0;
        Context context = learningBaseNormalCardHolder.b;
        Integer numValueOf = Integer.valueOf(R.color.__res_0x7f061180);
        boolean zIsDarkMode = c1aix.isDarkMode();
        Integer numValueOf2 = Integer.valueOf(R.color.__res_0x7f06118d);
        if (zIsDarkMode) {
            numValueOf = numValueOf2;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, numValueOf.intValue()));
        float f = c1aix.LIZ().LJI;
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        return gradientDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FavoritesApiWrapper.LIZ().subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS396S0000000_38.get$arr$(182), 49), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(319), 49));
        ((ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1).setFavorDisposable(FavoritesApiWrapper.LJI(false, (FavoritesFolderInfo) aLambdaS563S0200000_38.l0).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38((ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1, 308), 49), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38((ChooseFavoritesFolderDialogV2) aLambdaS563S0200000_38.l1, 309), 49)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Long id;
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
        Function0 function0 = (Function0) aLambdaS563S0200000_38.l0;
        FavoritesFolderInfo favoritesFolderInfo = favoritesSubFragmentVideoList.Q;
        if (favoritesFolderInfo != null && (id = favoritesFolderInfo.getId()) != null) {
            FavoritesFolderApi.LJFF(FavoritesMaintainAction.MODIFY, null, Long.valueOf(id.longValue()), null, null, Boolean.valueOf(favoritesSubFragmentVideoList.isPublic()), null, null, 218).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(favoritesSubFragmentVideoList, (FavoritesSubFragmentVideoList) function0, (Function0<Unit>) 35), 56), new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(322), 56));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$25(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        int iIntValue;
        int videosCount;
        Integer value = ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1).z.b.getValue();
        boolean z = false;
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1).z.b.setValue(0);
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
        FavoritesFolderInfo favoritesFolderInfo = favoritesSubFragmentVideoList.Q;
        if (favoritesFolderInfo != null) {
            videosCount = favoritesFolderInfo.getVideosCount();
        } else {
            videosCount = 0;
        }
        if (videosCount - ((List) aLambdaS563S0200000_38.l0).size() > 0) {
            z = true;
        }
        favoritesSubFragmentVideoList.rW(z);
        ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1).onVideoMovedSuccess(((List) aLambdaS563S0200000_38.l0).size(), C19252910Ds.LIZ().LJII);
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2 = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
        FavoritesFolderInfo favoritesFolderInfo2 = favoritesSubFragmentVideoList2.Q;
        if (favoritesFolderInfo2 != null) {
            favoritesFolderInfo2.setVideosCount(favoritesFolderInfo2.getVideosCount() - iIntValue);
            favoritesSubFragmentVideoList2.RV();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Long id;
        String name;
        TextView textView;
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
        FavoritesFolderInfo favoritesFolderInfo = ((C10GE) aLambdaS563S0200000_38.l0).LJFF;
        favoritesSubFragmentVideoList.Q = favoritesFolderInfo;
        if (favoritesFolderInfo != null && (name = favoritesFolderInfo.getName()) != null) {
            FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2 = (FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1;
            Intrinsics.checkNotNullParameter(favoritesSubFragmentVideoList2, "<this>");
            FragmentActivity activity = favoritesSubFragmentVideoList2.getActivity();
            if (activity != null && (textView = (TextView) activity.findViewById(R.id._1_3_res_0x7f0ab7bb)) != null) {
                textView.setText(name);
            }
        }
        C2018807ol c2018807olLIZ = C10GB.LIZ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1);
        if (c2018807olLIZ != null) {
            FavoritesFolderInfo favoritesFolderInfo2 = ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1).Q;
            if (favoritesFolderInfo2 != null) {
                id = favoritesFolderInfo2.getId();
            } else {
                id = null;
            }
            c2018807olLIZ.Yk1(id, ActionsOnFavoritesVideos.ACTION_RENAME_FOLDER);
        }
        ((FavoritesSubFragmentVideoList) aLambdaS563S0200000_38.l1).RV();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        LearningScene scene = (LearningScene) aLambdaS563S0200000_38.l1;
        Aweme aweme = (Aweme) aLambdaS563S0200000_38.l0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme != null) {
            EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
            enterPersonalDetailEvent.LJJJJLL(scene.LIZJ, aweme);
            String str = scene.LIZIZ;
            enterPersonalDetailEvent.LIZJ = str;
            enterPersonalDetailEvent.LLIIJI = str;
            enterPersonalDetailEvent.LJJJJIZL("click");
            if (scene.LIZ == LearningScene.ID.RECOMMEND) {
                enterPersonalDetailEvent.LIZLLL("is_double_rank", "3");
            }
            enterPersonalDetailEvent.LIZLLL("inner_rank", GeckoXAdapter.INVALID_BUCKET_ID);
            enterPersonalDetailEvent.LIZLLL("outer_type", scene.LJ);
            enterPersonalDetailEvent.post();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Function1<? super Boolean, Unit> function1 = ((C10GY) aLambdaS563S0200000_38.l1).u;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(((DmtSettingSwitch) aLambdaS563S0200000_38.l0).isChecked()));
        }
        C10GY c10gy = (C10GY) aLambdaS563S0200000_38.l1;
        FavoritesFolderInfo favoritesFolderInfo = c10gy.f3888t;
        int i = !((DmtSettingSwitch) aLambdaS563S0200000_38.l0).isChecked() ? 1 : 0;
        c10gy.getClass();
        if (favoritesFolderInfo != null) {
            favoritesFolderInfo.setUserStatus(i ^ 1);
        }
        C10GY c10gy2 = (C10GY) aLambdaS563S0200000_38.l1;
        c10gy2.q2(c10gy2.f3888t);
        EventBusWrapper.post(new FavoriteFolderRefreshEvent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C10GU c10gu = (C10GU) aLambdaS563S0200000_38.l1;
        TextView textView = c10gu.b;
        if (textView != null && c10gu.e != null && textView.getWidth() + ((C10GU) aLambdaS563S0200000_38.l1).e.getWidth() + UtilityKotlinExtentionsKt.getDpInt(30) > ((C10GU) aLambdaS563S0200000_38.l1).a.getWidth()) {
            C10GU c10gu2 = (C10GU) aLambdaS563S0200000_38.l1;
            c10gu2.b.setWidth((c10gu2.a.getWidth() - ((C10GU) aLambdaS563S0200000_38.l1).e.getWidth()) - UtilityKotlinExtentionsKt.getDpInt(30));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Integer numValueOf;
        C19363210iR c19363210iR = C19363210iR.LIZIZ;
        String uid = ((User) aLambdaS563S0200000_38.l0).getUid();
        if (uid == null) {
            uid = "";
        }
        String secUid = ((User) aLambdaS563S0200000_38.l0).getSecUid();
        FamiliarFollowButtonPresenter familiarFollowButtonPresenter = (FamiliarFollowButtonPresenter) aLambdaS563S0200000_38.l1;
        String str = familiarFollowButtonPresenter.h;
        Aweme awemeLJJIJLIJ = familiarFollowButtonPresenter.LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            numValueOf = Integer.valueOf(awemeLJJIJLIJ.recallType);
        } else {
            numValueOf = null;
        }
        c19363210iR.LIZJ(new C19345410fZ(uid, secUid, str, "", numValueOf));
        ((FamiliarFollowButtonPresenter) aLambdaS563S0200000_38.l1).LJJLIIIJLJLI((User) aLambdaS563S0200000_38.l0, "delete");
        C1232390i4A c1232390i4A = new C1232390i4A((User) aLambdaS563S0200000_38.l0);
        c1232390i4A.LIZIZ = "click_button";
        EventBusWrapper.post(c1232390i4A);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032 A[PHI: r1
      0x0032: PHI (r1v2 androidx.lifecycle.LifecycleOwner) = (r1v1 androidx.lifecycle.LifecycleOwner), (r1v5 androidx.lifecycle.LifecycleOwner) binds: [B:5:0x0024, B:9:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$46(kotlin.jvm.internal.ALambdaS563S0200000_38 r5) {
        /*
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10sj r2 = r0.relationTagService()
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.bizlogic.relationtag.UserRelationTagWidget r4 = r2.LIZ(r1)
            r0 = 0
            if (r4 == 0) goto L67
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder r0 = (com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder) r0
            java.lang.Object r3 = r5.l0
            android.view.View r3 = (android.view.View) r3
            androidx.lifecycle.LifecycleOwner r1 = r0.a
            if (r1 != 0) goto L32
            android.content.Context r1 = r3.getContext()
            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L60
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            if (r1 == 0) goto L60
        L32:
            X.10si r2 = new X.10si
            r2.<init>(r1)
            com.ss.android.ugc.aweme.bizlogic.relationtag.TagType r0 = com.ss.android.ugc.aweme.bizlogic.relationtag.TagType.GRAYED
            r2.LIZIZ(r0)
            X.10iI r1 = X.C19362310iI.LIZIZ
            boolean r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.bizlogic.relationtag.TagType r0 = com.ss.android.ugc.aweme.bizlogic.relationtag.TagType.COLORFUL
        L46:
            r2.LIZJ(r0)
            boolean r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.bizlogic.relationtag.TagType r0 = com.ss.android.ugc.aweme.bizlogic.relationtag.TagType.COLORFUL
        L51:
            r2.LIZ(r0)
            r0 = 2131398530(0x7f0a8f82, float:1.841786E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r4.LJIIJJI(r2, r0)
        L60:
            return r4
        L61:
            com.ss.android.ugc.aweme.bizlogic.relationtag.TagType r0 = com.ss.android.ugc.aweme.bizlogic.relationtag.TagType.INVISIBLE
            goto L51
        L64:
            com.ss.android.ugc.aweme.bizlogic.relationtag.TagType r0 = com.ss.android.ugc.aweme.bizlogic.relationtag.TagType.INVISIBLE
            goto L46
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS563S0200000_38.invoke$46(kotlin.jvm.internal.ALambdaS563S0200000_38):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.ies.dmt.ui.widget.DmtStatusView] */
    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        InterfaceC1025050cfk interfaceC1025050cfk;
        FeedFamiliarFragment feedFamiliarFragment = (FeedFamiliarFragment) aLambdaS563S0200000_38.l1;
        if (feedFamiliarFragment.D == null) {
            FamiliarFeedStatusViewInflate familiarFeedStatusViewInflate = (FamiliarFeedStatusViewInflate) aLambdaS563S0200000_38.l0;
            Context contextRequireContext = feedFamiliarFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            FeedFamiliarFragment feedFamiliarFragment2 = (FeedFamiliarFragment) aLambdaS563S0200000_38.l1;
            ?? IV = feedFamiliarFragment2.IV(true);
            familiarFeedStatusViewInflate.getClass();
            C565930M1k c565930M1kLIZ = IV;
            if (IV == 0) {
                c565930M1kLIZ = familiarFeedStatusViewInflate.LIZ(contextRequireContext, true, false);
            }
            C19333310dc c19333310dc = new C19333310dc();
            c19333310dc.LIZ = feedFamiliarFragment2;
            c19333310dc.LIZIZ = "homepage_familiar";
            c19333310dc.LIZJ = "homepage_familiar";
            if (C01B6.LIZ()) {
                FeedFamiliarEmptyGuideViewNew feedFamiliarEmptyGuideViewNew = new FeedFamiliarEmptyGuideViewNew(contextRequireContext, c19333310dc);
                DmtStatusView.Builder builderNewBuilder = c565930M1kLIZ.newBuilder();
                if (builderNewBuilder != null) {
                    builderNewBuilder.setEmptyView(feedFamiliarEmptyGuideViewNew);
                }
                c565930M1kLIZ.setBuilder(builderNewBuilder);
                interfaceC1025050cfk = feedFamiliarEmptyGuideViewNew;
            } else {
                FeedFamiliarEmptyGuideView feedFamiliarEmptyGuideView = new FeedFamiliarEmptyGuideView(contextRequireContext, c19333310dc);
                DmtStatusView.Builder builderNewBuilder2 = c565930M1kLIZ.newBuilder();
                if (builderNewBuilder2 != null) {
                    builderNewBuilder2.setEmptyView(feedFamiliarEmptyGuideView);
                }
                c565930M1kLIZ.setBuilder(builderNewBuilder2);
                interfaceC1025050cfk = feedFamiliarEmptyGuideView;
            }
            feedFamiliarFragment.D = interfaceC1025050cfk;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Context context;
        FollowerSearchAdapter followerSearchAdapter = (FollowerSearchAdapter) aLambdaS563S0200000_38.l1;
        User user = (User) aLambdaS563S0200000_38.l0;
        followerSearchAdapter.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", followerSearchAdapter.B.LIZ);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter", "com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter", "tryRemoveFollower", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        Object obj = followerSearchAdapter.x;
        if ((obj instanceof Context) && (context = (Context) obj) != null && !NetworkUtils.isNetworkAvailable(context)) {
            DuxToast.showText(context, R.string.network_unavailable);
        } else {
            C19512111Fk.LIZIZ.removeFollower(followerSearchAdapter.x, user.getUid(), user.getSecUid(), new AConsumerS115S0100000_28(user, 45), new Consumer() { // from class: X.02Rx
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    Throwable th = (Throwable) obj2;
                    if (th instanceof ApiServerException) {
                        C819590Vyk.LIZLLL(AppContextManager.INSTANCE.getApplicationContext(), (ApiServerException) th);
                    } else {
                        CrashlyticsWrapper.logException(th);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Context context;
        SelfFollowerListAdapter selfFollowerListAdapter = (SelfFollowerListAdapter) aLambdaS563S0200000_38.l1;
        User user = (User) aLambdaS563S0200000_38.l0;
        selfFollowerListAdapter.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "fans");
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("previous_page", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("remove_fans", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter", "com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter", "tryRemoveFollower", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        Object obj = selfFollowerListAdapter.y;
        if ((obj instanceof Context) && (context = (Context) obj) != null && !NetworkUtils.isNetworkAvailable(context)) {
            DuxToast.showText(context, R.string.network_unavailable);
        } else {
            C19512111Fk.LIZIZ.removeFollowerDelegate(selfFollowerListAdapter.y, user, new AConsumerS125S0100000_38(user, 80), new AConsumerS125S0100000_38(user, 81));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        TagType tagType;
        TagType tagType2;
        TagType tagType3;
        if (((LikeUsersViewHolder) aLambdaS563S0200000_38.l1).a != null) {
            InterfaceC19427010sj interfaceC19427010sjRelationTagService = RelationService.INSTANCE.relationTagService();
            Context context = ((View) aLambdaS563S0200000_38.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UserRelationTagWidget userRelationTagWidgetLIZ = interfaceC19427010sjRelationTagService.LIZ(context);
            if (userRelationTagWidgetLIZ != null) {
                LikeUsersViewHolder likeUsersViewHolder = (LikeUsersViewHolder) aLambdaS563S0200000_38.l1;
                View view = (View) aLambdaS563S0200000_38.l0;
                C19426910si c19426910si = new C19426910si(likeUsersViewHolder.a);
                C19362310iI c19362310iI = C19362310iI.LIZIZ;
                if (c19362310iI.LJIIIIZZ()) {
                    tagType = TagType.COLORFUL;
                } else {
                    tagType = TagType.GRAYED;
                }
                c19426910si.LIZIZ(tagType);
                if (c19362310iI.LJIIIIZZ()) {
                    tagType2 = TagType.COLORFUL;
                } else {
                    tagType2 = TagType.GRAYED;
                }
                c19426910si.LIZJ(tagType2);
                if (c19362310iI.LJIIIIZZ()) {
                    tagType3 = TagType.COLORFUL;
                } else {
                    tagType3 = TagType.INVISIBLE;
                }
                c19426910si.LIZ(tagType3);
                userRelationTagWidgetLIZ.LJIIJJI(c19426910si, (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vxj));
                return userRelationTagWidgetLIZ;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ArrayList arrayList = new ArrayList();
        List<C19244810Ap> listLLLILZJ = ((C10AG) aLambdaS563S0200000_38.l0).LLLILZJ();
        if (listLLLILZJ != null) {
            int size = listLLLILZJ.size();
            for (int i = 0; i < size; i++) {
                if (listLLLILZJ.get(i).LJII() == PadChannelCardDataType.AWEME.getValue()) {
                    Object objLIZJ = listLLLILZJ.get(i).LIZJ();
                    if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                        arrayList.add(objLIZJ);
                    }
                }
            }
        }
        String str = ((GridNormalSection) aLambdaS563S0200000_38.l1).getMPageKey().LIZ;
        String mSectionId = ((GridNormalSection) aLambdaS563S0200000_38.l1).getMSectionId();
        if (mSectionId == null) {
            mSectionId = "";
        }
        return new C10BG(arrayList, str, mSectionId, ((GridNormalSection) aLambdaS563S0200000_38.l1).getMSectionCardOffset());
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        ArrayList arrayList = new ArrayList();
        List<C19244810Ap> listLLLILZJ = ((C10AG) aLambdaS563S0200000_38.l0).LLLILZJ();
        if (listLLLILZJ != null) {
            int size = listLLLILZJ.size();
            for (int i = 0; i < size; i++) {
                if (listLLLILZJ.get(i).LJII() == PadChannelCardDataType.AWEME.getValue()) {
                    Object objLIZJ = listLLLILZJ.get(i).LIZJ();
                    if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                        arrayList.add(objLIZJ);
                    }
                }
            }
        }
        String str = ((PadChannelMultiRowGridSection) aLambdaS563S0200000_38.l1).getMPageKey().LIZ;
        String mSectionId = ((PadChannelMultiRowGridSection) aLambdaS563S0200000_38.l1).getMSectionId();
        if (mSectionId == null) {
            mSectionId = "";
        }
        return new C10BG(arrayList, str, mSectionId, ((PadChannelMultiRowGridSection) aLambdaS563S0200000_38.l1).getMSectionCardOffset());
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19295410Ub c19295410Ub = (C19295410Ub) aLambdaS563S0200000_38.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS563S0200000_38.l0;
        View view = c19295410Ub.d;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
            view = null;
        }
        ((C19295410Ub) aLambdaS563S0200000_38.l1).LJJZ(c19295410Ub.LJJLIIIIJ(C11A8.class, fragmentActivity, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s03)));
        C19295410Ub c19295410Ub2 = (C19295410Ub) aLambdaS563S0200000_38.l1;
        FragmentActivity fragmentActivity2 = (FragmentActivity) aLambdaS563S0200000_38.l0;
        View view3 = c19295410Ub2.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPandaView");
        } else {
            view2 = view3;
        }
        ((C19295410Ub) aLambdaS563S0200000_38.l1).LJJZ(c19295410Ub2.LJJLIIIIJ(PandaShopEntrance.class, fragmentActivity2, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s1j)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        int i;
        C1AVR c1avrLJIILL = C1AVY.b.LJIILL((User) aLambdaS563S0200000_38.l0);
        C1AVS c1avs = c1avrLJIILL.LIZLLL;
        if (c1avs == null) {
            UserVirtualCharacterStruct userVirtualCharacterStruct = c1avrLJIILL.LIZ;
            if (userVirtualCharacterStruct != null) {
                i = (int) userVirtualCharacterStruct.version;
            } else {
                i = -1;
            }
        } else {
            i = c1avs.LIZJ;
        }
        ((ICloneXApi) CloneXProfileApiService.LIZ.getValue()).closeEmotion(i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS485S0200000_12((User) aLambdaS563S0200000_38.l0, (FragmentActivity) aLambdaS563S0200000_38.l1, 255), 115), new AConsumerS125S0100000_38((Function1) AFLambdaS393S0000000_35.get$arr$(59), 115));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FragmentActivity activity;
        ((View) aLambdaS563S0200000_38.l0).getParent().requestDisallowInterceptTouchEvent(true);
        final C1006730cCC c1006730cCC = (C1006730cCC) aLambdaS563S0200000_38.l1;
        c1006730cCC.getClass();
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && (activity = c1006730cCC.LIZ.getFragment().getActivity()) != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            final BreakPointUpdate breakPointUpdate = new BreakPointUpdate(1, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null));
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) activity);
            breakPointConfig.setOrientation(3);
            c1006730cCC.LJI = DuxWindowAdaptManager.LIZ(breakPointConfig, new OnBreakPointChangeListener() { // from class: X.10CX
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    if (Intrinsics.areEqual(breakPointUpdate, windowSizeWithPageSize)) {
                        return;
                    }
                    C1006730cCC c1006730cCC2 = c1006730cCC;
                    NearbyC2LPPanel nearbyC2LPPanel = c1006730cCC2.LJFF;
                    if (nearbyC2LPPanel != null) {
                        nearbyC2LPPanel.LIZIZ();
                    }
                    DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                    Observer<BreakPointUpdate> observer = c1006730cCC2.LJI;
                    duxWindowAdaptManager.getClass();
                    DuxWindowAdaptManager.LJIJ(observer);
                    c1006730cCC2.LJI = null;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$97(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        boolean z;
        LifecycleOwner lifecycleOwner;
        RecUserHorizontalUserItemView recUserHorizontalUserItemView = (RecUserHorizontalUserItemView) aLambdaS563S0200000_38.l1;
        FollowStatus followStatus = (FollowStatus) aLambdaS563S0200000_38.l0;
        recUserHorizontalUserItemView.getClass();
        C10YT c10yt = new C10YT(recUserHorizontalUserItemView.getContext(), recUserHorizontalUserItemView.r);
        c10yt.LIZJ = recUserHorizontalUserItemView.y;
        if (recUserHorizontalUserItemView.getRecUserViewModel().f.LIZJ() == 0) {
            z = true;
        } else {
            z = false;
        }
        c10yt.LJFF = z;
        RecommendScene recommendScene = RecommendScene.VERTICAL;
        c10yt.LIZLLL = followStatus;
        c10yt.LJ = recUserHorizontalUserItemView.w;
        Object context = recUserHorizontalUserItemView.getContext();
        if (context instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) context;
        } else {
            lifecycleOwner = null;
        }
        c10yt.LJI = lifecycleOwner;
        return c10yt;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegate = (SelfFollowingListRecUserDelegate) aLambdaS563S0200000_38.l1;
        C2121408Cr c2121408Cr = (C2121408Cr) aLambdaS563S0200000_38.l0;
        C19320110bU c19320110bU = new C19320110bU();
        c19320110bU.LIZIZ(C102Z.LIZ);
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        builder.LIZ = "following";
        builder.LJJ = 44;
        builder.LJIIJ = 34;
        builder.LIZJ(builder.LIZJ);
        AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(412);
        Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_25, "<set-?>");
        builder.LJIIL = aFLambdaS323S0000000_25;
        AFLambdaS323S0000000_25 aFLambdaS323S0000000_252 = AFLambdaS323S0000000_25.get$arr$(413);
        Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_252, "<set-?>");
        builder.LJIIJJI = aFLambdaS323S0000000_252;
        AFLambdaS323S0000000_25 aFLambdaS323S0000000_253 = AFLambdaS323S0000000_25.get$arr$(414);
        Intrinsics.checkNotNullParameter(aFLambdaS323S0000000_253, "<set-?>");
        builder.LJIILIIL = aFLambdaS323S0000000_253;
        c19320110bU.LIZLLL = new RelationItemViewMobParams(builder);
        RelationAdapterConfig.Builder builder2 = new RelationAdapterConfig.Builder();
        builder2.LJIIL = new C105K(selfFollowingListRecUserDelegate.LJ, R.layout.__res_0x7f0d1e78, R.layout.__res_0x7f0d1e78, R.drawable.__res_0x7f08520a);
        C19320310bW c19320310bW = C19320310bW.LIZ;
        Intrinsics.checkNotNullParameter(c19320310bW, "<set-?>");
        builder2.LJIILJJIL = c19320310bW;
        builder2.LJIIIIZZ = false;
        builder2.LJFF = AFLambdaS336S0000000_38.get$arr$(637);
        C19323410c1 c19323410c1 = new C19323410c1();
        C19321110be c19321110be = new C19321110be();
        c19321110be.LIZIZ = false;
        c19323410c1.LJI = new RelationActionConfig(c19321110be);
        builder2.LIZLLL = new C19322910bw(c19323410c1);
        c19320110bU.LJ = new RelationAdapterConfig(builder2);
        RecUserModelConfig.Builder builder3 = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZIZ(RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey());
        c19326610cX.LJIIJ = "following";
        c19326610cX.LIZ = 20;
        c19326610cX.LIZIZ = 44;
        builder3.LIZ = new C19326710cY(c19326610cX);
        builder3.LJ = true;
        builder3.LJFF = new C102G(false);
        builder3.LJIIIZ = c2121408Cr.LIZLLL;
        c19320110bU.LJFF = builder3.LIZ();
        return c19320110bU.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        User user;
        MateRelationStructData mateRelation;
        boolean z;
        User user2;
        MateRelationStructData mateRelation2;
        boolean z2;
        MateStateCacheWriteParams mateStateCacheWriteParams = (MateStateCacheWriteParams) aLambdaS563S0200000_38.l1;
        if (mateStateCacheWriteParams.LIZLLL) {
            Lazy lazy = MateDataServiceImpl.LIZ;
            List<C103M> list = mateStateCacheWriteParams.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C103M c103m : list) {
                Integer num = c103m.LIZLLL;
                if (num == null ? !((user = c103m.LIZJ) == null || (mateRelation = user.getMateRelation()) == null || mateRelation.getMateApplyForward() != 1) : num.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (num == null ? !((user2 = c103m.LIZJ) == null || (mateRelation2 = user2.getMateRelation()) == null || mateRelation2.getMateApplyReverse() != 1) : num.intValue() == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList.add(new C103N(c103m.LIZ, c103m.LIZIZ, z, z2, c103m.LIZJ));
            }
            MateDataServiceImpl.LIZ(new C103O(arrayList, mateStateCacheWriteParams.LIZJ, new C379720Env(new Bundle())));
        }
        Function0 function0 = (Function0) aLambdaS563S0200000_38.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C104F c104fLJIILL = C19362310iI.LIZIZ.LJIILL();
        List list = (List) aLambdaS563S0200000_38.l0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String uid = ((User) it.next()).getUid();
            if (uid != null) {
                arrayList.add(uid);
            }
        }
        c104fLJIILL.LIZ(new C03WM(7, arrayList)).subscribe();
        List<User> list2 = (List) aLambdaS563S0200000_38.l0;
        MateMultiUserPagerView mateMultiUserPagerView = (MateMultiUserPagerView) aLambdaS563S0200000_38.l1;
        for (User user : list2) {
            Set<String> set = mateMultiUserPagerView.l;
            String uid2 = user.getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            if (set.add(uid2)) {
                C19362310iI.LIZIZ.LJJIFFI().LIZ(C19325210cJ.LIZJ(mateMultiUserPagerView.j, user, new ALambdaS511S0200000_38(user, mateMultiUserPagerView, 5)), AFLambdaS327S0000000_29.get$arr$(382));
                FamiliarFeedMateCardProvider familiarFeedMateCardProvider = FamiliarFeedMateCardProvider.LIZ;
                String uid3 = user.getUid();
                if (uid3 != null) {
                    FamiliarFeedMateCardProvider.LIZIZ.add(uid3);
                }
                FamiliarFeedMateListProvider familiarFeedMateListProvider = FamiliarFeedMateListProvider.LIZ;
                String uid4 = user.getUid();
                if (uid4 != null) {
                    FamiliarFeedMateListProvider.LIZIZ.add(uid4);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS563S0200000_38 r8) {
        /*
            java.lang.Object r5 = r8.l0
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams r5 = (com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams) r5
            if (r5 == 0) goto L30
            java.lang.Object r2 = r8.l1
            com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager r2 = (com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager) r2
            r2.getClass()
            boolean r0 = r5.LJI
            if (r0 == 0) goto Lb3
            com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl.LIZ
            androidx.fragment.app.Fragment r0 = r0.LJIJ()
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            r7 = 0
            if (r0 == 0) goto L24
            androidx.fragment.app.FragmentManager r4 = r0.getChildFragmentManager()
            if (r4 != 0) goto L33
        L24:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L30
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            androidx.fragment.app.FragmentManager r4 = r1.getSupportFragmentManager()
            if (r4 != 0) goto L33
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            X.0i6u r0 = r2.LIZIZ
            X.10Lm r6 = r2.LIZJ
            r0.getClass()
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.1477 r8 = X.AnonymousClass1477.a
            com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel r1 = X.AnonymousClass1477.n
            if (r1 == 0) goto L53
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.LIZ
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r0.getSecUid()
        L4d:
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$ShareFeedStatus r0 = r1.bl1(r0)
            if (r0 != 0) goto L55
        L53:
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$ShareFeedStatus r0 = com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams.ShareFeedStatus.GAMING
        L55:
            java.lang.String r1 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.LIZLLL = r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.LIZ
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams$TargetUserType r0 = X.AnonymousClass1477.LJFF(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r5.LIZIZ = r0
            X.10Lq r3 = new X.10Lq
            r3.<init>()
            com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareRoomParams r2 = X.AnonymousClass1477.u
            X.1478 r0 = X.AnonymousClass1477.f4144t
            if (r0 == 0) goto Laf
            java.lang.String r1 = r0.LJJII()
        L76:
            if (r2 == 0) goto Lad
            java.lang.String r0 = r2.getEnterFrom()
        L7c:
            r3.LIZ = r0
            if (r2 == 0) goto Lab
            java.lang.String r0 = r2.getEnterFromMerge()
        L84:
            r3.LJI = r0
            if (r2 == 0) goto L8c
            java.lang.String r7 = r2.getEnterMethod()
        L8c:
            r3.LJII = r7
            r3.LIZJ = r1
            java.lang.String r0 = r8.LJ()
            r3.LIZLLL = r0
            java.lang.String r0 = "click"
            r3.LJIIIIZZ = r0
            java.lang.String r0 = "call"
            r3.LJFF = r0
            r5.LJ = r3
            com.ss.android.ugc.aweme.feedliveshare.dialog.FlsAwemeSearchDialog r1 = new com.ss.android.ugc.aweme.feedliveshare.dialog.FlsAwemeSearchDialog
            r1.<init>(r5, r6)
            java.lang.String r0 = "AwemeSearchDialog"
            r1.show(r4, r0)
            goto L30
        Lab:
            r0 = r7
            goto L84
        Lad:
            r0 = r7
            goto L7c
        Laf:
            r1 = r7
            goto L76
        Lb1:
            r0 = r7
            goto L4d
        Lb3:
            X.0i6u r0 = r2.LIZIZ
            r0.LIZ()
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS563S0200000_38.invoke$48(kotlin.jvm.internal.ALambdaS563S0200000_38):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FragmentManager supportFragmentManager;
        String strLJJII;
        String enterFrom;
        String enterFromMerge;
        C19265110Ik c19265110Ik = (C19265110Ik) aLambdaS563S0200000_38.l0;
        if (c19265110Ik != null) {
            FeedShareActionManager feedShareActionManager = (FeedShareActionManager) aLambdaS563S0200000_38.l1;
            feedShareActionManager.getClass();
            Fragment fragmentLJIJ = FeedVoipShareServiceImpl.LIZ.LJIJ();
            Activity topActivity = ActivityStack.getTopActivity();
            String enterMethod = null;
            if ((fragmentLJIJ != null && (supportFragmentManager = fragmentLJIJ.getChildFragmentManager()) != null) || ((topActivity instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) topActivity).getSupportFragmentManager()) != null)) {
                C1234090i6u c1234090i6u = feedShareActionManager.LIZIZ;
                C19273110Lm listener = feedShareActionManager.LIZJ;
                c1234090i6u.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                C19273510Lq c19273510Lq = new C19273510Lq();
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                FeedShareRoomParams feedShareRoomParams = AnonymousClass1477.u;
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    strLJJII = anonymousClass1478.LJJII();
                } else {
                    strLJJII = null;
                }
                if (feedShareRoomParams != null) {
                    enterFrom = feedShareRoomParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                c19273510Lq.LIZ = enterFrom;
                if (feedShareRoomParams != null) {
                    enterFromMerge = feedShareRoomParams.getEnterFromMerge();
                } else {
                    enterFromMerge = null;
                }
                c19273510Lq.LJI = enterFromMerge;
                if (feedShareRoomParams != null) {
                    enterMethod = feedShareRoomParams.getEnterMethod();
                }
                c19273510Lq.LJII = enterMethod;
                c19273510Lq.LIZJ = strLJJII;
                c19273510Lq.LIZLLL = anonymousClass1477.LJ();
                c19273510Lq.LJIIIIZZ = "click";
                c19273510Lq.LJFF = "call";
                c19265110Ik.LIZLLL = c19273510Lq;
                new FlsChallengeDetailListDialog(c19265110Ik, listener).show(supportFragmentManager, "ChallengeDetailListDialog");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        FragmentManager supportFragmentManager;
        String strLJJII;
        String enterFrom;
        String enterFromMerge;
        C19273410Lp c19273410Lp = (C19273410Lp) aLambdaS563S0200000_38.l0;
        if (c19273410Lp != null && !c19273410Lp.LIZJ) {
            c19273410Lp.LIZJ = true;
        } else {
            ((FeedShareActionManager) aLambdaS563S0200000_38.l1).getClass();
            Fragment fragmentLJIJ = FeedVoipShareServiceImpl.LIZ.LJIJ();
            Activity topActivity = ActivityStack.getTopActivity();
            String enterMethod = null;
            if ((fragmentLJIJ != null && (supportFragmentManager = fragmentLJIJ.getChildFragmentManager()) != null) || ((topActivity instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) topActivity).getSupportFragmentManager()) != null)) {
                FeedShareActionManager feedShareActionManager = (FeedShareActionManager) aLambdaS563S0200000_38.l1;
                C1234090i6u c1234090i6u = feedShareActionManager.LIZIZ;
                C19273410Lp c19273410Lp2 = (C19273410Lp) aLambdaS563S0200000_38.l0;
                C19273110Lm listener = feedShareActionManager.LIZJ;
                c1234090i6u.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (c19273410Lp2 != null) {
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    FeedShareRoomParams feedShareRoomParams = AnonymousClass1477.u;
                    AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                    if (anonymousClass1478 != null) {
                        strLJJII = anonymousClass1478.LJJII();
                    } else {
                        strLJJII = null;
                    }
                    C19273510Lq c19273510Lq = new C19273510Lq();
                    if (feedShareRoomParams != null) {
                        enterFrom = feedShareRoomParams.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    c19273510Lq.LIZ = enterFrom;
                    if (feedShareRoomParams != null) {
                        enterFromMerge = feedShareRoomParams.getEnterFromMerge();
                    } else {
                        enterFromMerge = null;
                    }
                    c19273510Lq.LJI = enterFromMerge;
                    if (feedShareRoomParams != null) {
                        enterMethod = feedShareRoomParams.getEnterMethod();
                    }
                    c19273510Lq.LJII = enterMethod;
                    c19273510Lq.LIZJ = strLJJII;
                    c19273510Lq.LIZLLL = anonymousClass1477.LJ();
                    c19273510Lq.LJIIIIZZ = "click";
                    c19273510Lq.LJFF = "call";
                    c19273410Lp2.LIZIZ = c19273510Lq;
                    MixStruct mixStruct = c19273410Lp2.LIZ;
                    if (mixStruct != null) {
                        new FlsMediaDetailListDialog(mixStruct, c19273410Lp2.LIZIZ, listener).show(supportFragmentManager, "MediaListPanelDialog");
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        int tabsMarginTop;
        ProfileSubTabLayout profileSubTabLayout;
        int measuredHeight;
        int height;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        CollectTabParentFragment collectTabParentFragment = (CollectTabParentFragment) aLambdaS563S0200000_38.l1;
        C10UV c10uv = collectTabParentFragment.M;
        if (c10uv != null) {
            tabsMarginTop = c10uv.getTabsMarginTop();
        } else {
            int[] iArr = new int[2];
            ProfileSubTabLayout profileSubTabLayout2 = collectTabParentFragment.B;
            if (profileSubTabLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(profileSubTabLayout2, iArr);
            }
            tabsMarginTop = iArr[1];
        }
        ((CollectTabParentFragment) aLambdaS563S0200000_38.l1).JV().LJIILJJIL = tabsMarginTop;
        int bottomHeight = 0;
        if ((C01AW.LIZ || (C19274310Ly.LIZ() && (((CollectTabParentFragment) aLambdaS563S0200000_38.l1).getContext() instanceof ProfileIndividualCollectionActivity))) && (profileSubTabLayout = ((CollectTabParentFragment) aLambdaS563S0200000_38.l1).B) != null) {
            measuredHeight = profileSubTabLayout.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        FragmentActivity activity = ((CollectTabParentFragment) aLambdaS563S0200000_38.l1).getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content);
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr2);
            height = iArr2[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        ViewGroup viewGroup = ((CollectTabParentFragment) aLambdaS563S0200000_38.l1).z;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                int iLIZLLL = ((height - tabsMarginTop) - measuredHeight) - C1214150hak.LIZLLL(((CollectTabParentFragment) aLambdaS563S0200000_38.l1).z);
                CollectSubTabScrollView collectSubTabScrollView = ((CollectTabParentFragment) aLambdaS563S0200000_38.l1).C;
                if (collectSubTabScrollView != null) {
                    bottomHeight = collectSubTabScrollView.getBottomHeight();
                }
                layoutParams.height = iLIZLLL - bottomHeight;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        Boolean boolValueOf;
        int measuredHeight;
        int height;
        int tabsMarginTop;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int tabsMarginTop2;
        C19281410Or c19281410Or = (C19281410Or) aLambdaS563S0200000_38.l1;
        C19281510Os c19281510Os = c19281410Or.o;
        int bottomHeight = 0;
        if (c19281510Os != null) {
            C10UV c10uv = c19281410Or.s;
            if (c10uv != null) {
                tabsMarginTop2 = c10uv.getTabsMarginTop();
            } else {
                tabsMarginTop2 = 0;
            }
            c19281510Os.LJIIJ = tabsMarginTop2;
        }
        C0CZI c0czi = ((C19281410Or) aLambdaS563S0200000_38.l1).f3911m;
        if (c0czi != null) {
            boolValueOf = Boolean.valueOf(c0czi.LIZ);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            measuredHeight = ((C19281410Or) aLambdaS563S0200000_38.l1)._$_findCachedViewById(R.id.zcz).getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        FragmentActivity activity = ((C19281410Or) aLambdaS563S0200000_38.l1).getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content)) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
            height = iArr[1] + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
        } else {
            height = 0;
        }
        C10UV c10uv2 = ((C19281410Or) aLambdaS563S0200000_38.l1).s;
        if (c10uv2 != null) {
            tabsMarginTop = c10uv2.getTabsMarginTop();
        } else {
            tabsMarginTop = 0;
        }
        int iLIZLLL = ((height - tabsMarginTop) - measuredHeight) - C1214150hak.LIZLLL(((C19281410Or) aLambdaS563S0200000_38.l1)._$_findCachedViewById(R.id.i7z));
        ProfileSubTabScrollView profileSubTabScrollView = ((C19281410Or) aLambdaS563S0200000_38.l1).q;
        if (profileSubTabScrollView != null) {
            bottomHeight = profileSubTabScrollView.getBottomHeight();
        }
        View view_$_findCachedViewById = ((C19281410Or) aLambdaS563S0200000_38.l1)._$_findCachedViewById(R.id.i7z);
        ViewGroup.LayoutParams layoutParams = ((C19281410Or) aLambdaS563S0200000_38.l1)._$_findCachedViewById(R.id.i7z).getLayoutParams();
        layoutParams.height = iLIZLLL - bottomHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS563S0200000_38 aLambdaS563S0200000_38) {
        C19325310cK c19325310cK = (C19325310cK) aLambdaS563S0200000_38.l1;
        QContext qContext = (QContext) aLambdaS563S0200000_38.l0;
        C19320110bU c19320110bU = new C19320110bU();
        c19320110bU.LIZLLL = (RelationItemViewMobParams) c19325310cK.LJ.getValue();
        RelationAdapterConfig.Builder builder = new RelationAdapterConfig.Builder();
        builder.LIZ = qContext.getFragment();
        C105W c105w = new C105W();
        c105w.LIZ = true;
        builder.LIZIZ = new C105V(c105w);
        C105U c105u = new C105U();
        c105u.LIZ = true;
        c105u.LIZIZ = UnitUtils.dp2px(56.0d);
        builder.LIZJ = new C105O(c105u);
        C19323410c1 c19323410c1 = new C19323410c1();
        c19323410c1.LIZ = qContext.getFragment();
        C19323710c4 c19323710c4 = new C19323710c4();
        c19323710c4.LIZ = UnitUtils.dp2px(58.0d);
        c19323710c4.LIZJ = UnitUtils.dp2px(56.0d);
        float f = 21;
        c19323710c4.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        c19323410c1.LIZLLL = new C19324110c8(c19323710c4);
        C105W c105w2 = new C105W();
        c105w2.LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        builder.LIZIZ = new C105V(c105w2);
        C19323610c3 c19323610c3 = new C19323610c3();
        Map<String, Boolean> map = c19325310cK.LIZIZ;
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        c19323610c3.LIZLLL = map;
        c19323610c3.LIZ = 16;
        c19323410c1.LJ = new C19323910c6(c19323610c3);
        C19323810c5 c19323810c5 = new C19323810c5();
        c19323810c5.LIZ = 14;
        c19323410c1.LJFF = new C19324010c7(c19323810c5);
        builder.LIZLLL = new C19322910bw(c19323410c1);
        c19320110bU.LJ = new RelationAdapterConfig(builder);
        RecUserModelConfig.Builder builder2 = new RecUserModelConfig.Builder();
        builder2.LIZIZ((C19326710cY) c19325310cK.LIZLLL.getValue());
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(418);
        Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "<set-?>");
        builder2.LIZJ = aFLambdaS353S0000000_1;
        builder2.LJII = new C1758920vlP("interact_notice");
        builder2.LIZIZ = true;
        builder2.LJIIJ = "rec_user_shared_key_notice";
        c19320110bU.LJFF = builder2.LIZ();
        RecUserExitConfig.Builder builder3 = new RecUserExitConfig.Builder();
        AFLambdaS336S0000000_38 aFLambdaS336S0000000_38 = AFLambdaS336S0000000_38.get$arr$(708);
        Intrinsics.checkNotNullParameter(aFLambdaS336S0000000_38, "<set-?>");
        builder3.LIZIZ = aFLambdaS336S0000000_38;
        c19320110bU.LJI = builder3.LIZ();
        return c19320110bU.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$51(kotlin.jvm.internal.ALambdaS563S0200000_38 r9) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS563S0200000_38.invoke$51(kotlin.jvm.internal.ALambdaS563S0200000_38):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FollowButtonCellBlock followButtonCellBlock, C19462310yQ c19462310yQ, int i) {
        super(0);
        this.$t = i;
        this.l1 = followButtonCellBlock;
        this.l0 = c19462310yQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RelationActionLayout relationActionLayout, FollowStatus followStatus, int i) {
        super(0);
        this.$t = i;
        this.l1 = relationActionLayout;
        this.l0 = followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS563S0200000_38(FavoritesSubFragmentVideoList favoritesSubFragmentVideoList, FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = favoritesSubFragmentVideoList;
        this.l0 = favoritesSubFragmentVideoList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FavoritesSubFragmentFolderList favoritesSubFragmentFolderList, C10GE c10ge, int i) {
        super(0);
        this.$t = i;
        this.l1 = favoritesSubFragmentFolderList;
        this.l0 = c10ge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecUserMateCardView recUserMateCardView, C192285104i c192285104i, int i) {
        super(0);
        this.$t = i;
        this.l1 = recUserMateCardView;
        this.l0 = c192285104i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(FavoritesListSubFragment favoritesListSubFragment, C10GE c10ge, int i) {
        super(0);
        this.$t = i;
        this.l1 = favoritesListSubFragment;
        this.l0 = c10ge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(RecUserVMWrapper recUserVMWrapper, IRecUserDataPreloadScene iRecUserDataPreloadScene, int i) {
        super(0);
        this.$t = i;
        this.l1 = recUserVMWrapper;
        this.l0 = iRecUserDataPreloadScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS563S0200000_38(MyPandaFragment myPandaFragment, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = myPandaFragment;
        this.l0 = user;
    }
}
