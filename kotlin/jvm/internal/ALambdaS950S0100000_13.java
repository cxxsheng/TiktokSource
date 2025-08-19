package kotlin.jvm.internal;

import X.AbstractC1714740uc9;
import X.C03B7;
import X.C0FDZ;
import X.C0FEA;
import X.C0FF8;
import X.C0FQE;
import X.C0G0B;
import X.C0G5K;
import X.C0M32;
import X.C0M7I;
import X.C0MIK;
import X.C0MIT;
import X.C0MKI;
import X.C0MN7;
import X.C0MRZ;
import X.C0MUM;
import X.C0MUN;
import X.C0MUO;
import X.C1083130eBQ;
import X.C1373505Ja;
import X.C1405020mYb;
import X.C1405110mYk;
import X.C16ET;
import X.C1723450uqC;
import X.C1723810uqm;
import X.C1724700usD;
import X.C1726060uuP;
import X.C1729600v07;
import X.C1732430v4g;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C1AGN;
import X.C1AH0;
import X.C1AXJ;
import X.C1EAQ;
import X.C20433414qf;
import X.C2180391AEw;
import X.C2180941AGz;
import X.C2199921Awd;
import X.C2218291BlA;
import X.C539450Kyy;
import X.C546490LOq;
import X.C546670LPi;
import X.C548610LWu;
import X.C549580LaD;
import X.C551160Lcl;
import X.C554130LhY;
import X.C558070Lnu;
import X.C558280LoF;
import X.C562580LvB;
import X.C565400Lzj;
import X.C565530Lzw;
import X.C570480MIx;
import X.C571090MLg;
import X.C574770MZk;
import X.C575010Ma8;
import X.C575450Maq;
import X.C577120MdX;
import X.C847680X7b;
import X.InterfaceC1351250l9s;
import X.InterfaceC1702290uI4;
import X.InterfaceC1754250vds;
import X.InterfaceC1838040xp1;
import X.InterfaceC1850430y90;
import X.InterfaceC559030LpS;
import X.InterfaceC560570Lrw;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import Y.ASListenerS6S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.bullet.redirect.data.RedirectException;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.interest.action.AlbumCellVH;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestAlbumViewModel;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment;
import com.bytedance.ies.ugc.aweme.interest.api.AlbumErrorCode;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.OnDismissListener;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.fdleak.BuildConfig;
import com.common.utils.UExKt;
import com.im.infra.utils.NoDoubleClickUtils;
import com.im.platform.PlatformAbility;
import com.ixigua.create.publish.video.coverpick.other.PickFrameHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.route.ultra.C2FeedDetailDataSource;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.data.DataObserverComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.UGComponent;
import com.ss.android.ugc.aweme.detail.ultra.component.business.comment.CommentComponent;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason;
import com.ss.android.ugc.aweme.detail.ultra.context.LoadingState;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.detailfeed.newarch.DPPDataSource;
import com.ss.android.ugc.aweme.feed.digg.DiggAlienationResManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.ReportEventModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.voice.VoiceContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.askforcard.AskForCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatwallpapercard.ChatWallpaperCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare.CommandShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.comment.CommentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.comment.CommentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.creatorbatchinvitefans.CreatorBatchInviteFansCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.delivercard.DeliverCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.deliversetofcards.DeliverSetofCardsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.exchangeanswercard.ExchangeAnswerCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.hotspotcommentshare.HotspotCommentShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup.JoinFansGroupCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livechatchannelshare.LiveChatChannelShareCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onlypicture.OnlyPictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.promptcreatefansgroup.PromptCreateFansGroupCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallengesimple.ShareChallengeSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecollects.ShareCollectsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilation.ShareCompilationCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharefanscoupon.ShareFansCouponCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemerge.ShareMergeCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusic.ShareMusicCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple.ShareMusicSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture.SharePictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet.SharePlayletCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple.SharePlayletSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepoi.SharePoiCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharesticker.ShareStickerCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharestickersimple.ShareStickerSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetemplate.ShareTemplateCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareuser.ShareUserCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebactivitygood.ShareWebActivityGoodCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebinvite.ShareWebInviteCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.videoupdatetips.VideoUpdateTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive.VsLiveCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.EmojiReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.update.VideoUpdateTipsContent;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingActivity;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMEditPreviewFragment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.adapter.IMEditPreviewAdapter;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonCreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.groupsplitbill.GroupSplitBillCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether.NewShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shoottogether.ShootTogetherCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfer.TransferCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfergroup.TransferGroupCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommandShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PromptSource;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity;
import com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListApi;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2;
import com.ss.android.ugc.aweme.sidebar.component.watchlater.WatchLaterComponent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list.VisitorProfileAwemeListFragment;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableEmitter;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ALambdaS950S0100000_13 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(C554130LhY c554130LhY, int i) {
        super(2);
        this.$t = i;
        this.l0 = c554130LhY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(C2180941AGz c2180941AGz, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2180941AGz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(C1AH0 c1ah0, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1ah0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(Intent intent, int i) {
        super(2);
        this.$t = i;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(View.OnClickListener onClickListener, int i) {
        super(2);
        this.$t = i;
        this.l0 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS950S0100000_13(BaseMaterialSelectorViewModel baseMaterialSelectorViewModel, BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel2) {
        super(2);
        this.$t = baseMaterialSelectorViewModel2;
        this.l0 = baseMaterialSelectorViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(InterestGalleryFragment interestGalleryFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = interestGalleryFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(PickFrameHolder pickFrameHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = pickFrameHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(SearchNovelHelper searchNovelHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = searchNovelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(C2FeedDetailDataSource c2FeedDetailDataSource, int i) {
        super(2);
        this.$t = i;
        this.l0 = c2FeedDetailDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(CommentComponent commentComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(DPPDataSource dPPDataSource, int i) {
        super(2);
        this.$t = i;
        this.l0 = dPPDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(VoiceContainerUI voiceContainerUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = voiceContainerUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(AskForCardCellUI askForCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = askForCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(CommentCellUI commentCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(CreatorBatchInviteFansCellUI creatorBatchInviteFansCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = creatorBatchInviteFansCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(DeliverCardCellUI deliverCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = deliverCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(DeliverSetofCardsCellUI deliverSetofCardsCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = deliverSetofCardsCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ExchangeAnswerCardCellUI exchangeAnswerCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = exchangeAnswerCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(HotspotCommentShareCellUI hotspotCommentShareCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = hotspotCommentShareCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(JoinFansGroupCellUI joinFansGroupCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = joinFansGroupCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(OnlyPictureCellUI onlyPictureCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = onlyPictureCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(PromptCreateFansGroupCellUI promptCreateFansGroupCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = promptCreateFansGroupCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareChallengeSimpleCellUI shareChallengeSimpleCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareChallengeSimpleCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareCollectsCellUI shareCollectsCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareCollectsCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareCompilationCellUI shareCompilationCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareCompilationCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareFansCouponCellUI shareFansCouponCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareFansCouponCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareMergeCellUI shareMergeCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareMergeCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareMusicCellUI shareMusicCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareMusicCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(SharePictureCellUI sharePictureCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = sharePictureCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(SharePlayletCellUI sharePlayletCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = sharePlayletCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(SharePlayletSimpleCellUI sharePlayletSimpleCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = sharePlayletSimpleCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(SharePoiCellUI sharePoiCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = sharePoiCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareStickerCellUI shareStickerCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareStickerCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareStickerSimpleCellUI shareStickerSimpleCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareStickerSimpleCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareTemplateCellUI shareTemplateCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareTemplateCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareUserCellUI shareUserCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareUserCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareWebActivityGoodCellUI shareWebActivityGoodCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareWebActivityGoodCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareWebInviteCellUI shareWebInviteCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareWebInviteCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS950S0100000_13(SimplifyOnceViewCellUI simplifyOnceViewCellUI, SimplifyOnceViewCellUI<S> simplifyOnceViewCellUI2) {
        super(2);
        this.$t = simplifyOnceViewCellUI2;
        this.l0 = simplifyOnceViewCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(VideoUpdateTipsCellUI videoUpdateTipsCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoUpdateTipsCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(VsLiveCellUI vsLiveCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = vsLiveCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(EmojiReplyCellUI emojiReplyCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = emojiReplyCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(FilePreviewActivity filePreviewActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = filePreviewActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(IMEditPreviewFragment iMEditPreviewFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMEditPreviewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(EnterpriseImageCardCellUI enterpriseImageCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = enterpriseImageCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(GroupSplitBillCellUI groupSplitBillCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = groupSplitBillCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(NewShootTogetherCellUI newShootTogetherCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = newShootTogetherCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShootTogetherCellUI shootTogetherCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shootTogetherCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(TransferCellUI transferCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = transferCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(TransferGroupCellUI transferGroupCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = transferGroupCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareLongVideoContent shareLongVideoContent, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareLongVideoContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareFeedMorePickerLauncher shareFeedMorePickerLauncher, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareFeedMorePickerLauncher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(RemovedFriendListActivity removedFriendListActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = removedFriendListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(IMDBRepairActivityV2 iMDBRepairActivityV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMDBRepairActivityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(WatchLaterComponent watchLaterComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = watchLaterComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(VisitorProfileAwemeListFragment visitorProfileAwemeListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = visitorProfileAwemeListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS950S0100000_13(ObservableEmitter observableEmitter, ObservableEmitter<Unit> observableEmitter2) {
        super(2);
        this.$t = observableEmitter2;
        this.l0 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS950S0100000_13(Function1 function1, Function1<? super ResourceInfo, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS950S0100000_13(Function2 function2, Function2<Object, Object, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(UGComponent uGComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = uGComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ChatThemeSettingActivity chatThemeSettingActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatThemeSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(DataObserverComponent dataObserverComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = dataObserverComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(LiveChatChannelShareCellUI liveChatChannelShareCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveChatChannelShareCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ChatWallpaperCardCellUI chatWallpaperCardCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = chatWallpaperCardCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(CommandShareCellUI commandShareCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = commandShareCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(C03B7 c03b7, int i) {
        super(2);
        this.$t = i;
        this.l0 = c03b7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS950S0100000_13(ShareMusicSimpleCellUI shareMusicSimpleCellUI, int i) {
        super(2);
        this.$t = i;
        this.l0 = shareMusicSimpleCellUI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object state, Object cause) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(cause, "cause");
        ((Function2) aLambdaS950S0100000_13.l0).invoke(state, cause);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        return Boolean.valueOf(!((ObservableEmitter) aLambdaS950S0100000_13.l0).isDisposed());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String k = (String) obj;
        String v = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((C03B7) aLambdaS950S0100000_13.l0).LIZJ(v, k, false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List list = (List) obj;
        DataChangeReason reason = (DataChangeReason) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == DataChangeReason.INIT || reason == DataChangeReason.REFRESH) {
            ((CommentComponent) aLambdaS950S0100000_13.l0).d = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String source = (String) obj2;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!zBooleanValue) {
            ((VoiceContainerUI) aLambdaS950S0100000_13.l0).resetItemViewLayoutParams();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!C1373505Ja.LIZIZ(v, 500L)) {
            ((HotspotCommentShareCellUI) aLambdaS950S0100000_13.l0).enterFeedCommentPage(v);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        ResourceInfo info = (ResourceInfo) obj;
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(info, "info");
        ((Function1) aLambdaS950S0100000_13.l0).invoke(info);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View view = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ((View.OnClickListener) aLambdaS950S0100000_13.l0).onClick(view);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C1732430v4g.LJIIIZ((ShareLongVideoContent) aLambdaS950S0100000_13.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ObservableEmitter) aLambdaS950S0100000_13.l0).onError(new RedirectException(iIntValue, msg, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        ChatTheme chatTheme = (ChatTheme) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(chatTheme, "chatTheme");
        ((ChatThemeSettingActivity) aLambdaS950S0100000_13.l0).c4("choose_topic", chatTheme.getKey());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C1724700usD.LJIIL(((ShootTogetherCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMContact contact = (IMContact) obj2;
        Intrinsics.checkNotNullParameter(contact, "contact");
        ShareFeedMorePickerLauncher shareFeedMorePickerLauncher = (ShareFeedMorePickerLauncher) aLambdaS950S0100000_13.l0;
        BuildersKt__Builders_commonKt.launch$default(shareFeedMorePickerLauncher.c, null, null, new ShareFeedMorePickerLauncher$onGetCellTopPlaceParams$2$1(shareFeedMorePickerLauncher, contact, zBooleanValue, null), 3, null);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((PickFrameHolder) aLambdaS950S0100000_13.l0).e.invoke(Long.valueOf((long) Math.ceil(iIntValue / C548610LWu.LIZ())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        ISchemaData iSchemaData = ((SearchNovelHelper) aLambdaS950S0100000_13.l0).LJIIJ;
        c2218291BlA.getClass();
        C2218291BlA.LJIJJLI(iSchemaData, "history", "current");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List list = (List) obj;
        DataChangeReason reason = (DataChangeReason) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == DataChangeReason.UPDATE) {
            C2FeedDetailDataSource c2FeedDetailDataSource = (C2FeedDetailDataSource) aLambdaS950S0100000_13.l0;
            if (c2FeedDetailDataSource.c) {
                c2FeedDetailDataSource.c = false;
                IFeedViewHolder iFeedViewHolderLJIL = c2FeedDetailDataSource.LJIILL().Iw().LJIL();
                if (iFeedViewHolderLJIL != null) {
                    iFeedViewHolderLJIL.onViewHolderSelected(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List list = (List) obj;
        DataChangeReason reason = (DataChangeReason) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == DataChangeReason.LOAD_MORE_AUTO) {
            C554130LhY c554130LhY = (C554130LhY) aLambdaS950S0100000_13.l0;
            if (c554130LhY.b) {
                c554130LhY.LJIILL().Fu0().LJJIII(new ALambdaS897S0100000_13((C554130LhY) aLambdaS950S0100000_13.l0, 101));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (pair != null) {
            BaseMaterialSelectorViewModel baseMaterialSelectorViewModel = (BaseMaterialSelectorViewModel) aLambdaS950S0100000_13.l0;
            Object first = pair.getFirst();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (iIntValue2 < 0) {
                baseMaterialSelectorViewModel.fl1().add(-1, first);
            } else {
                baseMaterialSelectorViewModel.fl1().add(iIntValue2, first);
            }
        }
        if (iIntValue >= 0) {
            ((BaseMaterialSelectorViewModel) aLambdaS950S0100000_13.l0).fl1().LIZJ(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C0MIT c0mit = ShareMusicSimpleCellUI.Companion;
        ShareMusicSimpleCellUI shareMusicSimpleCellUI = (ShareMusicSimpleCellUI) aLambdaS950S0100000_13.l0;
        ShareMusicContent shareMusicContent = shareMusicSimpleCellUI.content;
        SessionInfo mSessionInfo = shareMusicSimpleCellUI.getMSessionInfo();
        c0mit.getClass();
        C0MIT.LIZ(shareMusicContent, mSessionInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SharePlayletContent sharePlayletContent = ((SharePlayletCellUI) aLambdaS950S0100000_13.l0).content;
        if ((sharePlayletContent instanceof SharePlayletContent) && sharePlayletContent != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://playlet/detail", "share_playlet_click");
            c16etLIZ.LIZJ.putExtra("playlet_id", sharePlayletContent.getSeriesId());
            c16etLIZ.LIZJ.putExtra("event_type", "chat");
            c16etLIZ.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SharePlayletContent sharePlayletContent = ((SharePlayletSimpleCellUI) aLambdaS950S0100000_13.l0).content;
        if ((sharePlayletContent instanceof SharePlayletContent) && sharePlayletContent != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://playlet/detail", "share_playlet_simple");
            c16etLIZ.LIZJ.putExtra("playlet_id", sharePlayletContent.getSeriesId());
            c16etLIZ.LIZJ.putExtra("event_type", "chat");
            c16etLIZ.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SharePoiCellUI sharePoiCellUI = (SharePoiCellUI) aLambdaS950S0100000_13.l0;
        SharePoiContent sharePoiContent = sharePoiCellUI.content;
        if ((sharePoiContent instanceof SharePoiContent) && sharePoiContent != null) {
            C570480MIx c570480MIx = SharePoiCellUI.Companion;
            MessageCardRequestManager messageCardRequestManager = sharePoiCellUI.getMessageCardRequestManager();
            Message currentMessage = sharePoiCellUI.getCurrentMessage();
            c570480MIx.getClass();
            C570480MIx.LIZ(messageCardRequestManager, currentMessage, sessionInfo, sharePoiContent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareWebActivityGoodCellUI shareWebActivityGoodCellUI = (ShareWebActivityGoodCellUI) aLambdaS950S0100000_13.l0;
        ShareWebContent shareWebContent = shareWebActivityGoodCellUI.content;
        if ((shareWebContent instanceof ShareWebContent) && shareWebContent != null) {
            MessageCardRequestManager messageCardRequestManager = shareWebActivityGoodCellUI.getMessageCardRequestManager();
            if (messageCardRequestManager != null) {
                messageCardRequestManager.LJI(shareWebActivityGoodCellUI.getCurrentMessage());
            }
            C575450Maq.LIZ(shareWebContent, v, shareWebActivityGoodCellUI.getCurrentMessage(), shareWebActivityGoodCellUI.getMSessionInfo(), shareWebActivityGoodCellUI.getUid(), shareWebActivityGoodCellUI.getMessageCardRequestManager());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareWebInviteCellUI shareWebInviteCellUI = (ShareWebInviteCellUI) aLambdaS950S0100000_13.l0;
        ShareWebContent shareWebContent = shareWebInviteCellUI.content;
        if ((shareWebContent instanceof ShareWebContent) && shareWebContent != null) {
            C575450Maq.LIZ(shareWebContent, v, shareWebInviteCellUI.getCurrentMessage(), ((ShareWebInviteCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo(), ((ShareWebInviteCellUI) aLambdaS950S0100000_13.l0).getUid(), ((ShareWebInviteCellUI) aLambdaS950S0100000_13.l0).getMessageCardRequestManager());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Message message = ((EmojiReplyCellUI) aLambdaS950S0100000_13.l0).currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (jLongValue == message.getIndex()) {
            ((EmojiReplyCellUI) aLambdaS950S0100000_13.l0).hide(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        ChatTheme chatTheme = (ChatTheme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(chatTheme, "chatTheme");
        C1849320y7D c1849320y7D = (C1849320y7D) ((ChatThemeSettingActivity) aLambdaS950S0100000_13.l0).Y3("topic_show");
        c1849320y7D.LJJIFFI("topic_key", chatTheme.getKey());
        c1849320y7D.LJIL(iIntValue + 1, "topic_rank");
        C1866710yZG.LJFF("chat_topic_setting", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter((C2180391AEw) obj2, "<unused var>");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d352f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new AlbumCellVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (Map) ((C2180941AGz) aLambdaS950S0100000_13.l0).f.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!NoDoubleClickUtils.isDoubleClick(it)) {
            C1724700usD.LJIIL(((NewShootTogetherCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int i;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aLambdaS950S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i = 8;
        } else {
            i = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS950S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int i;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aLambdaS950S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i = 8;
        } else {
            i = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS950S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int i;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aLambdaS950S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i = 8;
        } else {
            i = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS950S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int i;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aLambdaS950S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i = 8;
        } else {
            i = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS950S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        int i;
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        IMDBRepairActivityV2 iMDBRepairActivityV2 = (IMDBRepairActivityV2) aLambdaS950S0100000_13.l0;
        if (iMDBRepairActivityV2.isRepairing) {
            i = 8;
        } else {
            i = 7;
        }
        int leaveStatus = iMDBRepairActivityV2.getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS950S0100000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List list = (List) obj;
        DataChangeReason reason = (DataChangeReason) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == DataChangeReason.REFRESH) {
            UGComponent uGComponent = (UGComponent) aLambdaS950S0100000_13.l0;
            if (!uGComponent.d) {
                uGComponent.d = true;
                if (uGComponent.LJIILL().LJJIL().isShowShareAfterOpen()) {
                    ((UGComponent) aLambdaS950S0100000_13.l0).LJIILL().R90().showShareDialog(((UGComponent) aLambdaS950S0100000_13.l0).LJIILL().Iw().LJIJJ());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        InterfaceC1351250l9s c1405110mYk;
        C551160Lcl UltraDetailFeedContextImpl = (C551160Lcl) obj;
        NavigationParams it = (NavigationParams) obj2;
        Intrinsics.checkNotNullParameter(UltraDetailFeedContextImpl, "$this$UltraDetailFeedContextImpl");
        Intrinsics.checkNotNullParameter(it, "it");
        String stringExtra = ((Intent) aLambdaS950S0100000_13.l0).getStringExtra("ids");
        if (!(stringExtra instanceof String)) {
            stringExtra = null;
        }
        String stringExtra2 = ((Intent) aLambdaS950S0100000_13.l0).getStringExtra("cids");
        if (!(stringExtra2 instanceof String) || stringExtra2 == null) {
            stringExtra2 = "";
        }
        if (stringExtra != null) {
            c1405110mYk = new C1405020mYb(stringExtra, stringExtra2);
        } else {
            c1405110mYk = new C1405110mYk();
        }
        UltraOperatorWrapper ultraOperatorWrapper = new UltraOperatorWrapper(new ALambdaS897S0100000_13(c1405110mYk, 126));
        UltraDetailFeedContextImpl.getClass();
        UltraDetailFeedContextImpl.LIZJ = ultraOperatorWrapper;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List list = (List) obj;
        DataChangeReason reason = (DataChangeReason) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeDataChange  reason ");
        sb.append(reason);
        C546670LPi.LIZIZ("DPPDataSource", StringBuilderCache.release(sb));
        if (reason == DataChangeReason.REFRESH) {
            ((DPPDataSource) aLambdaS950S0100000_13.l0).LJIILL().R90().feedPlayerContext().LJJIZ();
            ((DPPDataSource) aLambdaS950S0100000_13.l0).d = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List<Message> listEmptyList;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!CommonExtKt.LJJJLL(((OnlyPictureCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage())) {
            OnlyPictureCellUI onlyPictureCellUI = (OnlyPictureCellUI) aLambdaS950S0100000_13.l0;
            if (onlyPictureCellUI.content != null) {
                Message currentMessage = onlyPictureCellUI.getCurrentMessage();
                AdapterController<Message> adapterController = ((OnlyPictureCellUI) aLambdaS950S0100000_13.l0).getAdapterController();
                if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                AbstractC1714740uc9 messageModel = ((OnlyPictureCellUI) aLambdaS950S0100000_13.l0).getMessageModel();
                SessionInfo mSessionInfo = ((OnlyPictureCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
                boolean z = ((OnlyPictureCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext() instanceof FragmentActivity;
                ((OnlyPictureCellUI) aLambdaS950S0100000_13.l0).getAdapterController();
                C1732430v4g.LJIIIIZZ(currentMessage, v, false, listEmptyList, messageModel, mSessionInfo);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareCompilationContent shareCompilationContent = ((ShareCompilationCellUI) aLambdaS950S0100000_13.l0).content;
        if ((shareCompilationContent instanceof ShareCompilationContent) && shareCompilationContent != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://mix/detail", "share_compilation_click");
            c16etLIZ.LIZJ.putExtra("mix_id", shareCompilationContent.getCompilationId());
            c16etLIZ.LIZJ.putExtra("event_type", "chat");
            c16etLIZ.LIZIZ();
            new C1854550yFe();
            C1854550yFe.LJIIJJI(shareCompilationContent.getCompilationId(), shareCompilationContent.getAuthorId());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        boolean z;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Message message = ((ShareFansCouponCellUI) aLambdaS950S0100000_13.l0).msg;
        if (message != null && message.getMsgType() == 94) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C571090MLg.LJI(((ShareFansCouponCellUI) aLambdaS950S0100000_13.l0).msg, "enterprise_click_company_message", null, null, 12);
        }
        ShareFansCouponCellUI shareFansCouponCellUI = (ShareFansCouponCellUI) aLambdaS950S0100000_13.l0;
        ShareFansCouponContent shareFansCouponContent = shareFansCouponCellUI.content;
        if ((shareFansCouponContent instanceof ShareFansCouponContent) && shareFansCouponContent != null) {
            Message currentMessage = shareFansCouponCellUI.getCurrentMessage();
            Context context = shareFansCouponCellUI.getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C577120MdX.LJII(shareFansCouponContent, currentMessage, context, true, shareFansCouponCellUI.content);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ((ShareMergeCellUI) aLambdaS950S0100000_13.l0).mob("click");
        C1724700usD.LJIILJJIL(((ShareMergeCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
        RenamedLruCache<Long, Message> renamedLruCache = ShareMergeShowActivity.h;
        Context context = ((ShareMergeCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Message currentMessage = ((ShareMergeCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
        C574770MZk c574770MZk = ShareMergeOpenPath.Companion;
        Message currentMessage2 = ((ShareMergeCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
        c574770MZk.getClass();
        C575010Ma8.LIZ(context, currentMessage, C574770MZk.LIZ(currentMessage2, sessionInfo));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String singleChatFromUserId;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ShareMusicCellUI shareMusicCellUI = (ShareMusicCellUI) aLambdaS950S0100000_13.l0;
        ShareMusicContent shareMusicContent = shareMusicCellUI.content;
        String conversationId = null;
        if ((shareMusicContent instanceof ShareMusicContent) && shareMusicContent != null) {
            String musicId = shareMusicContent.getMusicId();
            if (musicId == null) {
                musicId = "";
            }
            shareMusicCellUI.enterMusicDetailActivity(musicId, string);
            new C1854550yFe();
            String musicId2 = shareMusicContent.getMusicId();
            SessionInfo mSessionInfo = shareMusicCellUI.getMSessionInfo();
            if (mSessionInfo != null) {
                singleChatFromUserId = mSessionInfo.getSingleChatFromUserId();
            } else {
                singleChatFromUserId = null;
            }
            SessionInfo mSessionInfo2 = shareMusicCellUI.getMSessionInfo();
            if (mSessionInfo2 != null) {
                conversationId = mSessionInfo2.getConversationId();
            }
            C1854550yFe.LJIIL(musicId2, singleChatFromUserId, conversationId, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String itemId;
        List<Message> listEmptyList;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SharePictureContent content = ((SharePictureCellUI) aLambdaS950S0100000_13.l0).getContent();
        if (!(content instanceof SharePictureContent) || content == null || (itemId = content.getItemId()) == null) {
            itemId = "";
        }
        Message currentMessage = ((SharePictureCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
        AbstractC1714740uc9 messageModel = ((SharePictureCellUI) aLambdaS950S0100000_13.l0).getMessageModel();
        SessionInfo mSessionInfo = ((SharePictureCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
        AdapterController<Message> adapterController = ((SharePictureCellUI) aLambdaS950S0100000_13.l0).getAdapterController();
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1732430v4g.LJ(v, currentMessage, itemId, true, messageModel, mSessionInfo, listEmptyList, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareStickerCellUI shareStickerCellUI = (ShareStickerCellUI) aLambdaS950S0100000_13.l0;
        ShareStickerContent shareStickerContent = shareStickerCellUI.content;
        if ((shareStickerContent instanceof ShareStickerContent) && shareStickerContent != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://stickers/detail/", "share_sticker_click");
            c16etLIZ.LIZJ.putExtra("id", shareStickerContent.getStickerId());
            c16etLIZ.LIZIZ();
            new C1854550yFe();
            C1854550yFe.LJIJI(shareStickerContent.getStickerId());
            shareStickerCellUI.logStickerPropClick(shareStickerContent, shareStickerCellUI.getCurrentMessage(), "im_click_prop_detail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareStickerSimpleCellUI shareStickerSimpleCellUI = (ShareStickerSimpleCellUI) aLambdaS950S0100000_13.l0;
        ShareStickerContent shareStickerContent = shareStickerSimpleCellUI.content;
        if ((shareStickerContent instanceof ShareStickerContent) && shareStickerContent != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://stickers/detail/", "share_sticker_simple");
            c16etLIZ.LIZJ.putExtra("id", shareStickerContent.getStickerId());
            c16etLIZ.LIZIZ();
            new C1854550yFe();
            C1854550yFe.LJIJI(shareStickerContent.getStickerId());
            shareStickerSimpleCellUI.logStickerPropClick(shareStickerContent, shareStickerSimpleCellUI.getCurrentMessage(), "im_click_prop_detail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareTemplateCellUI shareTemplateCellUI = (ShareTemplateCellUI) aLambdaS950S0100000_13.l0;
        ShareTemplateContent shareTemplateContent = shareTemplateCellUI.content;
        if (shareTemplateContent != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(shareTemplateCellUI.getItemView().getContext(), "//mv/detail");
            smartRouteBuildRoute.withParam("mv_id", shareTemplateContent.getTemplateId());
            smartRouteBuildRoute.withParam("mv_type", shareTemplateContent.getMvType());
            smartRouteBuildRoute.withParam("mv_loki_id", shareTemplateContent.getMvLokiId());
            smartRouteBuildRoute.withParam("is_from_share", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("enter_from", "im_template_share_card");
            smartRouteBuildRoute.open();
            new C1854550yFe();
            String templateId = shareTemplateContent.getTemplateId();
            HashMap map = new HashMap(10);
            map.put("enter_from", "chat");
            map.put("template_id", templateId);
            C1866710yZG.LJFF("enter_template_detail", map);
            shareTemplateCellUI.logTemplateClick(shareTemplateContent, shareTemplateCellUI.currentMessage, "im_click_template_detail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        C1AGN initial = (C1AGN) obj;
        View it = (View) obj2;
        Intrinsics.checkNotNullParameter(initial, "$this$initial");
        Intrinsics.checkNotNullParameter(it, "it");
        View view = initial.getView(R.id.uje);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        C2180941AGz c2180941AGz = (C2180941AGz) aLambdaS950S0100000_13.l0;
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(c2180941AGz, 1114);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(c2180941AGz.getContext());
        builder.LIZLLL(R.drawable.__res_0x7f081850);
        builder.LJFF("网络错误");
        builder.LIZJ("请检查网络链接后重试");
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(((C2180941AGz) aLambdaS950S0100000_13.l0).getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceDarkTheme(Boolean.FALSE);
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        dmtStatusView.setUseScreenHeight(ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f07070c));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String lifeShareExt;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Bundle bundle = new Bundle();
        ShareUserContent shareUserContent = ((ShareUserCellUI) aLambdaS950S0100000_13.l0).content;
        if ((shareUserContent instanceof ShareUserContent) && shareUserContent != null && (lifeShareExt = shareUserContent.getLifeShareExt()) != null) {
            bundle.putString("life_share_ext", lifeShareExt);
        }
        C0MN7 c0mn7 = ShareUserCellUI.Companion;
        Message currentMessage = ((ShareUserCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
        ShareUserContent shareUserContent2 = ((ShareUserCellUI) aLambdaS950S0100000_13.l0).content;
        c0mn7.getClass();
        C0MN7.LIZ(currentMessage, shareUserContent2, bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        IMUser singleChatFromUser;
        String string;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        VideoUpdateTipsCellUI videoUpdateTipsCellUI = (VideoUpdateTipsCellUI) aLambdaS950S0100000_13.l0;
        VideoUpdateTipsContent videoUpdateTipsContent = videoUpdateTipsCellUI.content;
        String conversationId = null;
        if ((videoUpdateTipsContent instanceof VideoUpdateTipsContent) && videoUpdateTipsContent != null) {
            C0M32.LIZ = null;
            String uid = videoUpdateTipsContent.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String aid = videoUpdateTipsContent.getAid();
            if (aid != null) {
                str = aid;
            }
            videoUpdateTipsCellUI.enterDetailActivity(uid, str);
            SessionInfo mSessionInfo = videoUpdateTipsCellUI.getMSessionInfo();
            if (mSessionInfo != null) {
                singleChatFromUser = mSessionInfo.getSingleChatFromUser();
            } else {
                singleChatFromUser = null;
            }
            new C1854550yFe();
            SessionInfo mSessionInfo2 = videoUpdateTipsCellUI.getMSessionInfo();
            if (mSessionInfo2 != null) {
                conversationId = mSessionInfo2.getConversationId();
            }
            if (singleChatFromUser == null || (string = Integer.valueOf(singleChatFromUser.getFollowStatus()).toString()) == null) {
                string = "0";
            }
            HashMap map = new HashMap();
            map.put("conversation_id", conversationId);
            map.put("follow_relationship", string);
            C1866710yZG.LJFF("session_card_click", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        boolean z;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InterfaceC1702290uI4 messageHandle = ((GroupSplitBillCellUI) aLambdaS950S0100000_13.l0).getMessageHandle();
        if (messageHandle != null && !messageHandle.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C0MRZ.LIZIZ("GroupSplitBillViewHolder", "open transfer double click or view invalid: false");
        } else {
            Message currentMessage = ((GroupSplitBillCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
            GroupSplitBillContent groupSplitBillContent = ((GroupSplitBillCellUI) aLambdaS950S0100000_13.l0).content;
            if ((groupSplitBillContent instanceof GroupSplitBillContent) && groupSplitBillContent != null) {
                String orderNo = groupSplitBillContent.getOrderNo();
                if (TextUtils.isEmpty(orderNo)) {
                    C0MRZ.LIZIZ("GroupSplitBillViewHolder", "open transfer orderNumber invalid");
                } else {
                    Intrinsics.checkNotNull(orderNo);
                    C1AXJ.LIZ(currentMessage, orderNo, "chat_group");
                    C1724700usD.LJIIL(currentMessage);
                }
            } else {
                C1724700usD.LJIIL(currentMessage);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        FragmentActivity fragmentActivity;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InterfaceC1702290uI4 messageHandle = ((TransferCellUI) aLambdaS950S0100000_13.l0).getMessageHandle();
        if (messageHandle != null && !messageHandle.LIZJ()) {
            IMLog.LIZJ("open transfer double click or view invalid: false");
        } else {
            Context context = ((TransferCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                Message currentMessage = ((TransferCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
                TransferContent transferContent = ((TransferCellUI) aLambdaS950S0100000_13.l0).content;
                if ((transferContent instanceof TransferContent) && transferContent != null) {
                    String orderNo = transferContent.getOrderNo();
                    if (TextUtils.isEmpty(orderNo)) {
                        IMLog.LIZJ("open transfer orderNumber invalid");
                    } else {
                        Intrinsics.checkNotNull(orderNo);
                        C1AXJ.LIZIZ(fragmentActivity, currentMessage, orderNo, "", "", "", null);
                        C1724700usD.LJIIL(currentMessage);
                    }
                } else {
                    C1724700usD.LJIIL(currentMessage);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        FragmentActivity fragmentActivity;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        InterfaceC1702290uI4 messageHandle = ((TransferGroupCellUI) aLambdaS950S0100000_13.l0).getMessageHandle();
        if (messageHandle != null && !messageHandle.LIZJ()) {
            IMLog.LIZJ("open transfer double click or view invalid: false");
        } else {
            Context context = ((TransferGroupCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                Message currentMessage = ((TransferGroupCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
                TransferGroupContent transferGroupContent = ((TransferGroupCellUI) aLambdaS950S0100000_13.l0).content;
                if ((transferGroupContent instanceof TransferGroupContent) && transferGroupContent != null) {
                    String orderNo = transferGroupContent.getOrderNo();
                    if (TextUtils.isEmpty(orderNo)) {
                        IMLog.LIZJ("open transfer orderNumber invalid");
                    } else {
                        Intrinsics.checkNotNull(orderNo);
                        C1AXJ.LIZIZ(fragmentActivity, currentMessage, orderNo, "", "", "", null);
                        C1724700usD.LJIIL(currentMessage);
                    }
                } else {
                    C1724700usD.LJIIL(currentMessage);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        Context context;
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        InterfaceC1838040xp1 interfaceC1838040xp1 = ((ShareFeedMorePickerLauncher) aLambdaS950S0100000_13.l0).b;
        Context context2 = null;
        if (interfaceC1838040xp1 != null) {
            context = interfaceC1838040xp1.context();
        } else {
            context = null;
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        InterfaceC1838040xp1 interfaceC1838040xp12 = ((ShareFeedMorePickerLauncher) aLambdaS950S0100000_13.l0).b;
        if (interfaceC1838040xp12 != null) {
            context2 = interfaceC1838040xp12.context();
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
        builder.LJFF("暂无互相关注的人");
        builder.LIZJ("快去发现朋友页寻找你的朋友吧");
        builder.LIZ(ButtonStyle.SOLID, "发现朋友", new ACListenerS40S0100000_2(dmtDefaultView, 2886));
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        Context context;
        Intrinsics.checkNotNullParameter((Context) obj, "<unused var>");
        InterfaceC1838040xp1 interfaceC1838040xp1 = ((ShareFeedMorePickerLauncher) aLambdaS950S0100000_13.l0).b;
        Context context2 = null;
        if (interfaceC1838040xp1 != null) {
            context = interfaceC1838040xp1.context();
        } else {
            context = null;
        }
        DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
        InterfaceC1838040xp1 interfaceC1838040xp12 = ((ShareFeedMorePickerLauncher) aLambdaS950S0100000_13.l0).b;
        if (interfaceC1838040xp12 != null) {
            context2 = interfaceC1838040xp12.context();
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
        builder.LIZLLL(R.drawable.im_ic_picker_search_empty);
        builder.LJ(C0FDZ.LIZ(80), C0FDZ.LIZ(80));
        builder.LJFF("搜索结果为空");
        builder.LIZJ("没有搜到相关的联系人");
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        RemovedFriendListActivity removedFriendListActivity = (RemovedFriendListActivity) aLambdaS950S0100000_13.l0;
        removedFriendListActivity.getClass();
        if (!NetworkUtils.isNetworkAvailable(removedFriendListActivity)) {
            DmtToast.makeNeutralToast(removedFriendListActivity, "网络错误，请重试").show();
        } else {
            DmtStatusView dmtStatusView = removedFriendListActivity.e;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            RemovedFriendListApi.LIZ.getClass();
            C0G0B.LIZ(C0G5K.LIZIZ.clearRemovedFriendList()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(removedFriendListActivity, 631), 100), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(removedFriendListActivity, 632), 100));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clean_recently_removed_follow_card", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_type", "confirm")), "com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity", "com.ss.android.ugc.aweme.recentlyremoved.RemovedFriendListActivity$showClearRemovedFriendDialog$1", "invoke", "(Landroid/content/DialogInterface;I)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        long j;
        Aweme aweme = (Aweme) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Context context = ((WatchLaterComponent) aLambdaS950S0100000_13.l0).a.LIZ.getContext();
        if (context != null) {
            WatchLaterComponent watchLaterComponent = (WatchLaterComponent) aLambdaS950S0100000_13.l0;
            C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
            List<Aweme> list = watchLaterComponent.E;
            Bundle bundle = new Bundle();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            FragmentBundleDataDelegateKt.put(bundle, "aweme_id", aid);
            FragmentBundleDataDelegateKt.put(bundle, "ancestor_enter_method", "homepage_navigation");
            FragmentBundleDataDelegateKt.put(bundle, "watch_later_play_item_position", Integer.valueOf(iIntValue));
            FragmentBundleDataDelegateKt.put(bundle, "auto_show_dialog", Boolean.FALSE);
            WatchLaterInfoStruct watchLaterInfoStruct = aweme.watchLaterInfo;
            long j2 = -1;
            if (watchLaterInfoStruct != null) {
                j = watchLaterInfoStruct.addTimestamp;
            } else {
                j = -1;
            }
            FragmentBundleDataDelegateKt.put(bundle, "add_timestamp", Long.valueOf(j));
            WatchLaterInfoStruct watchLaterInfoStruct2 = aweme.watchLaterInfo;
            if (watchLaterInfoStruct2 != null) {
                j2 = watchLaterInfoStruct2.listNum;
            }
            FragmentBundleDataDelegateKt.put(bundle, "total_list_num", Long.valueOf(j2));
            c2199921Awd.LIZIZ(context, list, bundle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        C1AGN initial = (C1AGN) obj;
        View it = (View) obj2;
        Intrinsics.checkNotNullParameter(initial, "$this$initial");
        Intrinsics.checkNotNullParameter(it, "it");
        View view = initial.getView(R.id.uje);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        C1AH0 c1ah0 = (C1AH0) aLambdaS950S0100000_13.l0;
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(c1ah0, 1118);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(c1ah0.getContext());
        Context contextRequireContext = ((C1AH0) aLambdaS950S0100000_13.l0).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(contextRequireContext, R.drawable.__res_0x7f0816fe));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, aCListenerS40S0100000_2);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(((C1AH0) aLambdaS950S0100000_13.l0).getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setForceDarkTheme(Boolean.FALSE);
        dmtStatusView.setForceLightTheme(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String clickSchema;
        String trackInfo;
        String conversationId;
        String conversationId2;
        String string;
        String str;
        Message message;
        CollectCardContent collectCardContent;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(it) && (clickSchema = ((AskForCardCellUI) aLambdaS950S0100000_13.l0).getClickSchema()) != null && clickSchema.length() != 0) {
            C0MUM c0mum = ((AskForCardCellUI) aLambdaS950S0100000_13.l0).itemData;
            String string2 = null;
            if (c0mum != null && (collectCardContent = (CollectCardContent) c0mum.LIZIZ) != null) {
                trackInfo = collectCardContent.getTrackInfo();
            } else {
                trackInfo = null;
            }
            C1723810uqm.LIZ(trackInfo);
            C1724700usD.LJIIL(((AskForCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
            ((AskForCardCellUI) aLambdaS950S0100000_13.l0).logCardClickEvent();
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C0MUM c0mum2 = ((AskForCardCellUI) aLambdaS950S0100000_13.l0).itemData;
            if (c0mum2 != null && (message = c0mum2.LIZ) != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            Uri.Builder builderBuildUpon = Uri.parse(clickSchema).buildUpon();
            if (conversationLJII != null) {
                conversationId2 = conversationLJII.getConversationId();
            } else {
                conversationId2 = null;
            }
            builderBuildUpon.appendQueryParameter("conversation_id", conversationId2);
            if (conversationLJII != null) {
                string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
            } else {
                string = null;
            }
            builderBuildUpon.appendQueryParameter("conversation_short_id", string);
            if (conversationLJII != null) {
                string2 = Integer.valueOf(conversationLJII.getConversationType()).toString();
            }
            builderBuildUpon.appendQueryParameter("conversation_type", string2);
            if (((AskForCardCellUI) aLambdaS950S0100000_13.l0).getItem().LIZ.isSelf()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("is_send", str);
            builderBuildUpon.appendQueryParameter("message_id", String.valueOf(((AskForCardCellUI) aLambdaS950S0100000_13.l0).getItem().LIZ.getMsgId()));
            builderBuildUpon.appendQueryParameter("card_status", String.valueOf(((AskForCardCellUI) aLambdaS950S0100000_13.l0).currentStatus));
            C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_collect_card_page");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        long jLIZLLL = C558280LoF.LIZLLL(((ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0).conversation);
        if (!((ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().isSelf() && jLIZLLL != ((ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().getMsgId() && !CommonExtKt.LJJJLL(((ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage())) {
            ChatWallpaperHelper chatWallpaperHelperLIZ = C558280LoF.LIZ(((ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().getConversationId());
            if (chatWallpaperHelperLIZ != null) {
                ChatWallpaperCardCellUI chatWallpaperCardCellUI = (ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0;
                ChatWallpaperCardContent chatWallpaperCardContent = chatWallpaperCardCellUI.chatWallpaperCardContent;
                if (chatWallpaperCardContent != null && chatWallpaperCardContent.getEncryptUrlModel() != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("card state click ");
                    sb.append(chatWallpaperCardCellUI.getCurrentMessage().getMsgId());
                    sb.append(' ');
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    String conversationId = chatWallpaperCardCellUI.getCurrentMessage().getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    chatWallpaperHelperLIZ.LJIIIZ(conversationId, chatWallpaperCardContent.getEncryptUrlModel(), chatWallpaperCardCellUI.getCurrentMessage().getMsgId());
                }
            } else {
                IMLog.e("MessageViewHelper", "click share wallpaper, bug find chatWallpaperHelper is null");
            }
            C1724700usD.LJIIL(((ChatWallpaperCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String itemId;
        String str;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        CommandShareContent commandShareContent = ((CommandShareCellUI) aLambdaS950S0100000_13.l0).content;
        Map<String, String> mapBuilder = null;
        if ((commandShareContent instanceof CommandShareContent) && commandShareContent != null) {
            itemId = commandShareContent.getItemId();
        } else {
            itemId = null;
        }
        if (!TextUtils.isEmpty(itemId)) {
            IMLog.i("im_video_play", "enter detail from command share");
            SessionInfo mSessionInfo = ((CommandShareCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
            if (mSessionInfo != null && mSessionInfo.getChatType() == 3) {
                str = "group";
            } else {
                str = "private";
            }
            InterfaceC559030LpS interfaceC559030LpS = ((CommandShareCellUI) aLambdaS950S0100000_13.l0).eventMapBuilder;
            if (interfaceC559030LpS != null) {
                mapBuilder = interfaceC559030LpS.builder();
            }
            C1866710yZG.LJFF("token_video_card_click", mapBuilder);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1754250vds legacy = platformAbility.getLegacy();
            InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detail/");
            sb.append(itemId);
            C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb));
            c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", "chat");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("enter_method", "click_token_video_card");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("previous_page", "token");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_chat");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("extra_key_im_chat_type", str);
            legacy.LJIIL(c0mikLJJIJIIJIL.LIZIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String str;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        CommentState mState = ((CommentCellUI) aLambdaS950S0100000_13.l0).getMState();
        if (mState != null && mState.getValidate$im_chatroom_base_release()) {
            SessionInfo mSessionInfo = ((CommentCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
            if (mSessionInfo != null && mSessionInfo.getChatType() == 3) {
                str = "group";
            } else {
                str = "private";
            }
            CommentContent commentContent = ((CommentCellUI) aLambdaS950S0100000_13.l0).content;
            if ((commentContent instanceof CommentContent) && commentContent != null) {
                IMLog.i("im_video_play", "enter detail from comment");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                InterfaceC1754250vds legacy = platformAbility.getLegacy();
                Context context = v.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://aweme/detail/");
                sb.append(commentContent.getAwemeId());
                C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb));
                c0mikLJJIJIIJIL.LIZ.LIZIZ("refer", "chat");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("video_from", "from_chat");
                c0mikLJJIJIIJIL.LIZ.LIZIZ("extra_key_im_chat_type", str);
                c0mikLJJIJIIJIL.LIZ.LIZIZ("cid", commentContent.getCommentId());
                legacy.LJJIL((Activity) context, c0mikLJJIJIIJIL.LIZIZ());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String strLIZJ;
        String uid;
        String secUid;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        CreatorBatchInviteFansCellUI creatorBatchInviteFansCellUI = (CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0;
        Integer numValueOf = null;
        String uid2 = null;
        if (creatorBatchInviteFansCellUI.isSelfMessage) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/FansGroup/MasterState", "creator_batch_management_invite");
            User userLIZIZ = C0FQE.LIZIZ();
            if (userLIZIZ != null) {
                uid2 = userLIZIZ.getUid();
            }
            c16etLIZ.LIZJ.putExtra("from_user_id", uid2);
            c16etLIZ.LIZIZ();
        } else {
            SessionInfo mSessionInfo = creatorBatchInviteFansCellUI.getMSessionInfo();
            if (mSessionInfo != null) {
                ((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser = mSessionInfo.getSingleChatFromUser();
                IMUser iMUser = ((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser;
                if (iMUser == null || !iMUser.isBlocked()) {
                    if (UExKt.LIZJ(((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser).length() == 0) {
                        IMUser iMUser2 = ((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser;
                        if (iMUser2 != null) {
                            strLIZJ = iMUser2.getNickName();
                        } else {
                            strLIZJ = null;
                        }
                    } else {
                        strLIZJ = UExKt.LIZJ(((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser);
                    }
                    C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://im/FansGroup/GuestState", "creator_batch_management_invite");
                    IMUser iMUser3 = ((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser;
                    if (iMUser3 != null) {
                        uid = iMUser3.getUid();
                    } else {
                        uid = null;
                    }
                    c16etLIZ2.LIZJ.putExtra("from_user_id", uid);
                    c16etLIZ2.LIZJ.putExtra("from_user_name", strLIZJ);
                    IMUser iMUser4 = ((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser;
                    if (iMUser4 != null) {
                        secUid = iMUser4.getSecUid();
                    } else {
                        secUid = null;
                    }
                    c16etLIZ2.LIZJ.putExtra("from_user_sec_uid", secUid);
                    IMUser iMUser5 = ((CreatorBatchInviteFansCellUI) aLambdaS950S0100000_13.l0).localUser;
                    if (iMUser5 != null) {
                        numValueOf = Integer.valueOf(iMUser5.getFollowStatus());
                    }
                    c16etLIZ2.LIZJ.putExtra("follow_status", numValueOf);
                    c16etLIZ2.LIZJ.putExtra("enter_from", "chat");
                    c16etLIZ2.LIZJ.putExtra("previous_page", "chat");
                    c16etLIZ2.LIZIZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String clickSchema;
        String trackInfo;
        String conversationId;
        String conversationId2;
        String string;
        String str;
        Message message;
        CollectCardContent collectCardContent;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(it) && (clickSchema = ((DeliverCardCellUI) aLambdaS950S0100000_13.l0).getClickSchema()) != null && clickSchema.length() != 0) {
            C1724700usD.LJIIL(((DeliverCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
            ((DeliverCardCellUI) aLambdaS950S0100000_13.l0).logCardClickEvent();
            C0MUN c0mun = ((DeliverCardCellUI) aLambdaS950S0100000_13.l0).itemData;
            String string2 = null;
            if (c0mun != null && (collectCardContent = (CollectCardContent) c0mun.LIZIZ) != null) {
                trackInfo = collectCardContent.getTrackInfo();
            } else {
                trackInfo = null;
            }
            C1723810uqm.LIZ(trackInfo);
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C0MUN c0mun2 = ((DeliverCardCellUI) aLambdaS950S0100000_13.l0).itemData;
            if (c0mun2 != null && (message = c0mun2.LIZ) != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            Uri.Builder builderBuildUpon = Uri.parse(clickSchema).buildUpon();
            if (conversationLJII != null) {
                conversationId2 = conversationLJII.getConversationId();
            } else {
                conversationId2 = null;
            }
            builderBuildUpon.appendQueryParameter("conversation_id", conversationId2);
            if (conversationLJII != null) {
                string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
            } else {
                string = null;
            }
            builderBuildUpon.appendQueryParameter("conversation_short_id", string);
            if (conversationLJII != null) {
                string2 = Integer.valueOf(conversationLJII.getConversationType()).toString();
            }
            builderBuildUpon.appendQueryParameter("conversation_type", string2);
            if (((DeliverCardCellUI) aLambdaS950S0100000_13.l0).getItem().LIZ.isSelf()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("is_send", str);
            builderBuildUpon.appendQueryParameter("message_id", String.valueOf(((DeliverCardCellUI) aLambdaS950S0100000_13.l0).getItem().LIZ.getMsgId()));
            builderBuildUpon.appendQueryParameter("card_status", String.valueOf(((DeliverCardCellUI) aLambdaS950S0100000_13.l0).currentStatus));
            C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_collect_card_page");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String clickSchema;
        String conversationId;
        String conversationId2;
        String string;
        String str;
        Message message;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(it) && (clickSchema = ((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).getClickSchema()) != null && clickSchema.length() != 0) {
            C1724700usD.LJIIL(((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
            ((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).logCardClickEvent();
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            C0MUO c0muo = ((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).itemData;
            String string2 = null;
            if (c0muo != null && (message = c0muo.LIZ) != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
            Uri.Builder builderBuildUpon = Uri.parse(clickSchema).buildUpon();
            if (conversationLJII != null) {
                conversationId2 = conversationLJII.getConversationId();
            } else {
                conversationId2 = null;
            }
            builderBuildUpon.appendQueryParameter("conversation_id", conversationId2);
            if (conversationLJII != null) {
                string = Long.valueOf(conversationLJII.getConversationShortId()).toString();
            } else {
                string = null;
            }
            builderBuildUpon.appendQueryParameter("conversation_short_id", string);
            if (conversationLJII != null) {
                string2 = Integer.valueOf(conversationLJII.getConversationType()).toString();
            }
            builderBuildUpon.appendQueryParameter("conversation_type", string2);
            if (((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).getItem().LIZ.isSelf()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            builderBuildUpon.appendQueryParameter("is_send", str);
            builderBuildUpon.appendQueryParameter("message_id", String.valueOf(((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).getItem().LIZ.getMsgId()));
            builderBuildUpon.appendQueryParameter("card_status", String.valueOf(((DeliverSetofCardsCellUI) aLambdaS950S0100000_13.l0).currentStatus));
            C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_collect_card_page");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        SessionInfo mSessionInfo;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ClickUtils.LIZ.getClass();
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(it)) {
            ExchangeAnswerCardCellUI exchangeAnswerCardCellUI = (ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0;
            if (exchangeAnswerCardCellUI.content != null && exchangeAnswerCardCellUI.getCurrentMessage() != null) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().getConversationId());
                SessionInfo mSessionInfo2 = ((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
                if ((mSessionInfo2 == null || !mSessionInfo2.isThreadChat()) && ((mSessionInfo = ((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo()) == null || !mSessionInfo.isThreadRoot())) {
                    if (conversationLJII != null && conversationLJII.isGroupChat() && !ConversationExtKt.LLJILLL(conversationLJII) && !ConversationExtKt.LLILZ(conversationLJII)) {
                        DuxToast.showText(((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext(), C0FEA.LIZ(R.string.__res_0x7f113ef9));
                    } else {
                        C1732430v4g.LJI(((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage(), ((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).content, "answer_detail", "chat");
                        C1724700usD.LJIIL(((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
                    }
                }
            } else {
                C1724700usD.LJIIL(((ExchangeAnswerCardCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        boolean z;
        String roomOwnerId;
        String schema;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            Activity activityLJ = C1740710vI2.LJ();
            if (activityLJ != null) {
                C1745020vOz.LJII(activityLJ, R.string.__res_0x7f116154, 0, 12);
            }
        } else {
            EventBusWrapper.post(new IMLiveRoomCloseEvent());
            LiveChannelShareContent liveChannelShareContent = ((LiveChatChannelShareCellUI) aLambdaS950S0100000_13.l0).currentContent;
            if (liveChannelShareContent != null && liveChannelShareContent.getRoomStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LiveChannelShareContent liveChannelShareContent2 = ((LiveChatChannelShareCellUI) aLambdaS950S0100000_13.l0).currentContent;
                if (liveChannelShareContent2 != null && (schema = liveChannelShareContent2.getSchema()) != null) {
                    String string = Uri.parse(schema).buildUpon().appendQueryParameter("enter_from_merge", "chat").appendQueryParameter("enter_method", "live_cover").build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C16ET c16etLIZ = C1726060uuP.LIZ(string, "live_chat_channel_invite");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }
            } else {
                LiveChannelShareContent liveChannelShareContent3 = ((LiveChatChannelShareCellUI) aLambdaS950S0100000_13.l0).currentContent;
                if (liveChannelShareContent3 != null && liveChannelShareContent3.getRoomStatus() == 1) {
                    C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://user/profile/", "live_chat_channel_invite");
                    c16etLIZ2.LJFF = "smart_router";
                    LiveChannelShareContent liveChannelShareContent4 = ((LiveChatChannelShareCellUI) aLambdaS950S0100000_13.l0).currentContent;
                    String roomOwnerSecId = null;
                    if (liveChannelShareContent4 != null) {
                        roomOwnerId = liveChannelShareContent4.getRoomOwnerId();
                    } else {
                        roomOwnerId = null;
                    }
                    c16etLIZ2.LIZJ.putExtra("uid", roomOwnerId);
                    LiveChannelShareContent liveChannelShareContent5 = ((LiveChatChannelShareCellUI) aLambdaS950S0100000_13.l0).currentContent;
                    if (liveChannelShareContent5 != null) {
                        roomOwnerSecId = liveChannelShareContent5.getRoomOwnerSecId();
                    }
                    c16etLIZ2.LIZJ.putExtra("sec_user_id", roomOwnerSecId);
                    c16etLIZ2.LIZJ.putExtra("enter_from", "chat");
                    c16etLIZ2.LIZIZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String secUid;
        String conversationId;
        IMUser singleChatFromUser;
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SessionInfo mSessionInfo = ((PromptCreateFansGroupCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
        String uid = null;
        if ((mSessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) mSessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            secUid = fromUser.getSecUid();
        } else {
            secUid = null;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        SessionInfo mSessionInfo2 = ((PromptCreateFansGroupCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
        if (mSessionInfo2 != null) {
            conversationId = mSessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_prompt_create_group_has_click");
        sb.append(conversationId);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        SessionInfo mSessionInfo3 = ((PromptCreateFansGroupCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
        if ((mSessionInfo3 instanceof SingleSessionInfo) && mSessionInfo3 != null && (singleChatFromUser = mSessionInfo3.getSingleChatFromUser()) != null) {
            uid = singleChatFromUser.getUid();
        }
        HashMap map = new HashMap();
        map.put("author_id", uid);
        C1866710yZG.LJFF("click_chat_create_group_notice", map);
        CommonCreatorFansGroupApi.LIZ.getClass();
        Single.fromObservable(CommonCreatorFansGroupApi.Companion.LIZIZ.getValue().promptCreateGroup(secUid, Integer.valueOf(PromptSource.PRIVATE_CHAT.getSource()))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13((PromptCreateFansGroupCellUI) aLambdaS950S0100000_13.l0, 285), 44), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13((PromptCreateFansGroupCellUI) aLambdaS950S0100000_13.l0, 286), 44));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String challengeId;
        Boolean boolValueOf;
        String str;
        String singleChatFromUserId;
        ShareChallengeContent shareChallengeContent;
        ShareChallengeContent shareChallengeContent2;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C0MKI c0mki = ((ShareChallengeSimpleCellUI) aLambdaS950S0100000_13.l0).itemData;
        String conversationId = null;
        if (c0mki != null && (shareChallengeContent2 = (ShareChallengeContent) c0mki.LIZIZ) != null) {
            challengeId = shareChallengeContent2.getChallengeId();
        } else {
            challengeId = null;
        }
        C0MKI c0mki2 = ((ShareChallengeSimpleCellUI) aLambdaS950S0100000_13.l0).itemData;
        if (c0mki2 != null && (shareChallengeContent = (ShareChallengeContent) c0mki2.LIZIZ) != null) {
            boolValueOf = Boolean.valueOf(shareChallengeContent.isCommerce());
        } else {
            boolValueOf = null;
        }
        if (challengeId != null && boolValueOf != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            boolean zLJLLILLLL = platformAbility.getSearch().LJLLILLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://challenge/detail/");
            sb.append(challengeId);
            String strRelease = StringBuilderCache.release(sb);
            if (zLJLLILLLL) {
                strRelease = StringsKt__StringsJVMKt.replace$default(strRelease, "challenge/detail", "topic/detail", false, 4, (Object) null);
            }
            InterfaceC1754250vds legacy = platformAbility.getLegacy();
            C0MIK c0mikLJJIJIIJIL = platformAbility.getLegacy().LJJIJIIJIL(strRelease);
            if (boolValueOf.booleanValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c0mikLJJIJIIJIL.LIZ.LIZIZ("is_commerce", str);
            c0mikLJJIJIIJIL.LIZ.LIZIZ("enter_from", "chat");
            c0mikLJJIJIIJIL.LIZ.LIZIZ("process_id", string);
            c0mikLJJIJIIJIL.LIZ.LIZIZ("cid", challengeId);
            legacy.LJIIL(c0mikLJJIJIIJIL.LIZIZ());
            new C1854550yFe();
            SessionInfo mSessionInfo = ((ShareChallengeSimpleCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
            if (mSessionInfo != null) {
                singleChatFromUserId = mSessionInfo.getSingleChatFromUserId();
            } else {
                singleChatFromUserId = null;
            }
            SessionInfo mSessionInfo2 = ((ShareChallengeSimpleCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
            if (mSessionInfo2 != null) {
                conversationId = mSessionInfo2.getConversationId();
            }
            C1854550yFe.LJIJJ(challengeId, singleChatFromUserId, conversationId);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        long jLongValue;
        View view = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ShareCollectsContent content = ((ShareCollectsCellUI) aLambdaS950S0100000_13.l0).getContent();
        if ((content instanceof ShareCollectsContent) && content != null) {
            C1866710yZG.LJFF("chat_favourite_folder_click", C1866710yZG.LIZLLL().builder());
            InterfaceC1850430y90 profile = PlatformAbility.LIZIZ.getProfile();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bundle bundle = new Bundle();
            bundle.putInt("user_favorites_type_key", 0);
            Long collectsId = content.getCollectsId();
            if (collectsId != null) {
                jLongValue = collectsId.longValue();
            } else {
                jLongValue = 0;
            }
            bundle.putLong("folder_id", jLongValue);
            bundle.putLong("state_enter_from", 1L);
            bundle.putString("enter_from", "chat");
            bundle.putBoolean("open_fav_detail", true);
            profile.LIZIZ(context, bundle);
            MessageCardRequestManager messageCardRequestManager = ((ShareCollectsCellUI) aLambdaS950S0100000_13.l0).getMessageCardRequestManager();
            if (messageCardRequestManager != null) {
                messageCardRequestManager.LJII(((ShareCollectsCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        ShareVsLiveContent shareVsLiveContent;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (Intrinsics.areEqual(v, ((VsLiveCellUI) aLambdaS950S0100000_13.l0).getMHolderContext().getContentView()) && (shareVsLiveContent = ((VsLiveCellUI) aLambdaS950S0100000_13.l0).content) != null) {
            Intrinsics.checkNotNull(shareVsLiveContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent");
            Integer roomStageType = shareVsLiveContent.getRoomStageType();
            if (roomStageType != null && roomStageType.intValue() == 3) {
                C1745020vOz.LJIIIIZZ(((VsLiveCellUI) aLambdaS950S0100000_13.l0).context, "该节目暂时无法播放", 0, 12);
            } else if (!PlatformAbility.LIZIZ.getLive().isLiveAvailable()) {
                C1745020vOz.LJII(((VsLiveCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext(), R.string.__res_0x7f1143eb, 0, 12);
                ((VsLiveCellUI) aLambdaS950S0100000_13.l0).jumpToProfile();
            } else {
                EventBusWrapper.post(new IMLiveRoomCloseEvent());
                C1726060uuP.LIZIZ(((VsLiveCellUI) aLambdaS950S0100000_13.l0).schema(), "vs_live");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        FilePreviewActivity filePreviewActivity = (FilePreviewActivity) aLambdaS950S0100000_13.l0;
        filePreviewActivity.getClass();
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message = filePreviewActivity.e;
        Message message2 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
            message = null;
        }
        Conversation conversationLJI = c20433414qfLIZ.LJI(Long.valueOf(message.getConversationShortId()));
        if (conversationLJI != null) {
            if (conversationLJI.isGroupChat()) {
                Message message3 = filePreviewActivity.e;
                if (message3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                } else {
                    message2 = message3;
                }
                ConversationExtKt.LLJL(conversationLJI, filePreviewActivity, CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(message2.getMsgId())), GsonUtil.LJIIJJI(new ReportEventModel("")), "media_detail_popup");
            } else {
                C0FF8 c0ff8 = new C0FF8();
                Message message4 = filePreviewActivity.e;
                if (message4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                    message4 = null;
                }
                c0ff8.LIZ.LIZ = String.valueOf(message4.getSender());
                Message message5 = filePreviewActivity.e;
                if (message5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
                } else {
                    message2 = message5;
                }
                c0ff8.LIZ.LIZIZ = message2.getSecSender();
                c0ff8.LIZ.LJ = "conversationReport";
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS486S0200000_13(conversationLJI, filePreviewActivity, 82));
            }
        }
        ((FilePreviewActivity) aLambdaS950S0100000_13.l0).Z3("report", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        HashMap<Long, Object> mapLIZLLL;
        Object obj3;
        HashMap<Long, Object> mapLIZLLL2;
        List<MediaModel> list = (List) obj;
        ((Boolean) obj2).booleanValue();
        if (list != null && ((IMEditPreviewFragment) aLambdaS950S0100000_13.l0).isViewValid() && list != null) {
            IMEditPreviewFragment iMEditPreviewFragment = (IMEditPreviewFragment) aLambdaS950S0100000_13.l0;
            ArrayList arrayList = new ArrayList();
            for (MediaModel mediaModel : list) {
                MediaModel mediaModelClone = mediaModel.clone();
                InterfaceC560570Lrw interfaceC560570Lrw = iMEditPreviewFragment.MV().B;
                if (interfaceC560570Lrw != null && (mapLIZLLL = interfaceC560570Lrw.LIZLLL()) != null && true == mapLIZLLL.containsKey(Long.valueOf(mediaModel.getId()))) {
                    InterfaceC560570Lrw interfaceC560570Lrw2 = iMEditPreviewFragment.MV().B;
                    if (interfaceC560570Lrw2 != null && (mapLIZLLL2 = interfaceC560570Lrw2.LIZLLL()) != null) {
                        obj3 = mapLIZLLL2.get(Long.valueOf(mediaModel.getId()));
                    } else {
                        obj3 = null;
                    }
                    C0M7I.LJIIIZ(mediaModelClone, obj3);
                }
                arrayList.add(mediaModelClone);
            }
            IMEditPreviewAdapter iMEditPreviewAdapterJV = iMEditPreviewFragment.JV();
            iMEditPreviewAdapterJV.getClass();
            iMEditPreviewAdapterJV.getData().clear();
            iMEditPreviewAdapterJV.getData().addAll(arrayList);
            iMEditPreviewAdapterJV.a.H = iMEditPreviewAdapterJV.getData().size();
            iMEditPreviewAdapterJV.notifyDataSetChanged();
            iMEditPreviewFragment.JV().LLLLIL(iMEditPreviewFragment.MV().El1().getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$61(kotlin.jvm.internal.ALambdaS950S0100000_13 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            android.view.View r5 = (android.view.View) r5
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent r0 = r0.currentContent
            r3 = 0
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.enterprise.messagecard.model.image.MicroAppInfoModel r0 = r0.getMicroAppInfo()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent r0 = r0.currentContent
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.enterprise.messagecard.model.image.MicroAppInfoModel r0 = r0.getMicroAppInfo()
            if (r0 == 0) goto Ld3
            java.lang.String r0 = r0.getSchema()
        L2f:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L64
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0ung r2 = r0.getMiniApp()
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            android.view.View r0 = r0.getItemView()
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent r0 = r0.currentContent
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.enterprise.messagecard.model.image.MicroAppInfoModel r0 = r0.getMicroAppInfo()
            if (r0 == 0) goto Ld1
            java.lang.String r0 = r0.getSchema()
        L5e:
            boolean r0 = r2.openMiniApp(r1, r0)
            if (r0 != 0) goto L97
        L64:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent r0 = r0.currentContent
            if (r0 == 0) goto Lcf
            java.lang.String r0 = r0.getLinkUrl()
        L70:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L97
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.setting.ImForceSecLinkForEnterpriseSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent r0 = r0.currentContent
            if (r0 == 0) goto Lab
            java.lang.String r2 = r0.getLinkUrl()
        L90:
            java.lang.String r1 = "open_enterprise_data_detail"
            java.lang.String r0 = "smart_router"
            X.C1726060uuP.LIZJ(r2, r1, r0)
        L97:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            X.0uL2 r0 = r0.getItem()
            com.bytedance.im.core.model.Message r2 = r0.LIZ
            java.lang.String r1 = "enterprise_click_company_message"
            r0 = 12
            X.C571090MLg.LJI(r2, r1, r3, r3, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lab:
            r2 = r3
            goto L90
        Lad:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            android.view.View r0 = r0.getItemView()
            android.content.Context r1 = r0.getContext()
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI r0 = (com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterpriseimagecard.EnterpriseImageCardCellUI) r0
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image.EnterpriseImageCardContent r0 = r0.currentContent
            if (r0 == 0) goto Lcd
            java.lang.String r0 = r0.getLinkUrl()
        Lc5:
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
            goto L97
        Lcd:
            r0 = r3
            goto Lc5
        Lcf:
            r0 = r3
            goto L70
        Ld1:
            r0 = r3
            goto L5e
        Ld3:
            r0 = r3
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS950S0100000_13.invoke$61(kotlin.jvm.internal.ALambdaS950S0100000_13, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String aid;
        C1EAQ c1eaqLIZ;
        View view = (View) obj;
        Aweme aweme = (Aweme) obj2;
        VisitorProfileAwemeListFragment visitorProfileAwemeListFragment = (VisitorProfileAwemeListFragment) aLambdaS950S0100000_13.l0;
        visitorProfileAwemeListFragment.getClass();
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(view)) {
            if (aweme != null && !NetworkStateManager.getInstance().LIZ()) {
                Context context = visitorProfileAwemeListFragment.getContext();
                Intrinsics.checkNotNull(context);
                DuxToast.showText(context, R.string.__res_0x7f110acc);
            } else {
                StringBuilder sb = new StringBuilder();
                Collection collection = visitorProfileAwemeListFragment.uV().mItems;
                if (collection != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : collection) {
                        if (!TextUtils.isEmpty(((Aweme) obj3).getAid())) {
                            arrayList.add(obj3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        sb.append(((Aweme) next).getAid());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        i = i2;
                    }
                }
                DetailFeedParam detailFeedParam = new DetailFeedParam();
                Bundle bundle = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                detailFeedParam.setAid(aid);
                detailFeedParam.setIds(sb.toString());
                detailFeedParam.setEventType("personal_homepage");
                detailFeedParam.setTabName("like");
                detailFeedParam.setPageType(78);
                if (view == null) {
                    c1eaqLIZ = null;
                } else {
                    c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                }
                DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
                Context context2 = visitorProfileAwemeListFragment.getContext();
                Intrinsics.checkNotNull(context2);
                DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context2);
                detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                Collection collectionEmptyList = visitorProfileAwemeListFragment.uV().mItems;
                if (collectionEmptyList == null) {
                    collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, collectionEmptyList);
                detailFeedRouterBuildRoute.listener((IDetailFeedListener) visitorProfileAwemeListFragment.k.getValue(), visitorProfileAwemeListFragment.getViewLifecycleOwner());
                if (c1eaqLIZ != null) {
                    bundle = c1eaqLIZ.toBundle();
                }
                detailFeedRouterBuildRoute.withBundleAnimation(bundle);
                detailFeedRouterBuildRoute.open();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        Throwable cause;
        C1AGN bindError = (C1AGN) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(bindError, "$this$bindError");
        ApiException apiException = null;
        if (th != null) {
            cause = th.getCause();
        } else {
            cause = null;
        }
        if (cause instanceof ApiServerException) {
            apiException = (ApiException) cause;
        }
        if (apiException != null && apiException.getErrorCode() == AlbumErrorCode.ACTIVITY_INVALID.getValue()) {
            View view = bindError.getView(R.id.f83);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.vacant.DuxVacantView");
            DuxVacantView duxVacantView = (DuxVacantView) view;
            Context context = duxVacantView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            duxVacantView.setStatusImage(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f08347f));
            duxVacantView.disableAutoFitImageSize();
            duxVacantView.setTitle("活动已下线");
            duxVacantView.setDesc("感谢你的参与");
            duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0601ae));
            TextView titleView = duxVacantView.getTitleView();
            Intrinsics.checkNotNullParameter(titleView, "<this>");
            titleView.setTextSize(1, 15.0f);
            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
            ViewExtensionsKt.LJIIIIZZ(duxVacantView);
        } else {
            View view2 = bindError.getView(R.id.uje);
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            ((DmtStatusView) view2).showError(true);
        }
        TextView textView = ((C1AH0) aLambdaS950S0100000_13.l0).d;
        if (textView != null) {
            ViewExtensionsKt.makeGone(textView);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        String strLIZJ;
        String uid;
        String secUid;
        View v = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        SessionInfo mSessionInfo = ((JoinFansGroupCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
        if (mSessionInfo != null) {
            JoinFansGroupContent joinFansGroupContent = ((JoinFansGroupCellUI) aLambdaS950S0100000_13.l0).content;
            Integer numValueOf = null;
            if (!(joinFansGroupContent instanceof JoinFansGroupContent)) {
                joinFansGroupContent = null;
            }
            if (joinFansGroupContent != null && joinFansGroupContent.getType() == 11000) {
                ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                Context context = ((JoinFansGroupCellUI) aLambdaS950S0100000_13.l0).getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iLegacyServiceLJFF.LJJ(context, mSessionInfo.getConversationId(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("previous_page_position", "InviteJoinGroupGuideCard")));
                IMKevaConfig.Companion.getClass();
                Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("INVITE_FANS_CARD_FOR_GROUP_OWNER_UNCLICK_COUNT_");
                sb.append(mSessionInfo.getConversationId());
                uidKeva.storeInt(StringBuilderCache.release(sb), 0);
                IMLog.i("JoinFansGroupViewHolder onClick: 清空连续点击记录为0");
                C1866710yZG.LJFF("invite_join_group_card_click", MapsKt__MapsKt.mapOf(TuplesKt.to("group_type", ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(mSessionInfo.getConversationId()))), TuplesKt.to("show_type", "invite_join_group")));
            } else {
                IMUser singleChatFromUser = mSessionInfo.getSingleChatFromUser();
                if ((singleChatFromUser == null || !singleChatFromUser.isBlocked()) && C1754050vdY.LJ().LJIIL(mSessionInfo.getConversationId()) > 0) {
                    if (UExKt.LIZJ(singleChatFromUser).length() == 0) {
                        if (singleChatFromUser != null) {
                            strLIZJ = singleChatFromUser.getNickName();
                        } else {
                            strLIZJ = null;
                        }
                    } else {
                        strLIZJ = UExKt.LIZJ(singleChatFromUser);
                    }
                    C16ET c16etLIZ = C1726060uuP.LIZ("aweme://im/FansGroup/GuestState", "join_fans_group");
                    if (singleChatFromUser != null) {
                        uid = singleChatFromUser.getUid();
                    } else {
                        uid = null;
                    }
                    c16etLIZ.LIZJ.putExtra("from_user_id", uid);
                    c16etLIZ.LIZJ.putExtra("from_user_name", strLIZJ);
                    if (singleChatFromUser != null) {
                        secUid = singleChatFromUser.getSecUid();
                    } else {
                        secUid = null;
                    }
                    c16etLIZ.LIZJ.putExtra("from_user_sec_uid", secUid);
                    if (singleChatFromUser != null) {
                        numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
                    }
                    c16etLIZ.LIZJ.putExtra("follow_status", numValueOf);
                    c16etLIZ.LIZJ.putExtra("enter_from", "chat");
                    c16etLIZ.LIZJ.putExtra("previous_page", "chat");
                    c16etLIZ.LIZIZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        List<Message> listEmptyList;
        int i;
        View it = (View) obj;
        SessionInfo sessionInfo = (SessionInfo) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage() != null) {
            if (C539450Kyy.LIZJ(((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage())) {
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isOnceSeeDone ");
                sb.append(((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().getExt());
                sb.append(" localExt ");
                sb.append(((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().getLocalExt());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            } else if (CommonExtKt.LJJJLL(((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage())) {
                Context context = it.getContext();
                if (Intrinsics.areEqual(((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).contentType(), C558070Lnu.LIZ)) {
                    i = R.string.__res_0x7f1145b4;
                } else {
                    i = R.string.__res_0x7f1145b3;
                }
                UIUtils.displayToast(context, i);
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "needCracking", null);
            } else {
                SimplifyOnceViewCellUI simplifyOnceViewCellUI = (SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0;
                SplitDataEx<? extends BaseContent> splitDataEx = simplifyOnceViewCellUI.itemData;
                if (splitDataEx != null && splitDataEx.LIZIZ != 0) {
                    if (C1729600v07.LJJIIZI(simplifyOnceViewCellUI.getCurrentMessage(), ((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getContent())) {
                        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "isMediaCompiling goToDetailFeed fail", null);
                    } else {
                        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "goToDetailFeed start", null);
                        Message currentMessage = ((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage();
                        String strValueOf = String.valueOf(((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getCurrentMessage().getMsgId());
                        AbstractC1714740uc9 messageModel = ((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getMessageModel();
                        SessionInfo mSessionInfo = ((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getMSessionInfo();
                        AdapterController<Message> adapterController = ((SimplifyOnceViewCellUI) aLambdaS950S0100000_13.l0).getAdapterController();
                        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        C1732430v4g.LJ(it, currentMessage, strValueOf, false, messageModel, mSessionInfo, listEmptyList, null);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0Lzt, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        RecyclerView pager;
        Window window;
        List<MediaInfo> value;
        List<MediaInfo> listPlus;
        int iIntValue = ((Number) obj).intValue();
        String id = (String) obj2;
        Intrinsics.checkNotNullParameter(id, "id");
        if (((InterestGalleryFragment) aLambdaS950S0100000_13.l0).vV().g.getValue().booleanValue()) {
            MediaInfo mediaInfo = ((InterestGalleryFragment) aLambdaS950S0100000_13.l0).vV().get(iIntValue).LIZIZ;
            if (mediaInfo != null) {
                InterestAlbumViewModel interestAlbumViewModelVV = ((InterestGalleryFragment) aLambdaS950S0100000_13.l0).vV();
                interestAlbumViewModelVV.getClass();
                MutableStateFlow<List<MediaInfo>> mutableStateFlow = interestAlbumViewModelVV.f;
                do {
                    value = mutableStateFlow.getValue();
                    List<MediaInfo> list = value;
                    if (list.contains(mediaInfo)) {
                        listPlus = CollectionsKt___CollectionsKt.minus(list, mediaInfo);
                    } else {
                        listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends MediaInfo>) list, mediaInfo);
                    }
                } while (!mutableStateFlow.compareAndSet(value, listPlus));
            }
        } else {
            final C565530Lzw c565530Lzw = (C565530Lzw) ((InterestGalleryFragment) aLambdaS950S0100000_13.l0).l.getValue();
            final RecyclerView recyclerView = ((InterestGalleryFragment) aLambdaS950S0100000_13.l0).getRecyclerView();
            c565530Lzw.LIZJ.l.clear();
            List<MediaInfo> list2 = c565530Lzw.LIZJ.l;
            List<C565400Lzj> data = c565530Lzw.LIZIZ.getData().getData();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
            Iterator<T> it = data.iterator();
            while (it.hasNext()) {
                MediaInfo mediaInfo2 = ((C565400Lzj) it.next()).LIZIZ;
                if (mediaInfo2 == null) {
                    mediaInfo2 = new MediaInfo(0, null, null, null, null, null, null, null, null, null);
                }
                arrayList.add(mediaInfo2);
            }
            list2.addAll(arrayList);
            PhotoViewerDialog photoViewerDialog = new PhotoViewerDialog(c565530Lzw.LIZ, c565530Lzw.LIZJ);
            photoViewerDialog.setDismissAnimationType(1);
            photoViewerDialog.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0Lzy
                @Override // com.bytedance.photodraweeview.OnPageSelectedListener
                public final void onPageSelected(int i) {
                    OnPageSelectedListener.DefaultImpls.onPageSelected(this, i);
                }

                @Override // com.bytedance.photodraweeview.OnPageSelectedListener
                public final void onPageUnselected(int i) {
                    OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
                }

                @Override // com.bytedance.photodraweeview.OnPageSelectedListener
                public final void onPageSelected(int i, boolean z) {
                    C847680X7b c847680X7b;
                    RecyclerView recyclerView2;
                    OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
                    C565530Lzw c565530Lzw2 = c565530Lzw;
                    if (i >= c565530Lzw2.LIZIZ.getData().size() - 3) {
                        EzListViewModel.loadMore$default(c565530Lzw2.LIZIZ, false, 0, 3, null);
                    }
                    if (i >= 0 && (c847680X7b = c565530Lzw.LIZLLL) != null && i < c847680X7b.getItemCount() && (recyclerView2 = recyclerView) != null) {
                        recyclerView2.scrollToPosition(i);
                    }
                }
            });
            photoViewerDialog.setOnDismissListener(new OnDismissListener() { // from class: X.0Lzx
                @Override // com.bytedance.photodraweeview.OnDismissListener
                public final void LIZ() {
                    RecyclerView pager2;
                    C565530Lzw c565530Lzw2 = c565530Lzw;
                    ASListenerS6S0100000_13 aSListenerS6S0100000_13 = c565530Lzw2.LJI;
                    if (aSListenerS6S0100000_13 != null) {
                        PhotoViewerDialog photoViewerDialog2 = c565530Lzw2.LJ;
                        if (photoViewerDialog2 != null && (pager2 = photoViewerDialog2.getPager()) != null) {
                            pager2.removeOnScrollListener(aSListenerS6S0100000_13);
                        }
                        c565530Lzw2.LJI = null;
                    }
                    C565530Lzw c565530Lzw3 = c565530Lzw;
                    C565500Lzt c565500Lzt = c565530Lzw3.LJFF;
                    if (c565500Lzt != null) {
                        C847680X7b c847680X7b = c565530Lzw3.LIZLLL;
                        if (c847680X7b != null) {
                            c847680X7b.unregisterAdapterDataObserver(c565500Lzt);
                        }
                        c565530Lzw3.LJFF = null;
                    }
                    c565530Lzw.LJ = null;
                }
            });
            c565530Lzw.LJ = photoViewerDialog;
            Window window2 = photoViewerDialog.getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8, 8);
            }
            PhotoViewerDialog photoViewerDialog2 = c565530Lzw.LJ;
            if (photoViewerDialog2 != null) {
                photoViewerDialog2.show(iIntValue);
            }
            PhotoViewerDialog photoViewerDialog3 = c565530Lzw.LJ;
            if (photoViewerDialog3 != null && (window = photoViewerDialog3.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
            }
            PhotoViewerDialog photoViewerDialog4 = c565530Lzw.LJ;
            if (photoViewerDialog4 != null) {
                C1083130eBQ c1083130eBQ = new C1083130eBQ(c565530Lzw.LIZ, null, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1083130eBQ, new ACListenerS40S0100000_2(c565530Lzw, BuildConfig.VERSION_CODE));
                photoViewerDialog4.addIndicatorView(c1083130eBQ);
            }
            ?? r1 = new RecyclerView.AdapterDataObserver() { // from class: X.0Lzt
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    C565530Lzw c565530Lzw2 = c565530Lzw;
                    C16I3 c16i3 = c565530Lzw2.LIZJ;
                    List<C565400Lzj> data2 = c565530Lzw2.LIZIZ.getData().getData();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data2, 10));
                    Iterator<T> it2 = data2.iterator();
                    while (it2.hasNext()) {
                        MediaInfo mediaInfo3 = ((C565400Lzj) it2.next()).LIZIZ;
                        if (mediaInfo3 == null) {
                            mediaInfo3 = new MediaInfo(0, null, null, null, null, null, null, null, null, null);
                        }
                        arrayList2.add(mediaInfo3);
                    }
                    List<MediaInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                    c16i3.getClass();
                    Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                    c16i3.l = mutableList;
                    c565530Lzw.LIZJ.notifyItemRangeInserted(i, i2);
                }
            };
            c565530Lzw.LJFF = r1;
            C847680X7b c847680X7b = c565530Lzw.LIZLLL;
            if (c847680X7b != 0) {
                c847680X7b.registerAdapterDataObserver(r1);
            }
            ASListenerS6S0100000_13 aSListenerS6S0100000_13 = new ASListenerS6S0100000_13(c565530Lzw, 0);
            c565530Lzw.LJI = aSListenerS6S0100000_13;
            PhotoViewerDialog photoViewerDialog5 = c565530Lzw.LJ;
            if (photoViewerDialog5 != null && (pager = photoViewerDialog5.getPager()) != null) {
                pager.addOnScrollListener(aSListenerS6S0100000_13);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS950S0100000_13 aLambdaS950S0100000_13, Object obj, Object obj2) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI;
        int size;
        boolean z;
        List<Aweme> items;
        List<? extends Aweme> list = (List) obj;
        DataChangeReason reason = (DataChangeReason) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataChange list size ");
        sb.append(list.size());
        sb.append(" reason ");
        sb.append(reason);
        sb.append("  hasmore ");
        sb.append(((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().getConfig().LIZJ.LJIL());
        sb.append(' ');
        C546670LPi.LIZIZ("DataChangeProcessorComponent", StringBuilderCache.release(sb));
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI2 = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJI();
        if (feedSwipeRefreshLayoutLJJI2 != null && feedSwipeRefreshLayoutLJJI2.isRefreshing() && reason == DataChangeReason.LOAD_LATEST_AUTO) {
            ((DataObserverComponent) aLambdaS950S0100000_13.l0).f = true;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJJI3 = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJI();
        if (feedSwipeRefreshLayoutLJJI3 != null) {
            feedSwipeRefreshLayoutLJJI3.setRefreshing(false);
        }
        if (((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJII().isLoading()) {
            ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJII().reset();
        }
        DataObserverComponent dataObserverComponent = (DataObserverComponent) aLambdaS950S0100000_13.l0;
        if (dataObserverComponent.d) {
            dataObserverComponent.e = true;
        }
        if (!dataObserverComponent.LJIILL().getConfig().LIZJ.LJIL()) {
            LoadMoreFrameLayout loadMoreFrameLayoutLJJ = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJ();
            if (loadMoreFrameLayoutLJJ != null) {
                loadMoreFrameLayoutLJJ.LJIIJJI();
            }
        } else {
            LoadMoreFrameLayout loadMoreFrameLayoutLJJ2 = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJ();
            if (loadMoreFrameLayoutLJJ2 != null) {
                loadMoreFrameLayoutLJJ2.LJIIIZ();
            }
        }
        AbstractFeedAdapter abstractFeedAdapter = (AbstractFeedAdapter) ((DataObserverComponent) aLambdaS950S0100000_13.l0).b.getValue();
        if (abstractFeedAdapter != null) {
            abstractFeedAdapter.u = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().getConfig().LIZJ.LJIJJLI();
        }
        AbstractFeedAdapter abstractFeedAdapter2 = (AbstractFeedAdapter) ((DataObserverComponent) aLambdaS950S0100000_13.l0).b.getValue();
        if (abstractFeedAdapter2 != null) {
            abstractFeedAdapter2.f9770t = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().getConfig().LIZJ.LJIL();
        }
        AbstractFeedAdapter abstractFeedAdapter3 = (AbstractFeedAdapter) ((DataObserverComponent) aLambdaS950S0100000_13.l0).b.getValue();
        if ((abstractFeedAdapter3 == null || !abstractFeedAdapter3.u) && (feedSwipeRefreshLayoutLJJI = ((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().kV().LJJI()) != null) {
            feedSwipeRefreshLayoutLJJI.setEnabled(false);
        }
        AbstractFeedAdapter abstractFeedAdapter4 = (AbstractFeedAdapter) ((DataObserverComponent) aLambdaS950S0100000_13.l0).b.getValue();
        if (abstractFeedAdapter4 != null && (items = abstractFeedAdapter4.getItems()) != null) {
            size = items.size();
        } else {
            size = 0;
        }
        int size2 = list.size();
        if ((size == 0 && size2 != 0) || reason == DataChangeReason.REFRESH) {
            ((DataObserverComponent) aLambdaS950S0100000_13.l0).g = true;
        }
        AbstractFeedAdapter abstractFeedAdapter5 = (AbstractFeedAdapter) ((DataObserverComponent) aLambdaS950S0100000_13.l0).b.getValue();
        if (abstractFeedAdapter5 != null) {
            abstractFeedAdapter5.setData(list);
        }
        if (((DataObserverComponent) aLambdaS950S0100000_13.l0).LJIILL().Fu0().LJIL() == LoadingState.LOADING_MORE) {
            z = true;
        } else {
            z = false;
        }
        DataObserverComponent dataObserverComponent2 = (DataObserverComponent) aLambdaS950S0100000_13.l0;
        dataObserverComponent2.h.LIZJ(dataObserverComponent2.LJIILL().Iw().LJIJJLI(), size, size2, dataObserverComponent2.LJIILL().R90().getPlaySceneID(), C549580LaD.LIZ(dataObserverComponent2.LJIILL()), list, z);
        DataObserverComponent dataObserverComponent3 = (DataObserverComponent) aLambdaS950S0100000_13.l0;
        dataObserverComponent3.getClass();
        if (size < size2 && list.size() >= size2) {
            VideoCoverPreloader.LJI.getClass();
            VideoCoverPreloader.LJII.getValue().LIZ(dataObserverComponent3.LJIILL().R90().getSimKitSceneID(), list.subList(size, size2), !z);
        }
        final DataObserverComponent dataObserverComponent4 = (DataObserverComponent) aLambdaS950S0100000_13.l0;
        dataObserverComponent4.getClass();
        if (reason == DataChangeReason.INIT || dataObserverComponent4.g) {
            int i = -1;
            if (dataObserverComponent4.c == -1) {
                Iterator<Aweme> it = dataObserverComponent4.LJIILL().Fu0().LJIJJLI().iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getAid(), dataObserverComponent4.LJIILL().LJJIL().getAid())) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                dataObserverComponent4.c = i;
            }
            if (dataObserverComponent4.c >= dataObserverComponent4.LJIILL().Fu0().LJJ() || dataObserverComponent4.c < 0) {
                dataObserverComponent4.c = 0;
            }
            dataObserverComponent4.LJIJJ(dataObserverComponent4.c, dataObserverComponent4.LJIILL().Fu0().LJIJJLI());
            VerticalViewPager verticalViewPagerLJIL = dataObserverComponent4.LJIILL().kV().LJIL();
            if (verticalViewPagerLJIL != null) {
                verticalViewPagerLJIL.LJJIL(dataObserverComponent4.c, false);
            }
            DiggAlienationResManager.LIZJ(C549580LaD.LIZ(dataObserverComponent4.LJIILL()), dataObserverComponent4.LJIILL().Fu0().LJIJJLI());
            dataObserverComponent4.g = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isFirstLoad index ");
            sb2.append(dataObserverComponent4.c);
            sb2.append("   ");
            C546670LPi.LIZIZ("DataChangeProcessorComponent", StringBuilderCache.release(sb2));
        }
        if (reason == DataChangeReason.REFRESH) {
            dataObserverComponent4.LJIILL().R90().mFullFeedRefresh = false;
            dataObserverComponent4.LJIILL().R90().changePageBreak("", true);
            dataObserverComponent4.LJIJJ(0, dataObserverComponent4.LJIILL().Fu0().LJIJJLI());
            if (dataObserverComponent4.LJIILL().Fu0().LJIJJLI().isEmpty()) {
                dataObserverComponent4.LJIILL().M70(new C546490LOq(RequestType.REFRESH), IDispatcher.EventType.NONE);
            }
        }
        if (reason == DataChangeReason.LOAD_MORE_MANUAL || dataObserverComponent4.e) {
            try {
                VerticalViewPager verticalViewPagerLJIL2 = dataObserverComponent4.LJIILL().kV().LJIL();
                if (verticalViewPagerLJIL2 != null) {
                    TimonTransmit.android_view_View_post(verticalViewPagerLJIL2, new Runnable() { // from class: X.0LNu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (dataObserverComponent4.LJIILL().Iw().LJIJJLI() < dataObserverComponent4.LJIILL().Fu0().LJJ() - 1) {
                                dataObserverComponent4.LJIILL().R90().mCurIndex = dataObserverComponent4.LJIILL().Iw().LJIJJLI() + 1;
                                dataObserverComponent4.LJIILL().R90().mSetItem = true;
                                VerticalViewPager verticalViewPagerLJIL3 = dataObserverComponent4.LJIILL().kV().LJIL();
                                if (verticalViewPagerLJIL3 != null) {
                                    verticalViewPagerLJIL3.setCurrentItemWithDefaultVelocity(dataObserverComponent4.LJIILL().R90().mCurIndex);
                                }
                            }
                        }
                    });
                }
                dataObserverComponent4.e = false;
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ul.com3.arc.dat.DataObserverComponent", "processDataChange", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (reason == DataChangeReason.LOAD_LATEST_MANUAL || dataObserverComponent4.f) {
            if (dataObserverComponent4.LJIILL().Iw().LJIJJLI() > 0) {
                dataObserverComponent4.LJIILL().R90().mCurIndex = dataObserverComponent4.LJIILL().Iw().LJIJJLI() - 1;
                dataObserverComponent4.LJIILL().R90().mSetItem = true;
                VerticalViewPager verticalViewPagerLJIL3 = dataObserverComponent4.LJIILL().kV().LJIL();
                if (verticalViewPagerLJIL3 != null) {
                    verticalViewPagerLJIL3.setCurrentItemWithDefaultVelocity(dataObserverComponent4.LJIILL().R90().mCurIndex);
                }
            }
            dataObserverComponent4.f = false;
        }
        return Unit.INSTANCE;
    }
}
