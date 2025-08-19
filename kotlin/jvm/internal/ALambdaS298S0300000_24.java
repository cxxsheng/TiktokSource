package kotlin.jvm.internal;

import X.AbstractC1040350d4Q;
import X.AbstractC1049180dIf;
import X.AbstractC1053660dPt;
import X.AbstractC1055390dSg;
import X.C015O;
import X.C03B7;
import X.C03EH;
import X.C0LNP;
import X.C1025120cfr;
import X.C1027220cjF;
import X.C1032030cr0;
import X.C1035830cx8;
import X.C1036530cyG;
import X.C1037100czB;
import X.C1037380czd;
import X.C1037960d0Z;
import X.C1038060d0j;
import X.C1038140d0r;
import X.C1038150d0s;
import X.C1038180d0v;
import X.C1038240d11;
import X.C1040310d4M;
import X.C1044620dBJ;
import X.C1045850dDI;
import X.C1046610dEW;
import X.C1047180dFR;
import X.C1052570dO8;
import X.C1053000dOp;
import X.C1060110daI;
import X.C1062810dee;
import X.C1064340dh7;
import X.C1064360dh9;
import X.C1065510dj0;
import X.C1068800doJ;
import X.C1069070dok;
import X.C1070780drV;
import X.C1073060dvB;
import X.C1076230e0I;
import X.C1078470e3u;
import X.C1079500e5Z;
import X.C1080710e7W;
import X.C1845760y1T;
import X.C1854550yFe;
import X.C19452010wl;
import X.C2079007yT;
import X.C21588319Ty;
import X.C21626719de;
import X.C21628019dr;
import X.C21629419e5;
import X.C21629519e6;
import X.C619730OCi;
import X.C814680Vqp;
import X.C8398039t;
import X.C874000YAh;
import X.InterfaceC1035860cxB;
import X.InterfaceC1038010d0e;
import X.InterfaceC1038170d0u;
import X.InterfaceC1043340d9F;
import X.InterfaceC1043530d9Y;
import X.InterfaceC1051710dMk;
import X.InterfaceC1053450dPY;
import X.InterfaceC1078530e40;
import X.InterfaceC1078550e42;
import X.InterfaceC1992507kW;
import X.InterfaceC21628119ds;
import X.InterfaceC2238708j8;
import Y.ACListenerS61S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.util.Consumer;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor.BasicAnchorPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.chapter.detailbutton.SearchVideoChapterBottomBtnPresenter;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.collection.MusicCardCollectPresenter;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.BuryComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.DiggComponent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.service.embed.DefaultCommentEmbedInputController;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.ui.diggbury.DiggBuryViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.CommentFeedDiggView;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView2;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter$horizonPlayListener$1;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHDiggPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedGrassEventMachine;
import com.ss.android.ugc.aweme.commerce.sdk.shopanchor.service.FeedsAnchorAbilityImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMFakeWriteAwemeShareCountEvent;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.interaction.api.bean.Story2SpanInteractionType;
import com.ss.android.ugc.aweme.interaction.comment.mutual.MutualCommentServiceImpl$getMutualDiggLayout$1;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.widget.genericbtn.school.FeedSchoolBottomBtnType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class ALambdaS298S0300000_24 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C03B7 c03b7, C1045850dDI c1045850dDI, VideoCommentPageParam videoCommentPageParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = c03b7;
        this.l2 = c1045850dDI;
        this.l0 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C03B7 c03b7, C1047180dFR c1047180dFR, VideoCommentPageParam videoCommentPageParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = c03b7;
        this.l2 = c1047180dFR;
        this.l0 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C03B7 c03b7, AbstractC1055390dSg abstractC1055390dSg, CommentPublishScene commentPublishScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l2 = abstractC1055390dSg;
        this.l1 = commentPublishScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(C03B7 c03b7, C03B7 c03b72, CommentListPanelUiModule<StateViewModel<C1037380czd>> commentListPanelUiModule, VideoCommentPageParam videoCommentPageParam) {
        super(0);
        this.$t = videoCommentPageParam;
        this.l1 = c03b7;
        this.l2 = c03b72;
        this.l0 = commentListPanelUiModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(InterfaceC2238708j8 interfaceC2238708j8, InterfaceC2238708j8<C21629419e5> interfaceC2238708j82, Aweme aweme, Function1<? super Activity, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = interfaceC2238708j8;
        this.l0 = interfaceC2238708j82;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(InterfaceC1043530d9Y interfaceC1043530d9Y, InterfaceC1043530d9Y interfaceC1043530d9Y2, Class<T> cls, Consumer<InterfaceC1043340d9F> consumer) {
        super(0);
        this.$t = consumer;
        this.l2 = interfaceC1043530d9Y;
        this.l0 = interfaceC1043530d9Y2;
        this.l1 = cls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(AbstractC1049180dIf abstractC1049180dIf, QModel qModel, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = abstractC1049180dIf;
        this.l0 = qModel;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C1070780drV c1070780drV, LongPressPanelIMShareView longPressPanelIMShareView, IMContact iMContact, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1070780drV;
        this.l1 = longPressPanelIMShareView;
        this.l0 = iMContact;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C1080710e7W c1080710e7W, VideoItemParams videoItemParams, FeedSchoolBottomBtnType feedSchoolBottomBtnType, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1080710e7W;
        this.l1 = videoItemParams;
        this.l0 = feedSchoolBottomBtnType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(TextView textView, C1060110daI c1060110daI, C1078470e3u c1078470e3u, int i) {
        super(0);
        this.$t = i;
        this.l2 = textView;
        this.l1 = c1060110daI;
        this.l0 = c1078470e3u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(BasicAnchorPresenter basicAnchorPresenter, Aweme aweme, SlidesDetailParams slidesDetailParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = basicAnchorPresenter;
        this.l0 = aweme;
        this.l1 = slidesDetailParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(SearchVideoChapterBottomBtnPresenter searchVideoChapterBottomBtnPresenter, Aweme aweme, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l2 = searchVideoChapterBottomBtnPresenter;
        this.l0 = aweme;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(FeedCollectPresenterV2 feedCollectPresenterV2, Aweme aweme, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = feedCollectPresenterV2;
        this.l0 = aweme;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(MusicCardCollectPresenter musicCardCollectPresenter, View view, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l2 = musicCardCollectPresenter;
        this.l1 = view;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(EmojiComponent emojiComponent, EmojiComponent emojiComponent2, Comment comment, ViewStubDelegate<RemoteImageView> viewStubDelegate) {
        super(0);
        this.$t = viewStubDelegate;
        this.l2 = emojiComponent;
        this.l0 = emojiComponent2;
        this.l1 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(DiggComponent diggComponent, C1040310d4M c1040310d4M, C1046610dEW c1046610dEW, int i) {
        super(0);
        this.$t = i;
        this.l2 = diggComponent;
        this.l1 = c1040310d4M;
        this.l0 = c1046610dEW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(DefaultCommentEmbedInputController defaultCommentEmbedInputController, Exception exc, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l2 = defaultCommentEmbedInputController;
        this.l1 = exc;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(DiggBuryViewDelegate diggBuryViewDelegate, C1040310d4M c1040310d4M, C1046610dEW c1046610dEW, int i) {
        super(0);
        this.$t = i;
        this.l2 = diggBuryViewDelegate;
        this.l1 = c1040310d4M;
        this.l0 = c1046610dEW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter, CommentFeedImageVHPlayerPresenter$horizonPlayListener$1 commentFeedImageVHPlayerPresenter$horizonPlayListener$1, CoverImageView coverImageView, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentFeedImageVHPlayerPresenter;
        this.l2 = commentFeedImageVHPlayerPresenter$horizonPlayListener$1;
        this.l0 = coverImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(CommentFeedVHDiggPresenter commentFeedVHDiggPresenter, C1038140d0r c1038140d0r, C1046610dEW c1046610dEW, int i) {
        super(0);
        this.$t = i;
        this.l2 = commentFeedVHDiggPresenter;
        this.l1 = c1038140d0r;
        this.l0 = c1046610dEW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(InputControllerBravo inputControllerBravo, Exception exc, Comment comment, int i) {
        super(0);
        this.$t = i;
        this.l2 = inputControllerBravo;
        this.l1 = exc;
        this.l0 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(IBottomBarProvider iBottomBarProvider, VideoItemParams videoItemParams, BottomBarInfo bottomBarInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBottomBarProvider;
        this.l2 = videoItemParams;
        this.l1 = bottomBarInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(Aweme aweme, Aweme aweme2, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, C1079500e5Z c1079500e5Z) {
        super(0);
        this.$t = c1079500e5Z;
        this.l0 = aweme;
        this.l2 = aweme2;
        this.l1 = interfaceC2238708j8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(Aweme aweme, Context context, VideoCommentPageParam videoCommentPageParam, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l2 = context;
        this.l1 = videoCommentPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(VideoItemParams videoItemParams, FeedsAnchorAbilityImpl feedsAnchorAbilityImpl, QUIModuleBusinessScene qUIModuleBusinessScene, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoItemParams;
        this.l2 = feedsAnchorAbilityImpl;
        this.l0 = qUIModuleBusinessScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(List list, List<SearchAggregateCommodity> list2, JSONObject jSONObject, Context context) {
        super(0);
        this.$t = context;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS298S0300000_24(Function0 function0, Function0<? extends ChainLifecycleOwner> function02, OwnerViewModelLazy<VM> ownerViewModelLazy, Function0<? extends ViewModelProvider.Factory> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = ownerViewModelLazy;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        View viewLJJIFFI = ((BasicAnchorPresenter) aLambdaS298S0300000_24.l2).LJJIFFI();
        final BasicAnchorPresenter basicAnchorPresenter = (BasicAnchorPresenter) aLambdaS298S0300000_24.l2;
        final Aweme aweme = (Aweme) aLambdaS298S0300000_24.l0;
        final SlidesDetailParams slidesDetailParams = (SlidesDetailParams) aLambdaS298S0300000_24.l1;
        TimonTransmit.android_view_View_post(viewLJJIFFI, new Runnable() { // from class: X.0dsd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BasicAnchorPresenter basicAnchorPresenter2 = basicAnchorPresenter;
                if (basicAnchorPresenter2.e) {
                    ((InterfaceC1071440dsZ) basicAnchorPresenter2.i.getValue()).LIZJ(slidesDetailParams.getPageType(), aweme, slidesDetailParams.getEventType(), "click_label", false);
                    C1071470dsc c1071470dsc = BasicAnchorPresenter.k;
                    View viewLJJIFFI2 = basicAnchorPresenter.LJJIFFI();
                    c1071470dsc.getClass();
                    C1071470dsc.LIZ(viewLJJIFFI2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        ((InterfaceC1043530d9Y) aLambdaS298S0300000_24.l2).LIZ((Class) aLambdaS298S0300000_24.l0, (Consumer) aLambdaS298S0300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        ((DefaultCommentEmbedInputController) aLambdaS298S0300000_24.l2).LIZ.LIZ((Comment) aLambdaS298S0300000_24.l0, (Exception) aLambdaS298S0300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        ((InputControllerBravo) aLambdaS298S0300000_24.l2).LIZ.LIZLLL((Comment) aLambdaS298S0300000_24.l0, (Exception) aLambdaS298S0300000_24.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS298S0300000_24 r3) {
        /*
            java.lang.Object r2 = r3.l0
            com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider r2 = (com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider) r2
            if (r2 == 0) goto L1a
            java.lang.Object r1 = r3.l2
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            java.lang.Object r0 = r3.l1
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = (com.ss.android.ugc.aweme.feed.model.BottomBarInfo) r0
            boolean r0 = r2.LJIIJ(r0, r1)
            if (r0 != 0) goto L1a
            r0 = 0
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1a:
            r0 = 1
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS298S0300000_24.invoke$21(kotlin.jvm.internal.ALambdaS298S0300000_24):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        ((AbstractC1049180dIf) aLambdaS298S0300000_24.l2).LJJIJIIJIL((CmtModel) ((QModel) aLambdaS298S0300000_24.l0), (View) aLambdaS298S0300000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS298S0300000_24 aLambdaS298S0300000_24) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS298S0300000_24.l0), ((C1069070dok) aLambdaS298S0300000_24.l1).a, (ViewGroup) aLambdaS298S0300000_24.l2, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS298S0300000_24 aLambdaS298S0300000_24) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from((Context) aLambdaS298S0300000_24.l0), ((C1069070dok) aLambdaS298S0300000_24.l1).a, (ViewGroup) aLambdaS298S0300000_24.l2, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        C1080710e7W c1080710e7W = (C1080710e7W) aLambdaS298S0300000_24.l2;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS298S0300000_24.l1;
        FeedSchoolBottomBtnType feedSchoolBottomBtnType = (FeedSchoolBottomBtnType) aLambdaS298S0300000_24.l0;
        c1080710e7W.getClass();
        C1080710e7W.X(videoItemParams, feedSchoolBottomBtnType, "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String str;
        C03B7 c03b7 = (C03B7) aLambdaS298S0300000_24.l1;
        CommentRoot<?> commentRoot = ((C1047180dFR) aLambdaS298S0300000_24.l2).LJ;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        c03b7.LIZJ(str, "service_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS298S0300000_24.l1;
        String lowerCase = ((VideoCommentPageParam) aLambdaS298S0300000_24.l0).getCommentListScene().name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        c03b72.LIZJ(lowerCase, "scene_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        return C21626719de.LIZIZ.LJII((FragmentActivity) aLambdaS298S0300000_24.l0, ((SmartRoute) aLambdaS298S0300000_24.l1).buildIntent().getExtras(), ((User) aLambdaS298S0300000_24.l2).getUid(), ((User) aLambdaS298S0300000_24.l2).getSecUid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        Long l = null;
        ((C03B7) aLambdaS298S0300000_24.l0).LIZJ("comment_product_tab", "product_scene", false, "default");
        C03B7 c03b7 = (C03B7) aLambdaS298S0300000_24.l0;
        PostCommentManager postCommentManager = ((DisplayCommentManager) aLambdaS298S0300000_24.l2).LIZJ;
        String parentCommentId = null;
        if (postCommentManager != null) {
            l = postCommentManager.e;
        }
        c03b7.LIZJ(l, "product_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS298S0300000_24.l0;
        InterfaceC1051710dMk interfaceC1051710dMk = (InterfaceC1051710dMk) aLambdaS298S0300000_24.l1;
        if (interfaceC1051710dMk != null) {
            parentCommentId = interfaceC1051710dMk.getParentCommentId();
        }
        c03b72.LIZJ(parentCommentId, "product_comment_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        if (C015O.LIZ() && (c1025120cfr = (videoItemParams = (VideoItemParams) aLambdaS298S0300000_24.l1).feedItemFragment) != null) {
            RecommendFeedGrassEventMachine.LIZJ.observe(c1025120cfr, new C03EH(new ALambdaS247S0300000_24((FeedsAnchorAbilityImpl) aLambdaS298S0300000_24.l2, videoItemParams, (QUIModuleBusinessScene) aLambdaS298S0300000_24.l0, 29)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        return C21626719de.LIZIZ.LJII((FragmentActivity) ((Context) aLambdaS298S0300000_24.l0), ((SmartRoute) aLambdaS298S0300000_24.l1).buildIntent().getExtras(), ((TextExtraStruct) aLambdaS298S0300000_24.l2).getUserId(), ((TextExtraStruct) aLambdaS298S0300000_24.l2).getSecUid());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        ((C03B7) aLambdaS298S0300000_24.l1).LIZJ("video_detail", "from_page", false, "default");
        JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline((Aweme) aLambdaS298S0300000_24.l0, ((C2079007yT) aLambdaS298S0300000_24.l2).LJIIIZ);
        if (searchParamsFromPipeline != null) {
            ((C03B7) aLambdaS298S0300000_24.l1).LIZJ(searchParamsFromPipeline, "search_params", false, "default");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String enterFrom;
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (!c19452010wl.LJFF().LIZLLL((Aweme) aLambdaS298S0300000_24.l0)) {
            InterfaceC1053450dPY interfaceC1053450dPYLJ = c19452010wl.LJ();
            Context context = (Context) aLambdaS298S0300000_24.l2;
            Aweme aweme = (Aweme) aLambdaS298S0300000_24.l0;
            VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) aLambdaS298S0300000_24.l1;
            if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            MutualCommentServiceImpl$getMutualDiggLayout$1 mutualCommentServiceImpl$getMutualDiggLayout$1LIZLLL = interfaceC1053450dPYLJ.LIZLLL(new C1065510dj0(context, (VideoCommentPageParam) aLambdaS298S0300000_24.l1, aweme, enterFrom));
            if (mutualCommentServiceImpl$getMutualDiggLayout$1LIZLLL != null) {
                mutualCommentServiceImpl$getMutualDiggLayout$1LIZLLL.LIZIZ();
                return mutualCommentServiceImpl$getMutualDiggLayout$1LIZLLL;
            }
            return null;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String str;
        C03B7 c03b7 = (C03B7) aLambdaS298S0300000_24.l1;
        CommentRoot<?> commentRoot = ((C1045850dDI) aLambdaS298S0300000_24.l2).a;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        c03b7.LIZJ(str, "service_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS298S0300000_24.l1;
        String lowerCase = ((VideoCommentPageParam) aLambdaS298S0300000_24.l0).getCommentListScene().name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        c03b72.LIZJ(lowerCase, "scene_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        C21588319Ty.LIZIZ.LIZLLL((Aweme) aLambdaS298S0300000_24.l0);
        InterfaceC2238708j8 interfaceC2238708j8 = (InterfaceC2238708j8) aLambdaS298S0300000_24.l2;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(2, new DeleteItemParam((Aweme) aLambdaS298S0300000_24.l0, (C1079500e5Z) aLambdaS298S0300000_24.l1)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        InterfaceC2238708j8 interfaceC2238708j8 = (InterfaceC2238708j8) aLambdaS298S0300000_24.l2;
        if (interfaceC2238708j8 != null) {
            final Aweme aweme = (Aweme) aLambdaS298S0300000_24.l0;
            final Function1 function1 = (Function1) aLambdaS298S0300000_24.l1;
            interfaceC2238708j8.onInternalEvent(new C21629419e5(2, new DeleteItemParam(aweme, new C0LNP() { // from class: X.0e5U
                @Override // X.C0LNP
                public final void LIZIZ() {
                    Aweme aweme2;
                    if (C21629519e6.LJJZZI(aweme) && (aweme2 = aweme) != null && aweme2.getStatus() != null) {
                        aweme2.getStatus().setEnableSoftDelete(0);
                    }
                }

                @Override // X.C0LNP
                public final boolean LIZ(Object obj) {
                    Activity activity;
                    if (obj instanceof Activity) {
                        activity = (Activity) obj;
                    } else {
                        activity = null;
                    }
                    if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                        return false;
                    }
                    function1.invoke(activity);
                    return true;
                }
            })));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        if (!((MusicCardCollectPresenter) aLambdaS298S0300000_24.l2).v) {
            View view = (View) aLambdaS298S0300000_24.l1;
            if (view != null) {
                Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
                C21628019dr.LIZ(FeedRightMenu.COLLECT, view, (Aweme) aLambdaS298S0300000_24.l0);
            }
            ((MusicCardCollectPresenter) aLambdaS298S0300000_24.l2).v = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String str;
        String strLIZ;
        C03B7 c03b7 = (C03B7) aLambdaS298S0300000_24.l0;
        CommentRoot<?> commentRootLIZLLL = ((AbstractC1055390dSg) aLambdaS298S0300000_24.l2).LIZLLL();
        if (commentRootLIZLLL == null || (str = commentRootLIZLLL.LIZIZ) == null) {
            str = "0";
        }
        c03b7.LIZJ(str, "service_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS298S0300000_24.l0;
        CommentPublishScene commentPublishScene = (CommentPublishScene) aLambdaS298S0300000_24.l1;
        if (commentPublishScene != null) {
            strLIZ = C1052570dO8.LIZ(commentPublishScene);
        } else {
            strLIZ = null;
        }
        c03b72.LIZJ(strLIZ, "scene_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String str;
        C03B7 c03b7 = (C03B7) aLambdaS298S0300000_24.l1;
        CommentRoot<?> commentRoot = ((CommentListPanelUiModule) aLambdaS298S0300000_24.l2).g;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        c03b7.LIZJ(str, "service_id", false, "default");
        C03B7 c03b72 = (C03B7) aLambdaS298S0300000_24.l1;
        String lowerCase = ((VideoCommentPageParam) aLambdaS298S0300000_24.l0).getCommentListScene().name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        c03b72.LIZJ(lowerCase, "scene_id", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String enterFrom;
        boolean z;
        String str;
        Lazy lazy = CommentListMergeManager.LIZ;
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) aLambdaS298S0300000_24.l1;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        CommentRoot<?> commentRootLJIIJJI = ((AbstractC1053660dPt) aLambdaS298S0300000_24.l0).LJIIJJI();
        VideoCommentPageParam videoCommentPageParam2 = (VideoCommentPageParam) aLambdaS298S0300000_24.l1;
        if (videoCommentPageParam2 != null && videoCommentPageParam2.getUseSingleTab()) {
            z = true;
        } else {
            z = false;
        }
        C1032030cr0 c1032030cr0 = new C1032030cr0(commentRootLJIIJJI, enterFrom, z);
        Iterator it = CommentListMergeManager.LIZJ().iterator();
        while (true) {
            if (it.hasNext()) {
                if (((InterfaceC1035860cxB) it.next()).LIZLLL(c1032030cr0)) {
                    str = ProfileManager.VERSION;
                    break;
                }
            } else {
                str = "0";
                break;
            }
        }
        C1068800doJ.LIZ((C03B7) aLambdaS298S0300000_24.l2, "is_comment_review_mix", str, InterfaceC1992507kW.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = (CommentFeedImageVHPlayerPresenter) aLambdaS298S0300000_24.l1;
        if (commentFeedImageVHPlayerPresenter.n && commentFeedImageVHPlayerPresenter.f9037t) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentFeed#ImageVH: onPlayCompleted, repeat play, ");
            sb.append(System.identityHashCode((CommentFeedImageVHPlayerPresenter$horizonPlayListener$1) aLambdaS298S0300000_24.l2));
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            ICommonHorizonView iCommonHorizonViewO0 = ((CommentFeedImageVHPlayerPresenter) aLambdaS298S0300000_24.l1).o0();
            if (iCommonHorizonViewO0 != null) {
                iCommonHorizonViewO0.startSingleLoop();
            }
            CommentFeedImageVHPlayerPresenter.i0((CommentFeedImageVHPlayerPresenter) aLambdaS298S0300000_24.l1, (CoverImageView) aLambdaS298S0300000_24.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS298S0300000_24 aLambdaS298S0300000_24) throws JSONException {
        IFeedBottomBtnAbility iFeedBottomBtnAbility = ((SearchVideoChapterBottomBtnPresenter) aLambdaS298S0300000_24.l2).q;
        BtnUnitType btnUnitType = BtnUnitType.CUSTOM;
        JSONObject jSONObject = new JSONObject();
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS298S0300000_24.l1;
        jSONObject.put("is_fullscreen", 1);
        jSONObject.put("search_id", videoItemParams.LJJ().getSearchId());
        jSONObject.put("search_result_id", videoItemParams.LJJ().getSearchResultId());
        iFeedBottomBtnAbility.LIZJ(false, btnUnitType, MapsKt__MapsKt.hashMapOf(TuplesKt.to("chapter_type", C874000YAh.LIZ((Aweme) aLambdaS298S0300000_24.l0)), TuplesKt.to("action_type", "click"), TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        IMContact iMContact = (IMContact) aLambdaS298S0300000_24.l0;
        SharePackage sharePackage = (SharePackage) aLambdaS298S0300000_24.l2;
        IImShareCallback iImShareCallback = (IImShareCallback) aLambdaS298S0300000_24.l1;
        if (sharePackage != null) {
            new C1854550yFe();
            C1854550yFe.LLILZ(sharePackage, iMContact, false, false, "chat_list");
            C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), "chat_merge", "chat_merge", sharePackage.getExtras().getString("enter_from"), CollectionsKt__CollectionsJVMKt.listOf(iMContact));
            PlayableServiceImpl.LJIIIIZZ().LIZ(null, sharePackage.getExtras().getString("item_id_string"), "IM_inner");
        }
        Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
        C1845760y1T.LJFF(Collections.singletonList(iMContact), "", sharePackage, null, iImShareCallback, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String aid;
        String authorUid;
        C03B7 c03b7 = (C03B7) aLambdaS298S0300000_24.l0;
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) aLambdaS298S0300000_24.l2;
        C1073060dvB c1073060dvB = (C1073060dvB) aLambdaS298S0300000_24.l1;
        C1068800doJ.LIZ(c03b7, "enter_from", videoCommentPageParam.getEventType(), InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(c03b7, "enter_method", "mention_fast_reply", InterfaceC1992507kW.LIZ);
        Aweme aweme = c1073060dvB.LIZ;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C1068800doJ.LIZ(c03b7, "group_id", aid, InterfaceC1992507kW.LIZ);
        Aweme aweme2 = c1073060dvB.LIZ;
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        C1068800doJ.LIZ(c03b7, "author_id", str, InterfaceC1992507kW.LIZ);
        C1068800doJ.LIZ(c03b7, "account_type", "at", InterfaceC1992507kW.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        FeedCollectPresenterV2 feedCollectPresenterV2 = (FeedCollectPresenterV2) aLambdaS298S0300000_24.l2;
        Aweme aweme = (Aweme) aLambdaS298S0300000_24.l0;
        TextView textView = (TextView) feedCollectPresenterV2.getQuery().LJIIJ(R.id.d5x).LJJIJL();
        if (textView != null) {
            if (C814680Vqp.LIZ(aweme)) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                textView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
            } else {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                textView.setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
            }
        }
        if (!((FeedCollectPresenterV2) aLambdaS298S0300000_24.l2).A) {
            View view = (View) aLambdaS298S0300000_24.l1;
            if (view != null) {
                Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
                C21628019dr.LIZ(FeedRightMenu.COLLECT, view, (Aweme) aLambdaS298S0300000_24.l0);
            }
            ((FeedCollectPresenterV2) aLambdaS298S0300000_24.l2).A = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0e41] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        Object objCreateFailure;
        ViewModelStore viewModelStore;
        ViewModelProvider.Factory newInstanceFactory;
        Object objInvoke = ((Function0) aLambdaS298S0300000_24.l1).invoke();
        final OwnerViewModelLazy ownerViewModelLazy = (OwnerViewModelLazy) aLambdaS298S0300000_24.l2;
        ChainLifecycleOwner chainLifecycleOwner = (ChainLifecycleOwner) objInvoke;
        int i = C1076230e0I.LIZ[chainLifecycleOwner.kL().ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                Intrinsics.checkNotNull(chainLifecycleOwner, "null cannot be cast to non-null type com.bytedance.ies.qcomponent.lifecycle.viewholder.VHOwner");
                InterfaceC1078530e40 interfaceC1078530e40 = (InterfaceC1078530e40) chainLifecycleOwner;
                interfaceC1078530e40.dW0(new InterfaceC1078550e42() { // from class: X.0e41
                    @Override // X.InterfaceC1078550e42
                    public final void onClear() {
                        ownerViewModelLazy.b = null;
                    }
                });
                viewModelStore = interfaceC1078530e40.aK();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            try {
                Intrinsics.checkNotNull(chainLifecycleOwner, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
                objCreateFailure = ((ViewModelStoreOwner) chainLifecycleOwner).getViewModelStore();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.qcomponent.lif.OwnerViewModelLazy$ensureInit$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            viewModelStore = (ViewModelStore) objCreateFailure;
            if (viewModelStore == null) {
                viewModelStore = new ViewModelStore();
            }
        }
        ownerViewModelLazy.c = viewModelStore;
        OwnerViewModelLazy ownerViewModelLazy2 = (OwnerViewModelLazy) aLambdaS298S0300000_24.l2;
        Function0 function0 = (Function0) aLambdaS298S0300000_24.l0;
        if (function0 == null || (newInstanceFactory = (ViewModelProvider.Factory) function0.invoke()) == null) {
            newInstanceFactory = new ViewModelProvider.NewInstanceFactory();
        }
        ownerViewModelLazy2.d = newInstanceFactory;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String str;
        String uid;
        InterfaceC1038170d0u interfaceC1038170d0u;
        String str2;
        User user;
        CommentRoot<?> commentRoot;
        CommentFeedVHDiggPresenter commentFeedVHDiggPresenter = (CommentFeedVHDiggPresenter) aLambdaS298S0300000_24.l2;
        C1038140d0r c1038140d0r = (C1038140d0r) aLambdaS298S0300000_24.l1;
        C1046610dEW c1046610dEW = (C1046610dEW) aLambdaS298S0300000_24.l0;
        commentFeedVHDiggPresenter.getClass();
        Comment comment = c1038140d0r.LIZIZ;
        CommentFeedDiggView commentFeedDiggView = c1038140d0r.LIZ;
        C1035830cx8 c1035830cx8 = commentFeedVHDiggPresenter.d;
        if (c1035830cx8 != null && (commentRoot = c1035830cx8.LJI) != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        Comment comment2 = commentFeedVHDiggPresenter.g;
        if (comment2 != null && (user = comment2.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (C1038150d0s.LIZ(comment)) {
            boolean z = !commentFeedDiggView.d;
            if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId()) && !TextUtils.equals(uid, C1044620dBJ.LJIIIIZZ(comment)) && z) {
                C1035830cx8 c1035830cx82 = commentFeedVHDiggPresenter.d;
                if (c1035830cx82 != null) {
                    str2 = c1035830cx82.LJFF;
                } else {
                    str2 = null;
                }
                C1062810dee.LIZLLL(comment, str2, str, uid);
            }
            c1046610dEW.LIZ.put("toDiggState", String.valueOf(z));
            if (z) {
                comment.setDiggCount(comment.getDiggCount() + 1);
                commentFeedDiggView.I1(comment.getDiggCount(), true, true);
            } else {
                comment.setDiggCount(comment.getDiggCount() - 1);
                commentFeedDiggView.I1(comment.getDiggCount(), false, true);
            }
            C1036530cyG c1036530cyGV = commentFeedVHDiggPresenter.V();
            if (c1036530cyGV != null && (interfaceC1038170d0u = c1036530cyGV.b) != null) {
                interfaceC1038170d0u.LIZLLL(comment, 0, null);
            }
            comment.setUserDigged(z ? 1 : 0);
        }
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), (C1046610dEW) aLambdaS298S0300000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        Long lValueOf;
        AwemeStatistics statistics;
        LinkedHashSet<IMContact> linkedHashSet;
        C1070780drV c1070780drV = (C1070780drV) aLambdaS298S0300000_24.l2;
        LongPressPanelIMShareView longPressPanelIMShareView = (LongPressPanelIMShareView) aLambdaS298S0300000_24.l1;
        c1070780drV.getClass();
        C1070780drV.LIZ(3, longPressPanelIMShareView);
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = ((C1070780drV) aLambdaS298S0300000_24.l2).LIZIZ.LIZIZ.LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (linkedHashSet = longPressPanelViewModelLIZLLL.k) != null) {
            linkedHashSet.add((IMContact) aLambdaS298S0300000_24.l0);
        }
        Toast toast = DuxToast.lastShownToast.get();
        if (toast != null) {
            toast.cancel();
        }
        DuxToast.showText(((C1070780drV) aLambdaS298S0300000_24.l2).LIZIZ.LIZIZ.LIZIZ(), R.string.__res_0x7f111b21);
        Aweme aweme = ((C1070780drV) aLambdaS298S0300000_24.l2).LIZ.getAweme();
        String aid = null;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getShareCount());
        } else {
            lValueOf = null;
        }
        Aweme aweme2 = ((C1070780drV) aLambdaS298S0300000_24.l2).LIZ.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        EventBusWrapper.post(new IMFakeWriteAwemeShareCountEvent("long_press_panel_share", aid, 1, lValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String str;
        String str2;
        String str3;
        boolean z;
        String str4;
        String str5;
        Aweme aweme;
        String str6;
        Aweme aweme2;
        ((TextView) aLambdaS298S0300000_24.l2).setHighlightColor(0);
        Context context = ((TextView) aLambdaS298S0300000_24.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1060110daI c1060110daI = (C1060110daI) aLambdaS298S0300000_24.l1;
        C1078470e3u c1078470e3u = (C1078470e3u) aLambdaS298S0300000_24.l0;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
        Aweme aweme3 = null;
        if (c1060110daI != null) {
            str = c1060110daI.LIZ;
        } else {
            str = null;
        }
        smartRouteBuildRoute.withParam("uid", str);
        if (c1060110daI != null) {
            str2 = c1060110daI.LIZIZ;
        } else {
            str2 = null;
        }
        smartRouteBuildRoute.withParam("sec_user_id", str2);
        if (c1078470e3u != null) {
            str3 = c1078470e3u.g;
        } else {
            str3 = null;
        }
        smartRouteBuildRoute.withParam("enter_from", str3);
        if (c1060110daI != null && c1060110daI.LJ == Story2SpanInteractionType.TYPE_COMMENT.getValue()) {
            z = true;
        } else {
            z = false;
        }
        String str7 = ProfileManager.VERSION;
        if (!z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        smartRouteBuildRoute.withParam("waterfall_enter_from_comment", str4);
        smartRouteBuildRoute.open();
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        if (c1078470e3u == null || (str5 = c1078470e3u.g) == null) {
            str5 = "";
        }
        enterPersonalDetailEvent.LIZJ = str5;
        enterPersonalDetailEvent.LLIIJI = str5;
        if (c1078470e3u != null) {
            aweme = c1078470e3u.c;
        } else {
            aweme = null;
        }
        enterPersonalDetailEvent.LJJJJZ(aweme);
        enterPersonalDetailEvent.LJJJJIZL("click_name");
        if (c1078470e3u == null || (aweme2 = c1078470e3u.c) == null || !aweme2.isStory()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        enterPersonalDetailEvent.LJ("is_story", str6, c8398039t);
        if (c1078470e3u != null) {
            aweme3 = c1078470e3u.c;
        }
        if (!C21629519e6.LJJL(aweme3)) {
            str7 = "0";
        }
        enterPersonalDetailEvent.LJ("is_new_story", str7, c8398039t);
        enterPersonalDetailEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        Comment comment;
        CommentItemViewState commentItemViewState;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) ((EmojiComponent) aLambdaS298S0300000_24.l2).LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (Intrinsics.areEqual(comment, (Comment) aLambdaS298S0300000_24.l0)) {
            ((ViewStubDelegate) aLambdaS298S0300000_24.l1).LJFF(new ACListenerS61S0100000_24((EmojiComponent) aLambdaS298S0300000_24.l2, 23));
            ViewStubDelegate viewStubDelegate = (ViewStubDelegate) aLambdaS298S0300000_24.l1;
            final EmojiComponent emojiComponent = (EmojiComponent) aLambdaS298S0300000_24.l2;
            viewStubDelegate.LJI(new View.OnLongClickListener() { // from class: X.051w
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13289051w.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13289051w viewOnLongClickListenerC13289051w, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13289051w.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.vh.com7.EmojiComponent$asyncUpdateGifEmoji$action$1$2", "com_ss_android_ugc_aweme_comment_adapter_vh_components_EmojiComponent$asyncUpdateGifEmoji$action$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    emojiComponent.LJJI(view);
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            ((EmojiComponent) aLambdaS298S0300000_24.l2).LJJII();
            ((ViewStubDelegate) aLambdaS298S0300000_24.l1).LJII(0);
            EmojiComponent emojiComponent2 = (EmojiComponent) aLambdaS298S0300000_24.l2;
            Emoji emoji = ((Comment) aLambdaS298S0300000_24.l0).getEmoji();
            Intrinsics.checkNotNull(emoji);
            emojiComponent2.LJJIII(emoji);
            ViewGroup.LayoutParams layoutParams = ((ViewStubDelegate) aLambdaS298S0300000_24.l1).LIZJ().getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                int i = Constants.LIZ;
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = Constants.LJI;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((ViewStubDelegate) aLambdaS298S0300000_24.l1).LIZJ(), layoutParams);
            }
            FoldableViewComponent foldableViewComponent = (FoldableViewComponent) ((EmojiComponent) aLambdaS298S0300000_24.l2).LJIIIIZZ(FoldableViewComponent.class);
            if (foldableViewComponent != null) {
                foldableViewComponent.LJJ(((ViewStubDelegate) aLambdaS298S0300000_24.l1).LIZJ());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS298S0300000_24 r8) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS298S0300000_24.invoke$14(kotlin.jvm.internal.ALambdaS298S0300000_24):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS298S0300000_24 aLambdaS298S0300000_24) throws JSONException {
        List list;
        Object obj;
        Map<String, String> pdpInfo;
        String str;
        boolean z;
        IECAnchorV3Service anchorV3Service;
        try {
            int intValue = SettingsManager.getInstance().getIntValue("ecom_search_pdp_preload_opt_settings", 0);
            if (intValue > 0 && (list = (List) aLambdaS298S0300000_24.l1) != null) {
                JSONObject jSONObject = (JSONObject) aLambdaS298S0300000_24.l2;
                Context context = (Context) aLambdaS298S0300000_24.l0;
                int i = 0;
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj2;
                    if (i2 >= intValue) {
                        break;
                    }
                    jSONObject.put("search_result_id", searchAggregateCommodity.getDocId());
                    jSONObject.put("rank", searchAggregateCommodity.getRank());
                    jSONObject.put("level", searchAggregateCommodity.getLevel());
                    Map<String, Object> logInfo = searchAggregateCommodity.getLogInfo();
                    if (logInfo != null) {
                        obj = logInfo.get("token_type");
                    } else {
                        obj = null;
                    }
                    jSONObject.put("token_type", obj);
                    SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity.getDynamicPatch();
                    if (dynamicPatch != null && (pdpInfo = dynamicPatch.getPdpInfo()) != null && (str = pdpInfo.get("schema")) != null) {
                        i2++;
                        jSONObject.put("pdp_schema", str);
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "ec_goods_detail", 0, false, 6, (Object) null);
                        if (1 <= iIndexOf$default && iIndexOf$default < 16) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            C1027220cjF.LIZIZ().preloadPdpBySchema(context, str);
                            jSONObject.put("is_new_schema", false);
                            jSONObject.put("can_preload", true);
                        } else {
                            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "ec_goods_pdp", 0, false, 6, (Object) null);
                            if (1 <= iIndexOf$default2 && iIndexOf$default2 < 16) {
                                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                                if (iEShoppingService != null && (anchorV3Service = iEShoppingService.getAnchorV3Service()) != null) {
                                    anchorV3Service.preloadPDP(context, str, new PdpCustomizableParams(false, null, null, true, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
                                }
                                jSONObject.put("is_new_schema", true);
                                jSONObject.put("can_preload", true);
                            } else {
                                jSONObject.put("can_preload", false);
                            }
                        }
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ecom_search_preload_pdp", jSONObject, "com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl", "com.ss.android.ugc.aweme.search.ecommerce.EcommerceServiceImpl$tryPreloadPdpPage$1", "invoke", "()V", "0");
                    }
                    i = i3;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.eco52", "gpdpprenum1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS298S0300000_24 aLambdaS298S0300000_24) {
        String authorUid;
        String authorUid2;
        String strLIZIZ;
        String eventType;
        String authorUid3;
        if (C1038150d0s.LIZ(((DiggComponent) aLambdaS298S0300000_24.l2).LJII)) {
            DiggNewView2 diggNewView2 = ((DiggComponent) aLambdaS298S0300000_24.l2).LJI;
            CommentItemViewState commentItemViewState = null;
            if (diggNewView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                diggNewView2 = null;
            }
            ((DiggComponent) aLambdaS298S0300000_24.l2).getClass();
            boolean z = !diggNewView2.d;
            VideoCommentPageParam videoCommentPageParam = ((DiggComponent) aLambdaS298S0300000_24.l2).LJIIIIZZ;
            if (videoCommentPageParam != null) {
                authorUid = videoCommentPageParam.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId())) {
                VideoCommentPageParam videoCommentPageParam2 = ((DiggComponent) aLambdaS298S0300000_24.l2).LJIIIIZZ;
                if (videoCommentPageParam2 != null) {
                    authorUid2 = videoCommentPageParam2.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                if (!TextUtils.equals(authorUid2, C1044620dBJ.LJIIIIZZ(((DiggComponent) aLambdaS298S0300000_24.l2).LJII)) && z && ((strLIZIZ = C1037100czB.LIZIZ(((DiggComponent) aLambdaS298S0300000_24.l2).LJII)) == null || strLIZIZ.length() == 0)) {
                    VideoCommentPageParam videoCommentPageParam3 = ((DiggComponent) aLambdaS298S0300000_24.l2).LJIIIIZZ;
                    if (videoCommentPageParam3 != null) {
                        eventType = videoCommentPageParam3.getEventType();
                    } else {
                        eventType = null;
                    }
                    String strLJJIFFI = ((DiggComponent) aLambdaS298S0300000_24.l2).LJJIFFI();
                    VideoCommentPageParam videoCommentPageParam4 = ((DiggComponent) aLambdaS298S0300000_24.l2).LJIIIIZZ;
                    if (videoCommentPageParam4 != null) {
                        authorUid3 = videoCommentPageParam4.getAuthorUid();
                    } else {
                        authorUid3 = null;
                    }
                    C1062810dee.LIZLLL(((DiggComponent) aLambdaS298S0300000_24.l2).LJII, eventType, strLJJIFFI, authorUid3);
                }
            }
            ((C1046610dEW) aLambdaS298S0300000_24.l0).LIZ.put("toDiggState", String.valueOf(z));
            if (diggNewView2.d != z) {
                if (z) {
                    DiggComponent diggComponent = (DiggComponent) aLambdaS298S0300000_24.l2;
                    long j = diggComponent.LJIIJ + 1;
                    diggComponent.LJIIJ = j;
                    DiggNewView2 diggNewView22 = diggComponent.LJI;
                    if (diggNewView22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                        diggNewView22 = null;
                    }
                    diggNewView22.LIZJ(j, true, true);
                    BuryComponent buryComponent = (BuryComponent) diggComponent.LJIIIIZZ(BuryComponent.class);
                    if (buryComponent != null) {
                        BuryView2 buryView2 = buryComponent.LJI;
                        if (buryView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
                            buryView2 = null;
                        }
                        if (buryView2.d) {
                            BuryView2 buryView22 = buryComponent.LJI;
                            if (buryView22 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
                                buryView22 = null;
                            }
                            buryView22.LIZJ(0L, false, false);
                        }
                    }
                    C619730OCi.LIZ();
                } else {
                    DiggComponent diggComponent2 = (DiggComponent) aLambdaS298S0300000_24.l2;
                    long j2 = diggComponent2.LJIIJ - 1;
                    diggComponent2.LJIIJ = j2;
                    DiggNewView2 diggNewView23 = diggComponent2.LJI;
                    if (diggNewView23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                        diggNewView23 = null;
                    }
                    diggNewView23.LIZJ(j2, false, true);
                }
            }
            DiggComponent diggComponent3 = (DiggComponent) aLambdaS298S0300000_24.l2;
            C1038060d0j c1038060d0j = (C1038060d0j) diggComponent3.LIZLLL;
            if (c1038060d0j != null) {
                commentItemViewState = c1038060d0j.LIZ;
            }
            AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ = diggComponent3.LJIIIIZZ(C1038240d11.class);
            if (abstractC1040350d4QLJIIIIZZ != null) {
                abstractC1040350d4QLJIIIIZZ.LJIILLIIL(new C1038180d0v(commentItemViewState));
            }
        }
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_action_digg"), (C1046610dEW) aLambdaS298S0300000_24.l0);
        DiggComponent diggComponent4 = (DiggComponent) aLambdaS298S0300000_24.l2;
        InterfaceC1038010d0e interfaceC1038010d0e = diggComponent4.LJIIL;
        if (interfaceC1038010d0e != null) {
            Comment comment = diggComponent4.LJII;
            Intrinsics.checkNotNull(comment);
            comment.isUserDigged();
            Comment comment2 = ((DiggComponent) aLambdaS298S0300000_24.l2).LJII;
            Intrinsics.checkNotNull(comment2);
            interfaceC1038010d0e.LIZIZ(comment2, (C1040310d4M) aLambdaS298S0300000_24.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(FragmentActivity fragmentActivity, SmartRoute smartRoute, User user, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = smartRoute;
        this.l2 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(Context context, SmartRoute smartRoute, TextExtraStruct textExtraStruct, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = smartRoute;
        this.l2 = textExtraStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(Context context, C1069070dok c1069070dok, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1069070dok;
        this.l2 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(VideoCommentPageParam videoCommentPageParam, AbstractC1053660dPt abstractC1053660dPt, C03B7 c03b7, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoCommentPageParam;
        this.l0 = abstractC1053660dPt;
        this.l2 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C03B7 c03b7, Aweme aweme, C2079007yT c2079007yT, int i) {
        super(0);
        this.$t = i;
        this.l1 = c03b7;
        this.l0 = aweme;
        this.l2 = c2079007yT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C03B7 c03b7, VideoCommentPageParam videoCommentPageParam, C1073060dvB c1073060dvB, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l2 = videoCommentPageParam;
        this.l1 = c1073060dvB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(IMContact iMContact, SharePackage sharePackage, IImShareCallback iImShareCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMContact;
        this.l2 = sharePackage;
        this.l1 = iImShareCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS298S0300000_24(C03B7 c03b7, DisplayCommentManager displayCommentManager, InterfaceC1051710dMk interfaceC1051710dMk, int i) {
        super(0);
        this.$t = i;
        this.l0 = c03b7;
        this.l2 = displayCommentManager;
        this.l1 = interfaceC1051710dMk;
    }
}
