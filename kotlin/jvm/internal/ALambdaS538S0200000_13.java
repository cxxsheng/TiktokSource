package kotlin.jvm.internal;

import X.AbstractC1714740uc9;
import X.C0LNH;
import X.C0M1X;
import X.C0M4M;
import X.C0MA7;
import X.C0MAG;
import X.C0MEM;
import X.C0MK6;
import X.C0MK9;
import X.C0MQQ;
import X.C0MR7;
import X.C1025120cfr;
import X.C1389640m9n;
import X.C1499105n8;
import X.C14HE;
import X.C1672040tVH;
import X.C1707880uR5;
import X.C1722340uoP;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1726060uuP;
import X.C1732430v4g;
import X.C1748690vUu;
import X.C1841760xv1;
import X.C19512111Fk;
import X.C1B63;
import X.C20553215Nv;
import X.C527930KgO;
import X.C552320Led;
import X.C552410Lem;
import X.C552420Len;
import X.C552500Lev;
import X.C552510Lew;
import X.C555440Ljf;
import X.C556320Ll5;
import X.C557770LnQ;
import X.C558700Lov;
import X.C567970M9g;
import X.C569590MFm;
import X.C569610MFo;
import X.C920003bv;
import X.InterfaceC1659530tB6;
import X.InterfaceC1688750twE;
import X.InterfaceC568000M9j;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.preview.internal.main.PreviewView;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.repo.MediaRepoManager;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.RefreshRecallHistoryComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import com.ss.android.ugc.aweme.detail.c2recommend.guide.C2InternalFlowOpt2Component;
import com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.detail.ultra.component.business.CommercializeComponent;
import com.ss.android.ugc.aweme.ecommerce.album.scene.ECommerceMediaImportScene;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.recallcell.RecallTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.DefaultViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.plog.AIPlogStreamViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.call.ChatCallViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.comment.HotspotCommentShareViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.noticereply.ModularNoticeReplyVH;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextWelcomeViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.BaseRedEnvelopeHolder;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemePreviewFragment;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeWallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSyncSwitchDialogFragment;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListUI;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.NewShootTogetherViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.LiveMatrixInvitationViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewModel;
import com.ss.android.ugc.aweme.im.sdk.share.videopublish.ImVideoPublishShareViewNormalHolder;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpExp;
import com.ss.android.ugc.aweme.im.widget.AvatarCollectionLayout;
import com.ss.android.ugc.aweme.im.widget.MultiColorGradientView;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene;
import com.ss.android.ugc.aweme.ml.video.channel.dislike.vm.MLChannelDislikeVM;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeFeedFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeRecommendPanel;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ALambdaS538S0200000_13 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(C552320Led c552320Led, C552500Lev c552500Lev, int i) {
        super(0);
        this.$t = i;
        this.l1 = c552320Led;
        this.l0 = c552500Lev;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(C558700Lov c558700Lov, C556320Ll5 c556320Ll5, int i) {
        super(0);
        this.$t = i;
        this.l1 = c558700Lov;
        this.l0 = c556320Ll5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(C0M4M c0m4m, MLChannelStaticCardModel mLChannelStaticCardModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0m4m;
        this.l1 = mLChannelStaticCardModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(C569590MFm c569590MFm, C0MK9 c0mk9, int i) {
        super(0);
        this.$t = i;
        this.l1 = c569590MFm;
        this.l0 = c0mk9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(Activity activity, IDetailFeedContext iDetailFeedContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l0 = iDetailFeedContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, ModularNoticeReplyVH modularNoticeReplyVH, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = modularNoticeReplyVH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, LiveMatrixInvitationViewHolder liveMatrixInvitationViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = liveMatrixInvitationViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(LifecycleOwner lifecycleOwner, MediaRepoManager mediaRepoManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = lifecycleOwner;
        this.l1 = mediaRepoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(InterestAlbumFragment interestAlbumFragment, InterestAlbumFragment interestAlbumFragment2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = interestAlbumFragment;
        this.l0 = interestAlbumFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(C2FeedAbsFlow c2FeedAbsFlow, C2FeedAbsFlow<PARAM, RESP, K> c2FeedAbsFlow2, HashMap<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = c2FeedAbsFlow;
        this.l0 = c2FeedAbsFlow2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(RefreshRecallHistoryComponent refreshRecallHistoryComponent, RefreshRecallHistoryComponent refreshRecallHistoryComponent2, List<Aweme> list) {
        super(0);
        this.$t = list;
        this.l1 = refreshRecallHistoryComponent;
        this.l0 = refreshRecallHistoryComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(C2FeedMonitor c2FeedMonitor, C2FeedMonitor c2FeedMonitor2, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = c2FeedMonitor;
        this.l0 = c2FeedMonitor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(C2FeedMonitor c2FeedMonitor, C2FeedMonitor c2FeedMonitor2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = c2FeedMonitor;
        this.l0 = c2FeedMonitor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(C2InternalFlowOpt2Component c2InternalFlowOpt2Component, InterfaceC1659530tB6 interfaceC1659530tB6, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2InternalFlowOpt2Component;
        this.l0 = interfaceC1659530tB6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = detailFeedUnReadVideoNumIndicatorView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(CommercializeComponent commercializeComponent, C1672040tVH c1672040tVH, int i) {
        super(0);
        this.$t = i;
        this.l1 = commercializeComponent;
        this.l0 = c1672040tVH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(ECommerceMediaImportScene eCommerceMediaImportScene, ECommerceMediaImportScene eCommerceMediaImportScene2, Lazy<? extends C0MAG<InterfaceC568000M9j>> lazy) {
        super(0);
        this.$t = lazy;
        this.l1 = eCommerceMediaImportScene;
        this.l0 = eCommerceMediaImportScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(RecallTextCellUI recallTextCellUI, RecallTextState recallTextState, int i) {
        super(0);
        this.$t = i;
        this.l1 = recallTextCellUI;
        this.l0 = recallTextState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(TextOnlyCellUI textOnlyCellUI, TextOnlyState textOnlyState, int i) {
        super(0);
        this.$t = i;
        this.l1 = textOnlyCellUI;
        this.l0 = textOnlyState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(AIPlogStreamViewHolder aIPlogStreamViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = aIPlogStreamViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(TextOnlyViewHolder textOnlyViewHolder, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = textOnlyViewHolder;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(BaseRedEnvelopeHolder baseRedEnvelopeHolder, BaseRedEnvelopeHolder<T> baseRedEnvelopeHolder2, Conversation conversation) {
        super(0);
        this.$t = conversation;
        this.l1 = baseRedEnvelopeHolder;
        this.l0 = baseRedEnvelopeHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(BaseRedEnvelopeHolder baseRedEnvelopeHolder, BaseRedEnvelopeHolder<T> baseRedEnvelopeHolder2, IMUser iMUser) {
        super(0);
        this.$t = iMUser;
        this.l1 = baseRedEnvelopeHolder;
        this.l0 = baseRedEnvelopeHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(ChatThemePreviewFragment chatThemePreviewFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = chatThemePreviewFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(ChatThemeWallpaperSettingDialogFragment chatThemeWallpaperSettingDialogFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = chatThemeWallpaperSettingDialogFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(MediaChooseDialogFragment mediaChooseDialogFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = mediaChooseDialogFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(WallpaperSyncSwitchDialogFragment wallpaperSyncSwitchDialogFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = wallpaperSyncSwitchDialogFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(BasePickerListUI basePickerListUI, C0MQQ c0mqq, int i) {
        super(0);
        this.$t = i;
        this.l1 = basePickerListUI;
        this.l0 = c0mqq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(NewShootTogetherViewHolder newShootTogetherViewHolder, C0MK6 c0mk6, int i) {
        super(0);
        this.$t = i;
        this.l1 = newShootTogetherViewHolder;
        this.l0 = c0mk6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(EnterGroupReviewModel enterGroupReviewModel, ConversationAuditListResult conversationAuditListResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = enterGroupReviewModel;
        this.l0 = conversationAuditListResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(EcMediaChooseScene ecMediaChooseScene, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = ecMediaChooseScene;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(WatchLaterPageAnimationPresenter watchLaterPageAnimationPresenter, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = watchLaterPageAnimationPresenter;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(ImageEditHelper imageEditHelper, ImageEditBean imageEditBean, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageEditHelper;
        this.l0 = imageEditBean;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS538S0200000_13(com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r3, com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.Previews.Preview r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 53: goto Lf;
                case 54: goto Lf;
                case 55: goto Lf;
                case 56: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS538S0200000_13.<init>(com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper, com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$Preview, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(List list, List<? extends IMUser> list2, NewShootTogetherCellUI newShootTogetherCellUI) {
        super(0);
        this.$t = newShootTogetherCellUI;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(List list, List<? extends IMUser> list2, NewShootTogetherViewHolder newShootTogetherViewHolder) {
        super(0);
        this.$t = newShootTogetherViewHolder;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(List list, List<? extends Aweme> list2, JSONObject jSONObject) {
        super(0);
        this.$t = jSONObject;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS538S0200000_13(Function1 function1, Function1<? super MediaModel, Unit> function12, MediaModel mediaModel) {
        super(0);
        this.$t = mediaModel;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ((RecallTextCellUI) aLambdaS538S0200000_13.l1).updateContentBg((RecallTextState) aLambdaS538S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ((TextOnlyCellUI) aLambdaS538S0200000_13.l1).updateContentBg((TextOnlyState) aLambdaS538S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP(((HotspotCommentShareViewHolder) aLambdaS538S0200000_13.l1).R4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP(((ModularNoticeReplyVH) aLambdaS538S0200000_13.l1).P4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP(((TextWelcomeViewHolder) aLambdaS538S0200000_13.l1).N4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        return super/*androidx.fragment.app.DialogFragment*/.onGetLayoutInflater((Bundle) aLambdaS538S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        return super/*androidx.fragment.app.DialogFragment*/.onGetLayoutInflater((Bundle) aLambdaS538S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        return super/*androidx.fragment.app.DialogFragment*/.onGetLayoutInflater((Bundle) aLambdaS538S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        return super/*androidx.fragment.app.DialogFragment*/.onGetLayoutInflater((Bundle) aLambdaS538S0200000_13.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ((C2FeedMonitor) aLambdaS538S0200000_13.l1).LIZJ.LIZIZ((HashMap) aLambdaS538S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP(((LiveMatrixInvitationViewHolder) aLambdaS538S0200000_13.l1).O4, view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Function1 function1 = (Function1) aLambdaS538S0200000_13.l0;
        if (function1 != null) {
            function1.invoke((MediaModel) aLambdaS538S0200000_13.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ((C2FeedMonitor) aLambdaS538S0200000_13.l1).LIZJ.LIZLLL((Map) aLambdaS538S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        FragmentActivity fragmentActivityRequireActivity = ((InterestAlbumFragment) aLambdaS538S0200000_13.l1).requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C527930KgO.LIZIZ(fragmentActivityRequireActivity, true, (List) aLambdaS538S0200000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ((LifecycleOwner) aLambdaS538S0200000_13.l0).getLifecycle().addObserver((MediaRepoManager) aLambdaS538S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((DetailFeedUnReadVideoNumIndicatorView) aLambdaS538S0200000_13.l1, R.id._3jy_res_0x7f0abfec);
        Typeface font = ResourcesCompat.getFont((Context) aLambdaS538S0200000_13.l0, R.font.__res_0x7f090023);
        if (font == null) {
            font = Typeface.DEFAULT;
        }
        textView.setTypeface(font);
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        String str;
        C558700Lov c558700Lov = (C558700Lov) aLambdaS538S0200000_13.l1;
        C556320Ll5 c556320Ll5 = (C556320Ll5) aLambdaS538S0200000_13.l0;
        User user = c556320Ll5.LIZ;
        if (c556320Ll5.LIZJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "3";
        }
        c558700Lov.uV(user, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        C2FeedAbsFlow c2FeedAbsFlow = (C2FeedAbsFlow) aLambdaS538S0200000_13.l1;
        HashMap<String, Object> map = (HashMap) aLambdaS538S0200000_13.l0;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("refresh_type", ProfileManager.VERSION);
        c2FeedAbsFlow.ml1(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZJ((DefaultViewHolder) aLambdaS538S0200000_13.l1, "recycler_view"), view, view);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Intrinsics.checkNotNull(((BaseRedEnvelopeHolder) aLambdaS538S0200000_13.l1).itemView.getContext(), "null cannot be cast to non-null type android.app.Activity");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Intrinsics.checkNotNull(((BaseRedEnvelopeHolder) aLambdaS538S0200000_13.l1).itemView.getContext(), "null cannot be cast to non-null type android.app.Activity");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        final ImVideoPublishShareViewNormalHolder imVideoPublishShareViewNormalHolder = (ImVideoPublishShareViewNormalHolder) aLambdaS538S0200000_13.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0MPR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                imVideoPublishShareViewNormalHolder.i2();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        PoiServiceImpl.LLJJJJLIIL().galleryClickToPreview((Activity) aLambdaS538S0200000_13.l0, (GalleryPreviewParams) aLambdaS538S0200000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        NextLiveData<Integer> nextLiveData;
        C1499105n8 c1499105n8U = ((WatchLaterPageAnimationPresenter) aLambdaS538S0200000_13.l1).U();
        if (c1499105n8U != null && (nextLiveData = c1499105n8U.h) != null) {
            nextLiveData.setValue((Integer) aLambdaS538S0200000_13.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidate for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l0).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS538S0200000_13.l1).a));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove Preview for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l1).LIZLLL((ImageEditBean) aLambdaS538S0200000_13.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create Preview for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l1).LIZLLL((ImageEditBean) aLambdaS538S0200000_13.l0));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveBitmap for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l1).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS538S0200000_13.l0).a));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Class cls;
        BaseDetailFeedExtension baseDetailFeedExtension;
        try {
            Serializable serializableExtra = ((Activity) aLambdaS538S0200000_13.l1).getIntent().getSerializableExtra(DetailFeedMobExtension.class.getCanonicalName());
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null && (baseDetailFeedExtension = (BaseDetailFeedExtension) cls.newInstance()) != null) {
                baseDetailFeedExtension.setContext((IDetailFeedContext) aLambdaS538S0200000_13.l0);
                return baseDetailFeedExtension;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ext5.mob.DetailMobAbility$special$$inlined$detailExtension$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Class cls;
        BaseDetailFeedExtension baseDetailFeedExtension;
        try {
            Serializable serializableExtra = ((Activity) aLambdaS538S0200000_13.l1).getIntent().getSerializableExtra(DetailFeedUIExtension.class.getCanonicalName());
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null && (baseDetailFeedExtension = (BaseDetailFeedExtension) cls.newInstance()) != null) {
                baseDetailFeedExtension.setContext((IDetailFeedContext) aLambdaS538S0200000_13.l0);
                return baseDetailFeedExtension;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ext5.ui.DetailFeedUIAbility$special$$inlined$detailExtension$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        C0LNH.LIZ(((CommercializeComponent) aLambdaS538S0200000_13.l1).LJIILL().getActivity()).f(((CommercializeComponent) aLambdaS538S0200000_13.l1).LJIILL().Iw().LJIJJ(), ((C1672040tVH) aLambdaS538S0200000_13.l0).LIZJ);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        String string = ((Context) aLambdaS538S0200000_13.l0).getString(R.string.__res_0x7f1156d2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((ECommerceMediaImportScene) aLambdaS538S0200000_13.l1).c.LIZ)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS538S0200000_13.l0, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        String string = ((Context) aLambdaS538S0200000_13.l0).getString(R.string.__res_0x7f1156d6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((ECommerceMediaImportScene) aLambdaS538S0200000_13.l1).c.LIZJ)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        CreativeStyleToastFactory.LIZJ((Context) aLambdaS538S0200000_13.l0, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View viewRequireViewById = ((ECommerceMediaImportScene) aLambdaS538S0200000_13.l1).requireViewById(R.id.ukl);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        return new PreviewView((ViewGroup) viewRequireViewById, (ECommerceMediaImportScene) aLambdaS538S0200000_13.l1, (C0MAG) ((Lazy) aLambdaS538S0200000_13.l0).getValue(), AFLambdaS410S0000000_50.get$arr$(63));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view;
        FragmentActivity activity;
        C1025120cfr c1025120cfr;
        int i = C14HE.LJIIL;
        if (!C920003bv.LIZ.LJIIIIZZ && (view = (View) aLambdaS538S0200000_13.l1) != null) {
            VideoItemParams videoItemParams = (VideoItemParams) aLambdaS538S0200000_13.l0;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
                activity = c1025120cfr.getActivity();
            } else {
                activity = null;
            }
            view.setPadding(0, 0, 0, C14HE.LJ(activity));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View view = (View) aLambdaS538S0200000_13.l0;
        View viewH2 = ((ChatCallViewHolder) aLambdaS538S0200000_13.l1).H2(R.id.content);
        Context context = ((View) aLambdaS538S0200000_13.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZIZ(context, "recycler_view"), view, viewH2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ((MLChannelDislikeVM) ViewModelProviders.of(((C0M4M) aLambdaS538S0200000_13.l0).LIZJ).get(MLChannelDislikeVM.class)).Zk1(((C0M4M) aLambdaS538S0200000_13.l0).LIZJ.getContext(), ((C0M4M) aLambdaS538S0200000_13.l0).LIZ);
        Aweme aweme = ((MLChannelStaticCardModel) aLambdaS538S0200000_13.l1).a;
        if (aweme != null) {
            aweme.setHasDislike(false);
        }
        Aweme aweme2 = ((MLChannelStaticCardModel) aLambdaS538S0200000_13.l1).a;
        if (aweme2 != null) {
            aweme2.update(aweme2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBitmap for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l0).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS538S0200000_13.l1).a));
        sb.append(", loadingJob: ");
        sb.append(((ImageEditHelper.Previews.Preview) aLambdaS538S0200000_13.l1).c);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBitmap for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l0).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS538S0200000_13.l1).a));
        sb.append(", finished");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInactive for ");
        sb.append(((ImageEditHelper) aLambdaS538S0200000_13.l0).LIZLLL(((ImageEditHelper.Previews.Preview) aLambdaS538S0200000_13.l1).a));
        sb.append(", set value to null");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Class cls;
        BaseDetailFeedExtension baseDetailFeedExtension;
        try {
            Serializable serializableExtra = ((Activity) aLambdaS538S0200000_13.l1).getIntent().getSerializableExtra(DetailFeedAnimExtension.class.getCanonicalName());
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null && (baseDetailFeedExtension = (BaseDetailFeedExtension) cls.newInstance()) != null) {
                baseDetailFeedExtension.setContext((IDetailFeedContext) aLambdaS538S0200000_13.l0);
                return baseDetailFeedExtension;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ext5.ani2.DetailFeedAnimAbility$special$$inlined$detailExtension$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Class cls;
        BaseDetailFeedExtension baseDetailFeedExtension;
        try {
            Serializable serializableExtra = ((Activity) aLambdaS538S0200000_13.l1).getIntent().getSerializableExtra(DetailFeedComponentExtension.class.getCanonicalName());
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null && (baseDetailFeedExtension = (BaseDetailFeedExtension) cls.newInstance()) != null) {
                baseDetailFeedExtension.setContext((IDetailFeedContext) aLambdaS538S0200000_13.l0);
                return baseDetailFeedExtension;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ext5.com3.DetailFeedComponentAbility$special$$inlined$detailExtension$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Class cls;
        BaseDetailFeedExtension baseDetailFeedExtension;
        try {
            Serializable serializableExtra = ((Activity) aLambdaS538S0200000_13.l1).getIntent().getSerializableExtra(DetailFeedDataExtension.class.getCanonicalName());
            if ((serializableExtra instanceof Class) && (cls = (Class) serializableExtra) != null && (baseDetailFeedExtension = (BaseDetailFeedExtension) cls.newInstance()) != null) {
                baseDetailFeedExtension.setContext((IDetailFeedContext) aLambdaS538S0200000_13.l0);
                return baseDetailFeedExtension;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ext5.dat.DetailFeedDataAbility$special$$inlined$detailExtension$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        if (IMChatThemeEntranceSettings.LIZ()) {
            BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((AIPlogStreamViewHolder) aLambdaS538S0200000_13.l1).Z2().getConversationId());
            ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13((View) aLambdaS538S0200000_13.l0, 413);
            RecyclerView recyclerView = ((AIPlogStreamViewHolder) aLambdaS538S0200000_13.l1).O4;
            bubbleSkinHelper.getClass();
            C1722340uoP c1722340uoPLJI = BubbleSkinHelper.LJI(conversationLJII, aLambdaS844S0100000_13, recyclerView);
            if (c1722340uoPLJI == null) {
                View view = (View) aLambdaS538S0200000_13.l0;
                return new C1722340uoP(((AIPlogStreamViewHolder) aLambdaS538S0200000_13.l1).O4, view, view);
            }
            return c1722340uoPLJI;
        }
        View view2 = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP(((AIPlogStreamViewHolder) aLambdaS538S0200000_13.l1).O4, view2, view2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        if (IMChatThemeEntranceSettings.LIZ()) {
            BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((TextOnlyViewHolder) aLambdaS538S0200000_13.l1).Z2().getConversationId());
            ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13((View) aLambdaS538S0200000_13.l0, 434);
            RecyclerView recyclerView = ((TextOnlyViewHolder) aLambdaS538S0200000_13.l1).M4;
            bubbleSkinHelper.getClass();
            C1722340uoP c1722340uoPLJI = BubbleSkinHelper.LJI(conversationLJII, aLambdaS844S0100000_13, recyclerView);
            if (c1722340uoPLJI == null) {
                View view = (View) aLambdaS538S0200000_13.l0;
                return new C1722340uoP(((TextOnlyViewHolder) aLambdaS538S0200000_13.l1).M4, view, view);
            }
            return c1722340uoPLJI;
        }
        View view2 = (View) aLambdaS538S0200000_13.l0;
        return new C1722340uoP(((TextOnlyViewHolder) aLambdaS538S0200000_13.l1).M4, view2, view2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        T t2;
        List<Message> listEmptyList;
        C1724700usD.LJIIL(((NewShootTogetherViewHolder) aLambdaS538S0200000_13.l1).Z2());
        NewShootTogetherViewHolder newShootTogetherViewHolder = (NewShootTogetherViewHolder) aLambdaS538S0200000_13.l1;
        if (newShootTogetherViewHolder.T4 != null && !CommonExtKt.LJJJLL(newShootTogetherViewHolder.Z2()) && (t2 = newShootTogetherViewHolder.v2) != 0 && t2.LIZIZ != 0) {
            View view = newShootTogetherViewHolder.T4;
            Message messageZ2 = newShootTogetherViewHolder.Z2();
            String strValueOf = String.valueOf(newShootTogetherViewHolder.Z2().getMsgId());
            AbstractC1714740uc9 abstractC1714740uc9 = newShootTogetherViewHolder.M4;
            SessionInfo sessionInfo = newShootTogetherViewHolder.n4;
            AdapterController<Message> adapterController = newShootTogetherViewHolder.N4;
            if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1732430v4g.LJ(view, messageZ2, strValueOf, true, abstractC1714740uc9, sessionInfo, listEmptyList, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        T t2;
        List<Message> listEmptyList;
        C1724700usD.LJIIL(((C569590MFm) aLambdaS538S0200000_13.l1).Z2());
        C569590MFm c569590MFm = (C569590MFm) aLambdaS538S0200000_13.l1;
        if (c569590MFm.X4 != null && !CommonExtKt.LJJJLL(c569590MFm.Z2()) && (t2 = c569590MFm.v2) != 0 && t2.LIZIZ != 0) {
            FrameLayout frameLayout = c569590MFm.X4;
            Message messageZ2 = c569590MFm.Z2();
            String strValueOf = String.valueOf(c569590MFm.Z2().getMsgId());
            AbstractC1714740uc9 abstractC1714740uc9 = c569590MFm.M4;
            SessionInfo sessionInfo = c569590MFm.n4;
            AdapterController<Message> adapterController = c569590MFm.N4;
            if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1732430v4g.LJ(frameLayout, messageZ2, strValueOf, true, abstractC1714740uc9, sessionInfo, listEmptyList, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        FragmentActivity fragmentActivity;
        C1724700usD.LJIIL(((C569590MFm) aLambdaS538S0200000_13.l1).Z2());
        Context context = ((C569590MFm) aLambdaS538S0200000_13.l1).itemView.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C0MK9 c0mk9 = (C0MK9) aLambdaS538S0200000_13.l0;
            C557770LnQ c557770LnQ = IMShootTogetherCardDetailDialog.Companion;
            Message message = c0mk9.LIZ;
            c557770LnQ.getClass();
            IMShootTogetherCardDetailDialog iMShootTogetherCardDetailDialogLIZ = C557770LnQ.LIZ(message, "chat", "click_group_photo_card", 0);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            C1389640m9n.LIZ(supportFragmentManager, iMShootTogetherCardDetailDialogLIZ, "ShootTogetherViewHolder");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        String conversationId;
        C1724700usD.LJIIL(((C569590MFm) aLambdaS538S0200000_13.l1).Z2());
        Uri.Builder builderBuildUpon = Uri.parse("//im/activity/chat_mix_photo").buildUpon();
        Message message = ((C0MK9) aLambdaS538S0200000_13.l0).LIZ;
        if (message == null || (conversationId = message.getConversationId()) == null) {
            conversationId = "";
        }
        String string = builderBuildUpon.appendQueryParameter("cid", conversationId).appendQueryParameter("enter_from", "chat").appendQueryParameter("enter_method", "click_group_photo_card").appendQueryParameter("show_launch_directly", ProfileManager.VERSION).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1726060uuP.LIZJ(string, "shoot_together_initial", "smart_router");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        long j;
        List<ConversationApplyInfo> listEmptyList;
        EnterGroupReviewModel enterGroupReviewModel = (EnterGroupReviewModel) aLambdaS538S0200000_13.l1;
        ConversationAuditListResult conversationAuditListResult = (ConversationAuditListResult) aLambdaS538S0200000_13.l0;
        boolean z = true;
        if (conversationAuditListResult == null || !conversationAuditListResult.LIZJ || !C1748690vUu.LIZIZ(conversationAuditListResult.LIZIZ)) {
            z = false;
        }
        enterGroupReviewModel.c = z;
        EnterGroupReviewModel enterGroupReviewModel2 = (EnterGroupReviewModel) aLambdaS538S0200000_13.l1;
        ConversationAuditListResult conversationAuditListResult2 = (ConversationAuditListResult) aLambdaS538S0200000_13.l0;
        if (conversationAuditListResult2 != null) {
            j = conversationAuditListResult2.LIZ;
        } else {
            j = enterGroupReviewModel2.d;
        }
        enterGroupReviewModel2.d = j;
        if (conversationAuditListResult2 == null || (listEmptyList = conversationAuditListResult2.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        enterGroupReviewModel2.LJIILL(listEmptyList);
        EnterGroupReviewModel enterGroupReviewModel3 = (EnterGroupReviewModel) aLambdaS538S0200000_13.l1;
        enterGroupReviewModel3.handleResponse(enterGroupReviewModel3.f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        long j;
        List<ConversationApplyInfo> listEmptyList;
        EnterGroupReviewModel enterGroupReviewModel = (EnterGroupReviewModel) aLambdaS538S0200000_13.l1;
        ConversationAuditListResult conversationAuditListResult = (ConversationAuditListResult) aLambdaS538S0200000_13.l0;
        boolean z = true;
        if (conversationAuditListResult == null || !conversationAuditListResult.LIZJ || !C1748690vUu.LIZIZ(conversationAuditListResult.LIZIZ)) {
            z = false;
        }
        enterGroupReviewModel.c = z;
        EnterGroupReviewModel enterGroupReviewModel2 = (EnterGroupReviewModel) aLambdaS538S0200000_13.l1;
        ConversationAuditListResult conversationAuditListResult2 = (ConversationAuditListResult) aLambdaS538S0200000_13.l0;
        if (conversationAuditListResult2 != null) {
            j = conversationAuditListResult2.LIZ;
        } else {
            j = enterGroupReviewModel2.d;
        }
        enterGroupReviewModel2.d = j;
        if (conversationAuditListResult2 == null || (listEmptyList = conversationAuditListResult2.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        enterGroupReviewModel2.LJIILL(listEmptyList);
        EnterGroupReviewModel enterGroupReviewModel3 = (EnterGroupReviewModel) aLambdaS538S0200000_13.l1;
        enterGroupReviewModel3.handleResponse(enterGroupReviewModel3.f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        View viewRequireViewById = ((EcMediaChooseScene) aLambdaS538S0200000_13.l1).requireViewById(R.id.ukl);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        final ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        final EcMediaChooseScene ecMediaChooseScene = (EcMediaChooseScene) aLambdaS538S0200000_13.l1;
        final C0MA7 c0ma7 = ecMediaChooseScene.g;
        final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(ecMediaChooseScene, 172);
        PreviewView previewView = new PreviewView(viewGroup, ecMediaChooseScene, c0ma7, aLambdaS934S0100000_50) { // from class: X.1FUn
            public final ViewGroup LJJIFFI;

            @Override // com.bytedance.creativex.mediaimport.preview.internal.main.PreviewView
            public final InterfaceC2312071FVi LJ() {
                Context context = this.LJJIFFI.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C2350181GsP(context);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewGroup, ecMediaChooseScene, c0ma7, aLambdaS934S0100000_50);
                Intrinsics.checkNotNullParameter(viewGroup, "root");
                Intrinsics.checkNotNullParameter(ecMediaChooseScene, "lifecycle");
                this.LJJIFFI = viewGroup;
                C2311881FUp c2311881FUp = this.LIZLLL.LJI;
                c2311881FUp.LIZIZ = false;
                c2311881FUp.LIZ = false;
            }
        };
        EcMediaChooseScene ecMediaChooseScene2 = (EcMediaChooseScene) aLambdaS538S0200000_13.l1;
        ViewGroup viewGroup2 = (ViewGroup) aLambdaS538S0200000_13.l0;
        Observable<T> observableHide = previewView.LJIILLIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        AConsumerS90S0100000_2 aConsumerS90S0100000_2 = new AConsumerS90S0100000_2(ecMediaChooseScene2, 88);
        Consumer<? super Throwable> consumer = C567970M9g.LIZ;
        Disposable disposableSubscribe = observableHide.subscribe(aConsumerS90S0100000_2, consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ecMediaChooseScene2.e.add(disposableSubscribe);
        Disposable disposableSubscribe2 = previewView.LIZLLL().subscribe(new AConsumerS91S0100000_3((Object) viewGroup2, 641), consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        ecMediaChooseScene2.e.add(disposableSubscribe2);
        return previewView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.11Fk] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        ?? EmptyList;
        String strOptString;
        List list = (List) aLambdaS538S0200000_13.l0;
        if (list != null) {
            EmptyList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(it.next());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ?? r2 = C19512111Fk.LIZIZ;
        JSONObject jSONObject = (JSONObject) aLambdaS538S0200000_13.l1;
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("uid");
        } else {
            strOptString = null;
        }
        JSONObject jSONObject2 = (JSONObject) aLambdaS538S0200000_13.l1;
        if (jSONObject2 != null) {
            strOptString2 = jSONObject2.optString("sec_uid");
        }
        return r2.getAwemeModel(EmptyList, strOptString, strOptString2, true, "general_search");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        C0M1X c0m1x;
        InterfaceC1688750twE interfaceC1688750twE;
        IBaseListFragmentPanel iBaseListFragmentPanelR2;
        ActivityResultCaller fragment = ((C2InternalFlowOpt2Component) aLambdaS538S0200000_13.l1).getFragment();
        Object viewModel = null;
        if ((fragment instanceof InterfaceC1688750twE) && (interfaceC1688750twE = (InterfaceC1688750twE) fragment) != null && (iBaseListFragmentPanelR2 = interfaceC1688750twE.r2()) != null) {
            if (!(iBaseListFragmentPanelR2 instanceof BaseListFragmentPanel)) {
                iBaseListFragmentPanelR2 = null;
            }
            BaseListFragmentPanel baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelR2;
            if (baseListFragmentPanel != null) {
                viewModel = baseListFragmentPanel.getViewModel();
            }
        }
        if (!(viewModel instanceof C0M1X) || (c0m1x = (C0M1X) viewModel) == null) {
            Map<Integer, C0M1X> value = ((C2InternalFlowOpt2Component) aLambdaS538S0200000_13.l1).LJJZ().b.getValue();
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            String eventType = ((InterfaceC1659530tB6) aLambdaS538S0200000_13.l0).getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c2VariableStore.getClass();
            return value.get(Integer.valueOf(C2VariableStore.LJIIIZ(eventType).LJIILL));
        }
        return c0m1x;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        int i;
        RecyclerView recyclerView;
        RefreshRecallHistoryComponent refreshRecallHistoryComponent = (RefreshRecallHistoryComponent) aLambdaS538S0200000_13.l1;
        ((List) aLambdaS538S0200000_13.l0).add(0, refreshRecallHistoryComponent.c);
        refreshRecallHistoryComponent.i = 1;
        refreshRecallHistoryComponent.LJJIIJZLJL().f = true;
        refreshRecallHistoryComponent.k = false;
        ThreadUtils.LIZ(refreshRecallHistoryComponent.g);
        if (Intrinsics.areEqual(refreshRecallHistoryComponent.LJJIIJZLJL().d.getValue(), Boolean.TRUE) && (i = ((Keva) refreshRecallHistoryComponent.e.getValue()).getInt("toast_show_count", 0)) < ((C0MEM) refreshRecallHistoryComponent.b.getValue()).LJII()) {
            ((Keva) refreshRecallHistoryComponent.e.getValue()).storeInt("toast_show_count", i + 1);
            C1B63 c1b63 = refreshRecallHistoryComponent.LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(recyclerView, rect);
                PopupToast popupToast = new PopupToast(refreshRecallHistoryComponent.LJIILIIL().getContext(), LayoutInflater.from(refreshRecallHistoryComponent.LJIILIIL().getContext()).inflate(R.layout.__res_0x7f0d10f5, (ViewGroup) null));
                popupToast.setShowOffset(0, rect.top + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                popupToast.makeShow(popupToast.getLENGTH_SHORT(), 48);
                refreshRecallHistoryComponent.h = popupToast;
            }
        }
        ThreadUtils.LIZJ(((C0MEM) refreshRecallHistoryComponent.b.getValue()).LIZLLL(), refreshRecallHistoryComponent.g);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        DataLoadStatus dataLoadStatus;
        C0MR7 adapter;
        RecyclerView recyclerView;
        ((BasePickerListUI) aLambdaS538S0200000_13.l1).refreshStatusView(((C0MQQ) aLambdaS538S0200000_13.l0).d);
        C0MQQ value = ((BasePickerListUI) aLambdaS538S0200000_13.l1).getUiState().getValue();
        if (value != null) {
            dataLoadStatus = value.d;
        } else {
            dataLoadStatus = null;
        }
        if (dataLoadStatus == DataLoadStatus.LOAD_FIRST_PAGE_FINISH && (recyclerView = ((BasePickerListUI) aLambdaS538S0200000_13.l1).getRecyclerView()) != null) {
            recyclerView.scrollToPosition(0);
        }
        C1841760xv1 c1841760xv1 = ((BasePickerListUI) aLambdaS538S0200000_13.l1).getParams().LJIIIIZZ.LIZ;
        if (c1841760xv1 != null && c1841760xv1.LIZIZ && (adapter = ((BasePickerListUI) aLambdaS538S0200000_13.l1).getAdapter()) != null) {
            adapter.y = true ^ ((C0MQQ) aLambdaS538S0200000_13.l0).b.isEmpty();
        }
        C0MR7 adapter2 = ((BasePickerListUI) aLambdaS538S0200000_13.l1).getAdapter();
        if (adapter2 == null) {
            return null;
        }
        adapter2.LLLLZLL(((C0MQQ) aLambdaS538S0200000_13.l0).b, ((BasePickerListUI) aLambdaS538S0200000_13.l1).getLogic().getListSectionMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewShootTogetherViewHolder, avatars.size=");
        List list = (List) aLambdaS538S0200000_13.l0;
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        sb.append(objValueOf);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        List list2 = (List) aLambdaS538S0200000_13.l0;
        if (list2 != null && !list2.isEmpty()) {
            AvatarCollectionLayout avatarCollectionLayout = ((NewShootTogetherCellUI) aLambdaS538S0200000_13.l1).participantsAvatarQueue;
            if (avatarCollectionLayout != null) {
                List<? extends IMUser> list3 = (List) aLambdaS538S0200000_13.l0;
                C569610MFo c569610MFo = new C569610MFo();
                c569610MFo.LIZ = UExKt.LIZIZ(18);
                c569610MFo.LIZIZ = UExKt.LIZIZ(14);
                c569610MFo.LIZJ = UExKt.LIZIZ(2);
                c569610MFo.LIZLLL = 6;
                c569610MFo.LJ = UExKt.LIZIZ(15);
                c569610MFo.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                c569610MFo.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
                avatarCollectionLayout.LIZ(list3, c569610MFo);
                avatarCollectionLayout.setVisibility(0);
            }
        } else {
            AvatarCollectionLayout avatarCollectionLayout2 = ((NewShootTogetherCellUI) aLambdaS538S0200000_13.l1).participantsAvatarQueue;
            if (avatarCollectionLayout2 != null) {
                avatarCollectionLayout2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewShootTogetherViewHolder, avatars.size=");
        List list = (List) aLambdaS538S0200000_13.l0;
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        sb.append(objValueOf);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        List list2 = (List) aLambdaS538S0200000_13.l0;
        if (list2 != null && !list2.isEmpty()) {
            AvatarCollectionLayout avatarCollectionLayout = ((NewShootTogetherViewHolder) aLambdaS538S0200000_13.l1).Q4;
            if (avatarCollectionLayout != null) {
                List<? extends IMUser> list3 = (List) aLambdaS538S0200000_13.l0;
                C569610MFo c569610MFo = new C569610MFo();
                c569610MFo.LIZ = UExKt.LIZIZ(18);
                c569610MFo.LIZIZ = UExKt.LIZIZ(14);
                c569610MFo.LIZJ = UExKt.LIZIZ(2);
                c569610MFo.LIZLLL = 6;
                c569610MFo.LJ = UExKt.LIZIZ(15);
                c569610MFo.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                c569610MFo.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
                avatarCollectionLayout.LIZ(list3, c569610MFo);
                avatarCollectionLayout.setVisibility(0);
            }
        } else {
            AvatarCollectionLayout avatarCollectionLayout2 = ((NewShootTogetherViewHolder) aLambdaS538S0200000_13.l1).Q4;
            if (avatarCollectionLayout2 != null) {
                avatarCollectionLayout2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        try {
            DmtStatusView dmtStatusView = (DmtStatusView) aLambdaS538S0200000_13.l0;
            TeenSubscribeFeedFragment teenSubscribeFeedFragment = (TeenSubscribeFeedFragment) aLambdaS538S0200000_13.l1;
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(teenSubscribeFeedFragment.getActivity());
            builder.title(R.string.__res_0x7f11b48d);
            Context context = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            builder.placeHolderDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0840bf));
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(teenSubscribeFeedFragment, 4188));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
            DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
            dmtDefaultView.setStatus(dmtDefaultStatusBuild);
            DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(dmtStatusView.getContext());
            dmtLoadingLayout.setBackground(ContextCompat.getDrawable(dmtStatusView.getContext(), R.drawable.__res_0x7f085d99));
            teenSubscribeFeedFragment.H = teenSubscribeFeedFragment.getLayoutInflater().inflate(R.layout.__res_0x7f0d3671, (ViewGroup) null);
            View viewInflate = teenSubscribeFeedFragment.getLayoutInflater().inflate(R.layout.__res_0x7f0d3672, (ViewGroup) null);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(teenSubscribeFeedFragment.getActivity());
            builderCreateDefaultBuilder.setEmptyView(teenSubscribeFeedFragment.H);
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            builderCreateDefaultBuilder.LJFF(viewInflate);
            builderCreateDefaultBuilder.LJIIIZ(dmtLoadingLayout);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.onColorModeChange(1);
            dmtStatusView.setUseScreenHeight((int) UIUtils.dip2Px(dmtStatusView.getContext(), 52.0f));
            dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            Intrinsics.checkNotNull(viewInflate);
            teenSubscribeFeedFragment.I = new TeenSubscribeRecommendPanel(viewInflate, teenSubscribeFeedFragment);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.rec6.ui.TeenSubscribeFeedFragment$initStatusView$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "initStatusView error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS538S0200000_13 aLambdaS538S0200000_13) {
        C552410Lem c552410Lem;
        Pair pairLIZ;
        String strLJ;
        Integer numLJFF;
        String strLJ2;
        int[] iArr;
        float[] fArr;
        String strLIZ;
        Object next;
        long jLongValue;
        List<Integer> listLIZJ;
        Integer numLIZIZ;
        RemoteImageView remoteImageView = ((C552320Led) aLambdaS538S0200000_13.l1).q;
        if (remoteImageView != null) {
            C1707880uR5.LIZLLL(remoteImageView);
        }
        Bitmap bitmap = null;
        if (IMStreakPetWidgetWebpExp.LIZ()) {
            long jLIZIZ = C20553215Nv.LIZIZ.LJJIII().LIZIZ();
            List<C552410Lem> listLJIILIIL = ((C552500Lev) aLambdaS538S0200000_13.l0).LJIILIIL();
            if (listLJIILIIL != null) {
                C552500Lev c552500Lev = (C552500Lev) aLambdaS538S0200000_13.l0;
                Iterator<T> it = listLJIILIIL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C552410Lem c552410Lem2 = (C552410Lem) next;
                        Long lLIZIZ = c552410Lem2.LIZIZ();
                        long jLongValue2 = 0;
                        if (lLIZIZ != null) {
                            jLongValue = lLIZIZ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue <= jLIZIZ) {
                            Long lLIZLLL = c552410Lem2.LIZLLL();
                            if (lLIZLLL != null) {
                                jLongValue2 = lLIZLLL.longValue();
                            }
                            if (jLIZIZ <= jLongValue2 && (listLIZJ = c552410Lem2.LIZJ()) != null) {
                                C552420Len c552420LenLJII = c552500Lev.LJII();
                                if (c552420LenLJII != null) {
                                    numLIZIZ = c552420LenLJII.LIZIZ();
                                } else {
                                    numLIZIZ = null;
                                }
                                if (CollectionsKt___CollectionsKt.contains(listLIZJ, numLIZIZ)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c552410Lem = (C552410Lem) next;
            } else {
                c552410Lem = null;
            }
            MultiColorGradientView multiColorGradientView = ((C552320Led) aLambdaS538S0200000_13.l1).p;
            if (multiColorGradientView != null) {
                C1707880uR5.LJFF(multiColorGradientView);
            }
            if (((C552320Led) aLambdaS538S0200000_13.l1).p != null) {
                if (c552410Lem != null) {
                    strLIZ = c552410Lem.LIZ();
                } else {
                    strLIZ = null;
                }
                pairLIZ = MultiColorGradientView.LIZ(strLIZ);
            } else {
                pairLIZ = null;
            }
            MultiColorGradientView multiColorGradientView2 = ((C552320Led) aLambdaS538S0200000_13.l1).p;
            if (multiColorGradientView2 != null) {
                if (pairLIZ != null) {
                    iArr = (int[]) pairLIZ.getFirst();
                    fArr = (float[]) pairLIZ.getSecond();
                } else {
                    iArr = null;
                    fArr = null;
                }
                multiColorGradientView2.b = iArr;
                multiColorGradientView2.c = fArr;
                multiColorGradientView2.invalidate();
            }
            if (c552410Lem != null) {
                strLJ = c552410Lem.LJ();
            } else {
                strLJ = null;
            }
            if (!TextUtils.isEmpty(strLJ) && c552410Lem != null && (numLJFF = c552410Lem.LJFF()) != null && numLJFF.intValue() == 0) {
                RemoteImageView remoteImageView2 = ((C552320Led) aLambdaS538S0200000_13.l1).q;
                if (remoteImageView2 != null) {
                    C1707880uR5.LJFF(remoteImageView2);
                }
                C555440Ljf c555440Ljf = new C555440Ljf(((C552320Led) aLambdaS538S0200000_13.l1).q);
                if (c552410Lem != null) {
                    strLJ2 = c552410Lem.LJ();
                } else {
                    strLJ2 = null;
                }
                c555440Ljf.LIZ.LIZLLL = strLJ2;
                c555440Ljf.LIZ("cause_IMWidgetEditFragment");
                c555440Ljf.LIZ.setAutoPlayAnimations(true);
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                ImageView imageView = ((C552320Led) aLambdaS538S0200000_13.l1).n;
                if (imageView != null) {
                    C552510Lew c552510LewLJI = ((C552500Lev) aLambdaS538S0200000_13.l0).LJI();
                    if (c552510LewLJI != null) {
                        bitmap = c552510LewLJI.LJIIIZ;
                    }
                    imageView.setImageBitmap(bitmap);
                }
            } else {
                C552510Lew c552510LewLJI2 = ((C552500Lev) aLambdaS538S0200000_13.l0).LJI();
                if (c552510LewLJI2 != null && c552510LewLJI2.LJIIIIZZ != null) {
                    ImageView imageView2 = ((C552320Led) aLambdaS538S0200000_13.l1).n;
                    if (imageView2 != null) {
                        C552510Lew c552510LewLJI3 = ((C552500Lev) aLambdaS538S0200000_13.l0).LJI();
                        if (c552510LewLJI3 != null) {
                            bitmap = c552510LewLJI3.LJIIIZ;
                        }
                        imageView2.setImageBitmap(bitmap);
                    }
                } else {
                    ImageView imageView3 = ((C552320Led) aLambdaS538S0200000_13.l1).n;
                    if (imageView3 != null) {
                        C552510Lew c552510LewLJI4 = ((C552500Lev) aLambdaS538S0200000_13.l0).LJI();
                        if (c552510LewLJI4 != null) {
                            bitmap = c552510LewLJI4.LJIIIZ;
                        }
                        imageView3.setImageBitmap(bitmap);
                    }
                    MultiColorGradientView multiColorGradientView3 = ((C552320Led) aLambdaS538S0200000_13.l1).p;
                    if (multiColorGradientView3 != null) {
                        C1707880uR5.LIZLLL(multiColorGradientView3);
                    }
                }
            }
        } else {
            ImageView imageView4 = ((C552320Led) aLambdaS538S0200000_13.l1).n;
            if (imageView4 != null) {
                C552510Lew c552510LewLJI5 = ((C552500Lev) aLambdaS538S0200000_13.l0).LJI();
                if (c552510LewLJI5 != null) {
                    bitmap = c552510LewLJI5.LJIIIZ;
                }
                imageView4.setImageBitmap(bitmap);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, TextWelcomeViewHolder textWelcomeViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = textWelcomeViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, HotspotCommentShareViewHolder hotspotCommentShareViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = hotspotCommentShareViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, ImVideoPublishShareViewNormalHolder imVideoPublishShareViewNormalHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = imVideoPublishShareViewNormalHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(Activity activity, GalleryPreviewParams galleryPreviewParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = galleryPreviewParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, DefaultViewHolder defaultViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = defaultViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(DmtStatusView dmtStatusView, TeenSubscribeFeedFragment teenSubscribeFeedFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = dmtStatusView;
        this.l1 = teenSubscribeFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(Context context, ECommerceMediaImportScene eCommerceMediaImportScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = eCommerceMediaImportScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS538S0200000_13(View view, ChatCallViewHolder chatCallViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = chatCallViewHolder;
    }
}
