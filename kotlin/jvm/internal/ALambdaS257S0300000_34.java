package kotlin.jvm.internal;

import X.AbstractC1705450uNA;
import X.AbstractC1707310uQA;
import X.C0FEA;
import X.C0FQE;
import X.C0MXR;
import X.C1702080uHj;
import X.C1702170uHs;
import X.C1705250uMq;
import X.C1705260uMr;
import X.C1705440uN9;
import X.C1707860uR3;
import X.C1707880uR5;
import X.C1708260uRh;
import X.C1708830uSc;
import X.C1708980uSr;
import X.C1711350uWg;
import X.C1711360uWh;
import X.C1716740ufN;
import X.C1721370umq;
import X.C1721670unK;
import X.C1721850unc;
import X.C1725770utw;
import X.C1728220uxt;
import X.C1728280uxz;
import X.C1729080uzH;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1732450v4i;
import X.C1733090v5k;
import X.C1733130v5o;
import X.C1736770vBg;
import X.C1743020vLl;
import X.C1743530vMa;
import X.C1743540vMb;
import X.C1744080vNT;
import X.C1744740vOX;
import X.C1746200vQt;
import X.C1747380vSn;
import X.C1747460vSv;
import X.C1747820vTV;
import X.C1748520vUd;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1751140vYr;
import X.C1751440vZL;
import X.C1752420vav;
import X.C1754270vdu;
import X.C1848030y58;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20453114tq;
import X.C504790JkA;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C562910Lvi;
import X.C576640Mcl;
import X.C577040MdP;
import X.C776960UTb;
import X.C970260bFN;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC558330LoK;
import X.InterfaceC559030LpS;
import X.InterfaceC909240Zex;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.abtest.IMFastReplyEnterHalfChatExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.VoiceRecognitionResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.urgereply.UrgeReplyUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatAvatarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.TopMessageLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.LongVideoInfoCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.LongVideoInfoState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.FeedVoipShareInviteViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.ShareDspMusicDetailList;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.business.group.model.B2CUrgeCommitResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleAvatarUI;
import com.ss.android.ugc.aweme.im.format.rips.title.FormatTitleContentUI;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMChatMilestoneSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cardrequest.DspMusicCardHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverState;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BatchDetailList;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.notice.FlameNewSystemComponent;
import com.ss.android.ugc.aweme.im.streak.notice.FlamePetFullNoticeComponent;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.im.widget.GroupChatVideoCallDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ALambdaS257S0300000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(AbstractC1705450uNA abstractC1705450uNA, AbstractC1705450uNA<C1705440uN9> abstractC1705450uNA2, SessionInfo sessionInfo, Message message) {
        super(1);
        this.$t = message;
        this.l2 = abstractC1705450uNA;
        this.l1 = abstractC1705450uNA2;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(C1721670unK c1721670unK, InputPanelParams inputPanelParams, C1721850unc c1721850unc, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1721670unK;
        this.l2 = inputPanelParams;
        this.l0 = c1721850unc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(C1733090v5k c1733090v5k, C1733090v5k c1733090v5k2, Message message, Function1<? super C1708830uSc, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c1733090v5k;
        this.l1 = c1733090v5k2;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(C1751140vYr c1751140vYr, C1751140vYr c1751140vYr2, List<C20453114tq> list, List<Message> list2) {
        super(1);
        this.$t = list2;
        this.l2 = c1751140vYr;
        this.l1 = c1751140vYr2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(Context context, Message message, FlameNewSystemComponent flameNewSystemComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = message;
        this.l2 = flameNewSystemComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(Context context, FlamePetFullNoticeComponent flamePetFullNoticeComponent, Message message, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = flamePetFullNoticeComponent;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(View view, FormatHalfTitleUI formatHalfTitleUI, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = formatHalfTitleUI;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(Message message, Message message2, AbstractC1705450uNA<C1705440uN9> abstractC1705450uNA, SessionInfo sessionInfo) {
        super(1);
        this.$t = sessionInfo;
        this.l0 = message;
        this.l2 = message2;
        this.l1 = abstractC1705450uNA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(Message message, IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder, StoryPictureContent storyPictureContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = message;
        this.l2 = iMChangeStoryImageAnimFeedViewHolder;
        this.l0 = storyPictureContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(Message message, IMChangeStoryImageFeedViewHolder iMChangeStoryImageFeedViewHolder, StoryPictureContent storyPictureContent, int i) {
        super(1);
        this.$t = i;
        this.l1 = message;
        this.l2 = iMChangeStoryImageFeedViewHolder;
        this.l0 = storyPictureContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(AvatarImageView avatarImageView, ChatAvatarUI chatAvatarUI, ImageView imageView, int i) {
        super(1);
        this.$t = i;
        this.l1 = avatarImageView;
        this.l2 = chatAvatarUI;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(AvatarImageView avatarImageView, FormatTitleAvatarUI formatTitleAvatarUI, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = avatarImageView;
        this.l2 = formatTitleAvatarUI;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(DraftManager draftManager, DraftManager draftManager2, Long l, Function2<? super C1716740ufN, ? super Message, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = draftManager;
        this.l1 = draftManager2;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(TopMessageLogic topMessageLogic, TopMessageLogic topMessageLogic2, List<C1733130v5o> list, Continuation<? super List<C1733130v5o>> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = topMessageLogic;
        this.l1 = topMessageLogic2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(BasicViewHolder basicViewHolder, BasicViewHolder<T> basicViewHolder2, Ref.BooleanRef booleanRef, Conversation conversation) {
        super(1);
        this.$t = conversation;
        this.l2 = basicViewHolder;
        this.l1 = basicViewHolder2;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(GifCellUI gifCellUI, GifCellUI gifCellUI2, Pair<Integer, Integer> pair, EmojiContent emojiContent) {
        super(1);
        this.$t = emojiContent;
        this.l2 = gifCellUI;
        this.l1 = gifCellUI2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(GifViewHolder gifViewHolder, GifViewHolder gifViewHolder2, Pair<Integer, Integer> pair, EmojiContent emojiContent) {
        super(1);
        this.$t = emojiContent;
        this.l2 = gifViewHolder;
        this.l1 = gifViewHolder2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(FormatTitleContentUI formatTitleContentUI, View view, View view2, int i) {
        super(1);
        this.$t = i;
        this.l2 = formatTitleContentUI;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(GroupSessionInfo groupSessionInfo, BaseOfflineNotificationManager baseOfflineNotificationManager, GroupTitleLogical groupTitleLogical, int i) {
        super(1);
        this.$t = i;
        this.l0 = groupSessionInfo;
        this.l1 = baseOfflineNotificationManager;
        this.l2 = groupTitleLogical;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(DspMusicCardHandler dspMusicCardHandler, DspMusicCardHandler dspMusicCardHandler2, List<Message> list, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l2 = dspMusicCardHandler;
        this.l1 = dspMusicCardHandler2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(BaseContent baseContent, Message message, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseContent;
        this.l1 = message;
        this.l2 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(Long l, Long l2, FeedVoipShareInviteViewHolder feedVoipShareInviteViewHolder, Ref.ObjectRef<StartIMGroupFeedShareParams> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = l;
        this.l2 = l2;
        this.l0 = feedVoipShareInviteViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(List list, List<? extends Pair<? extends PhotoParam, C1743540vMb>> list2, Map<String, C1743540vMb> map, C1743530vMa c1743530vMa) {
        super(1);
        this.$t = c1743530vMa;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(Continuation continuation, Continuation<? super List<C1733130v5o>> continuation2, TopMessageLogic topMessageLogic, List<C1733130v5o> list) {
        super(1);
        this.$t = list;
        this.l0 = continuation;
        this.l2 = continuation2;
        this.l1 = topMessageLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(Ref.LongRef longRef, AIEmojiViewModel aIEmojiViewModel, AIEmojiRouteParam aIEmojiRouteParam, int i) {
        super(1);
        this.$t = i;
        this.l1 = longRef;
        this.l2 = aIEmojiViewModel;
        this.l0 = aIEmojiRouteParam;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        ((AIMsgErrorRetryCellUI) aLambdaS257S0300000_34.l2).onNetworkChanged((Message) aLambdaS257S0300000_34.l0, (AIMsgErrorRetryState) aLambdaS257S0300000_34.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        Throwable th = (Throwable) obj;
        ((AIMsgErrorRetryCellUI) aLambdaS257S0300000_34.l2).onNetworkChanged((Message) aLambdaS257S0300000_34.l0, (AIMsgErrorRetryState) aLambdaS257S0300000_34.l1, true);
        Intrinsics.checkNotNull(th);
        IMLog.e("AIMsgErrorRetryCellLogic", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        AbstractC1707310uQA emojiInfo = (AbstractC1707310uQA) obj;
        Intrinsics.checkNotNullParameter(emojiInfo, "emojiInfo");
        return ((AbstractC1705450uNA) aLambdaS257S0300000_34.l2).Yk1(emojiInfo, (SessionInfo) aLambdaS257S0300000_34.l1, (Message) aLambdaS257S0300000_34.l0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        LongVideoInfoState setState = (LongVideoInfoState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new LongVideoInfoState(((LongVideoInfoCellLogic) aLambdaS257S0300000_34.l2).getCurrentMessage(), (String) ((Ref.ObjectRef) aLambdaS257S0300000_34.l0).element, (ShareAwemeContent.LongVideoInfo) aLambdaS257S0300000_34.l1, new ALambdaS865S0100000_34((LongVideoInfoCellLogic) aLambdaS257S0300000_34.l2, 494));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) throws JSONException {
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = (Context) aLambdaS257S0300000_34.l0;
        Conversation conversation = it.LIZ;
        Message message = (Message) aLambdaS257S0300000_34.l1;
        Map<String, Object> map = IMChatMilestoneSetting.LIZ;
        C1747460vSv.LIZJ(context, conversation, message, "continued_chat_notice", null, IMChatMilestoneSetting.LIZ(((FlameNewSystemComponent) aLambdaS257S0300000_34.l2).LIZIZ, conversation.isGroupChat()), 16);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS257S0300000_34 r3, java.lang.Object r4) {
        /*
            com.bytedance.im.core.model.Message r4 = (com.bytedance.im.core.model.Message) r4
            r2 = 0
            if (r4 != 0) goto L2c
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager) r0
            X.0ufN r0 = r0.d
            if (r0 == 0) goto L2a
            java.lang.Long r1 = r0.LIZIZ
        Lf:
            java.lang.Object r0 = r3.l1
            java.lang.Long r0 = (java.lang.Long) r0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager) r0
            r0.clear()
            java.lang.Object r0 = r3.l0
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r0.invoke(r2, r2)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            r1 = r2
            goto Lf
        L2c:
            java.lang.Object r1 = r3.l0
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.draft.DraftManager) r0
            X.0ufN r0 = r0.d
            r1.invoke(r0, r2)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS257S0300000_34.invoke$4(kotlin.jvm.internal.ALambdaS257S0300000_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        List<Aweme> awemeList = ((BatchDetailList) obj).getAwemeList();
        if (awemeList != null) {
            TopMessageLogic topMessageLogic = (TopMessageLogic) aLambdaS257S0300000_34.l2;
            List<C1733130v5o> list = (List) aLambdaS257S0300000_34.l1;
            if (!awemeList.isEmpty()) {
                topMessageLogic.updateLocalAweme(list, awemeList);
            }
        }
        ((TopMessageLogic) aLambdaS257S0300000_34.l2).removeFromUpdatingAwemeList((List) aLambdaS257S0300000_34.l1);
        Continuation continuation = (Continuation) aLambdaS257S0300000_34.l0;
        List list2 = (List) aLambdaS257S0300000_34.l1;
        Result.m1866constructorimpl(list2);
        continuation.resumeWith(list2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1743020vLl.LIZIZ(1, System.currentTimeMillis() - ((Ref.LongRef) aLambdaS257S0300000_34.l1).element, "shoot_upload", null);
        ((Ref.LongRef) aLambdaS257S0300000_34.l1).element = System.currentTimeMillis();
        ((AIEmojiViewModel) aLambdaS257S0300000_34.l2).o.LJIIJJI = 1;
        IMLog.i("upload shoot success");
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        String artID = ((AIEmojiRouteParam) aLambdaS257S0300000_34.l0).getArtID();
        Intrinsics.checkNotNull(artID);
        String enterFrom = ((AIEmojiRouteParam) aLambdaS257S0300000_34.l0).getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        return emojiApi.uploadFaceImage(it, artID, enterFrom, Float.valueOf(((AIEmojiRouteParam) aLambdaS257S0300000_34.l0).getMaleProb()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        XrMobEnterFrom xrMobEnterFrom;
        List<Map<String, String>> list;
        if (((Boolean) obj).booleanValue()) {
            C1721670unK c1721670unK = (C1721670unK) aLambdaS257S0300000_34.l1;
            c1721670unK.LJ = R.drawable.im_ic_action_bar_call_audio;
            c1721670unK.LIZJ(C0FEA.LIZ(R.string.__res_0x7f113ab9));
            if (((InputPanelParams) aLambdaS257S0300000_34.l2).LIZ.getLoadingByHalfScreen()) {
                xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
            } else {
                xrMobEnterFrom = XrMobEnterFrom.CHAT;
            }
            XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.ACTION_BAR.getValue(), null, null);
            C1721670unK c1721670unK2 = (C1721670unK) aLambdaS257S0300000_34.l1;
            ChatCallSelectBottomChannel chatCallSelectBottomChannel = new ChatCallSelectBottomChannel(xrMobParams, (InputPanelParams) aLambdaS257S0300000_34.l2);
            C1721850unc c1721850unc = (C1721850unc) aLambdaS257S0300000_34.l0;
            chatCallSelectBottomChannel.LIZLLL = true;
            chatCallSelectBottomChannel.LIZJ = false;
            if (c1721850unc != null) {
                list = c1721850unc.LJIJJLI;
            } else {
                list = null;
            }
            chatCallSelectBottomChannel.LJ = list;
            c1721670unK2.LJIIIIZZ = chatCallSelectBottomChannel;
            C1721670unK c1721670unK3 = (C1721670unK) aLambdaS257S0300000_34.l1;
            c1721670unK3.getClass();
            c1721670unK3.LJIILL = "voice_chat";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        C1752420vav bindEmojiV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiV2, "$this$bindEmojiV2");
        RemoteImageView remoteImageView = ((GifCellUI) aLambdaS257S0300000_34.l2).pictureIv;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pictureIv");
            remoteImageView = null;
        }
        bindEmojiV2.LIZ = remoteImageView;
        bindEmojiV2.LIZIZ = (Integer) ((Pair) aLambdaS257S0300000_34.l1).getFirst();
        bindEmojiV2.LIZJ = (Integer) ((Pair) aLambdaS257S0300000_34.l1).getSecond();
        bindEmojiV2.LIZLLL = ((EmojiContent) aLambdaS257S0300000_34.l0).getImageType();
        bindEmojiV2.LJFF = ((EmojiContent) aLambdaS257S0300000_34.l0).getUrl();
        bindEmojiV2.LJII = true;
        bindEmojiV2.LJIIIIZZ = ((EmojiContent) aLambdaS257S0300000_34.l0).emojiType;
        GifCellUI gifCellUI = (GifCellUI) aLambdaS257S0300000_34.l2;
        gifCellUI.getPlaceHolderDrawable(gifCellUI.content);
        bindEmojiV2.LJIIJJI = ((GifCellUI) aLambdaS257S0300000_34.l2).isClickSend();
        if (ImAbChatRoomScrollOptimizeV1.LIZIZ()) {
            bindEmojiV2.LJIIIZ = false;
            final GifCellUI gifCellUI2 = (GifCellUI) aLambdaS257S0300000_34.l2;
            bindEmojiV2.LJIILJJIL = new BaseControllerListener<ImageInfo>() { // from class: X.0vaz
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj2, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    super.onFinalImageSet(str, obj2, animatable);
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        ChatRoomScrollTaskServiceLogic scrollService = gifCellUI2.getScrollService();
                        if (scrollService != null) {
                            scrollService.LJIIZILJ(gifCellUI2.scrollTask);
                        }
                        gifCellUI2.scrollTask = C1752610vbE.LIZ(animatedDrawable2);
                        ChatRoomScrollTaskServiceLogic scrollService2 = gifCellUI2.getScrollService();
                        if (scrollService2 != null) {
                            scrollService2.LJIILLIIL(gifCellUI2.scrollTask);
                        }
                    }
                }
            };
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        C1725770utw c1725770utw = (C1725770utw) obj;
        if (c1725770utw.LIZIZ) {
            Message curMessage = ((AIPlogCellUI) aLambdaS257S0300000_34.l2).getCurMessage();
            if (curMessage != null) {
                C1708980uSr.LJIILLIIL(curMessage, true);
            }
            ((AIPlogCellUI) aLambdaS257S0300000_34.l2).contentRender(c1725770utw.LIZLLL, (Message) aLambdaS257S0300000_34.l0, true);
            Function0<Unit> typeWriterFinishCallback = ((AIPlogState) aLambdaS257S0300000_34.l1).getTypeWriterFinishCallback();
            if (typeWriterFinishCallback != null) {
                typeWriterFinishCallback.invoke();
            }
        } else {
            ((AIPlogCellUI) aLambdaS257S0300000_34.l2).contentRender(c1725770utw.LIZLLL, (Message) aLambdaS257S0300000_34.l0, false);
        }
        AIPlogCellUI aIPlogCellUI = (AIPlogCellUI) aLambdaS257S0300000_34.l2;
        Intrinsics.checkNotNull(c1725770utw);
        aIPlogCellUI.checkIsAnswerStart(c1725770utw);
        Function0<Unit> contentUpdateCallBack = ((AIPlogState) aLambdaS257S0300000_34.l1).getContentUpdateCallBack();
        if (contentUpdateCallBack != null) {
            contentUpdateCallBack.invoke();
        }
        c1725770utw.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        EmojiContent emojiContent;
        C1752420vav bindEmojiV2 = (C1752420vav) obj;
        Intrinsics.checkNotNullParameter(bindEmojiV2, "$this$bindEmojiV2");
        bindEmojiV2.LIZ = ((GifViewHolder) aLambdaS257S0300000_34.l2).M4;
        bindEmojiV2.LIZIZ = (Integer) ((Pair) aLambdaS257S0300000_34.l1).getFirst();
        bindEmojiV2.LIZJ = (Integer) ((Pair) aLambdaS257S0300000_34.l1).getSecond();
        bindEmojiV2.LIZLLL = ((EmojiContent) aLambdaS257S0300000_34.l0).getImageType();
        bindEmojiV2.LJFF = ((EmojiContent) aLambdaS257S0300000_34.l0).getUrl();
        bindEmojiV2.LJII = true;
        bindEmojiV2.LJIIIIZZ = ((EmojiContent) aLambdaS257S0300000_34.l0).emojiType;
        GifViewHolder gifViewHolder = (GifViewHolder) aLambdaS257S0300000_34.l2;
        BaseContent baseContent = gifViewHolder.C1;
        if (baseContent instanceof EmojiContent) {
            emojiContent = (EmojiContent) baseContent;
        } else {
            emojiContent = null;
        }
        gifViewHolder.u4(emojiContent);
        bindEmojiV2.LJIIJJI = ((GifViewHolder) aLambdaS257S0300000_34.l2).v4();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        boolean z;
        Integer num = (Integer) obj;
        if (((Long) aLambdaS257S0300000_34.l1) != null && num != null) {
            if (num.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            Context context = ((FeedVoipShareInviteViewHolder) aLambdaS257S0300000_34.l2).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GroupChatVideoCallDialog groupChatVideoCallDialog = new GroupChatVideoCallDialog(context);
            groupChatVideoCallDialog.setText(num);
            groupChatVideoCallDialog.setConfirmListener(new ALambdaS46S0310000_34((Ref.ObjectRef) aLambdaS257S0300000_34.l0, (Ref.ObjectRef<StartIMGroupFeedShareParams>) aLambdaS257S0300000_34.l2, (FeedVoipShareInviteViewHolder) aLambdaS257S0300000_34.l1, (Long) z, true));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(groupChatVideoCallDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String avatarUrl;
        C1711350uWg c1711350uWg;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        Owner owner;
        AvatarImageView avatarImageView = (AvatarImageView) aLambdaS257S0300000_34.l0;
        FormatRoom formatRoom = ((C1707860uR3) obj).LIZ;
        if (formatRoom != null && (owner = formatRoom.getOwner()) != null) {
            avatarUrl = owner.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        ImFrescoHelper.LIZIZ(avatarImageView, avatarUrl, "FormatAvatarUI");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((AvatarImageView) aLambdaS257S0300000_34.l0, new ACListenerS16S0200000_2((FormatTitleAvatarUI) aLambdaS257S0300000_34.l2, (View) aLambdaS257S0300000_34.l1, 672));
        FormatPlayServiceLogic formatPlayServiceLogic = ((FormatTitleAvatarUI) aLambdaS257S0300000_34.l2).getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtQl1 = c1711350uWg.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            ((FormatTitleAvatarUI) aLambdaS257S0300000_34.l2).logDetailEntranceShowOrClick("format_detail_entrance_show");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        LiveStreamCoverState setState = (LiveStreamCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((LiveStreamCoverCellLogic) aLambdaS257S0300000_34.l2).getCurrentMessage();
        LiveStreamCoverCellLogic liveStreamCoverCellLogic = (LiveStreamCoverCellLogic) aLambdaS257S0300000_34.l2;
        ShareLiveContent shareLiveContent = liveStreamCoverCellLogic.currentContent;
        C0MXR<? extends BaseContent> splitData = liveStreamCoverCellLogic.getSplitData();
        if (!(splitData instanceof C577040MdP)) {
            splitData = null;
        }
        return new LiveStreamCoverState(currentMessage, shareLiveContent, splitData, ((LiveStreamCoverCellLogic) aLambdaS257S0300000_34.l2).getSessionInfo(), (C1746200vQt) aLambdaS257S0300000_34.l0, null, Integer.valueOf(((LiveStreamCoverCellLogic) aLambdaS257S0300000_34.l2).currentContent.getType()), (InterfaceC909240Zex) aLambdaS257S0300000_34.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = ((View) aLambdaS257S0300000_34.l2).getContext();
            Message message = (Message) aLambdaS257S0300000_34.l0;
            String strValueOf = String.valueOf(message.getMsgId());
            SingleSessionInfo singleSessionInfo = new SingleSessionInfo();
            String conversationId = ((Message) aLambdaS257S0300000_34.l1).getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            singleSessionInfo.setConversationId(conversationId);
            singleSessionInfo.setFromUser(iMUser);
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            C1732450v4i c1732450v4i = new C1732450v4i();
            c1732450v4i.LIZIZ = true;
            iChatRoomServiceLIZIZ.LLFFF(context, message, strValueOf, singleSessionInfo, listEmptyList, c1732450v4i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null) {
            UIUtils.displayToast((FragmentActivity) aLambdaS257S0300000_34.l0, R.string.__res_0x7f113b90);
        } else {
            Lazy lazy = IMFastReplyEnterHalfChatExp.LIZ;
            if (IMFastReplyEnterHalfChatExp.LIZ(((C1848030y58) aLambdaS257S0300000_34.l2).LIZLLL.LIZ)) {
                C1754270vdu.LIZIZ().LJJIFFI((FragmentActivity) aLambdaS257S0300000_34.l0, iMUser, (C1848030y58) aLambdaS257S0300000_34.l2, (IImShareCallback) aLambdaS257S0300000_34.l1);
            } else {
                String strLIZLLL = C1748520vUd.LIZLLL(iMUser);
                if (strLIZLLL != null) {
                    C1744080vNT.LIZ(iMUser, strLIZLLL, LinkScene.FAST_CHAT);
                }
                PlatformAbility.LIZIZ.getInnerPush().LJIILL((FragmentActivity) aLambdaS257S0300000_34.l0, iMUser, (C1848030y58) aLambdaS257S0300000_34.l2, (IImShareCallback) aLambdaS257S0300000_34.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) throws JSONException {
        String strLIZ;
        C970260bFN it = (C970260bFN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strRelease = null;
        if (C1747460vSv.LIZIZ(it.LIZ, it.LIZIZ)) {
            DuxToast.showToast((Context) aLambdaS257S0300000_34.l0, "该功能暂不支持使用", (Drawable) null);
        } else {
            C1747820vTV c1747820vTV = it.LIZIZ.i;
            if (c1747820vTV == null || (strLIZ = c1747820vTV.LIZ()) == null) {
                strLIZ = "0";
            }
            if (!Intrinsics.areEqual(((FlamePetFullNoticeComponent) aLambdaS257S0300000_34.l2).LIZ, "0")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("&anchor_key=pet_elf_");
                sb.append(((FlamePetFullNoticeComponent) aLambdaS257S0300000_34.l2).LIZ);
                strRelease = StringBuilderCache.release(sb);
            } else if (!Intrinsics.areEqual(strLIZ, "0")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("&anchor_key=pet_elf_");
                sb2.append(strLIZ);
                strRelease = StringBuilderCache.release(sb2);
            }
            C1747460vSv.LIZJ((Context) aLambdaS257S0300000_34.l0, it.LIZ, (Message) aLambdaS257S0300000_34.l1, "continued_chat_notice_mature", null, strRelease, 16);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        int i;
        AwemeEmojiReplyResponse awemeEmojiReplyResponse = (AwemeEmojiReplyResponse) obj;
        List<String> emojiList = awemeEmojiReplyResponse.getEmojiList();
        String str = null;
        if (emojiList != null && (emojiList.size() > 2 || (Intrinsics.areEqual(((C1733090v5k) aLambdaS257S0300000_34.l2).LJ, "share_detail") && (!emojiList.isEmpty())))) {
            BaseResponse.ServerTimeExtra serverTimeExtra = awemeEmojiReplyResponse.extra;
            if (serverTimeExtra != null) {
                str = serverTimeExtra.logid;
            }
            ((Function1) aLambdaS257S0300000_34.l0).invoke(new C1708830uSc(0, new C1708260uRh(((Message) aLambdaS257S0300000_34.l1).getMsgId(), ((Message) aLambdaS257S0300000_34.l1).getOrderIndex(), emojiList, true, awemeEmojiReplyResponse.LJJLIIIJLJLI(), str)));
        } else {
            Function1 function1 = (Function1) aLambdaS257S0300000_34.l0;
            if (awemeEmojiReplyResponse.LJJLIIIJLLLLLLLZ()) {
                i = 4;
            } else {
                i = 3;
            }
            function1.invoke(new C1708830uSc(i, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        C1708830uSc it = (C1708830uSc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1708260uRh c1708260uRh = it.LIZIZ;
        if (c1708260uRh != null) {
            AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = (AwemeReplyEmojiListViewModel) aLambdaS257S0300000_34.l2;
            Message message = (Message) aLambdaS257S0300000_34.l0;
            SessionInfo sessionInfo = (SessionInfo) aLambdaS257S0300000_34.l1;
            if (awemeReplyEmojiListViewModel.cl1(message)) {
                awemeReplyEmojiListViewModel.bl1().setValue(c1708260uRh);
                try {
                    String json = GsonUtil.toJson(c1708260uRh);
                    Intrinsics.checkNotNullParameter(message, "<this>");
                    Map<String, String> localExt = message.getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    localExt.put("key_emoji_cache_data", json);
                    C1736770vBg.LJJII(message);
                    C1736770vBg.LJJII(message);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.awemereplay.awe116", "saemd", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                AwemeReplyEmojiListViewModel.gl1(false, sessionInfo);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS257S0300000_34 r6, java.lang.Object r7) {
        /*
            X.0uVK r7 = (X.C1710510uVK) r7
            r4 = 0
            if (r7 == 0) goto L52
            com.bytedance.im.core.model.Conversation r0 = r7.LIZ
            if (r0 == 0) goto L52
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r0.getCoreInfo()
            if (r0 == 0) goto L52
            java.lang.String r5 = r0.getName()
        L13:
            com.bytedance.im.core.model.Conversation r0 = r7.LIZ
            if (r0 == 0) goto L1f
            int r0 = r0.getMemberCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L1f:
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r0
            java.lang.String r3 = r0.getTempTitle()
            if (r3 == 0) goto L4b
            int r0 = r3.length()
            if (r0 <= 0) goto L4b
        L2f:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager) r0
            if (r0 == 0) goto L37
            r0.LIZLLL = r3
        L37:
            java.lang.Object r1 = r6.l2
            com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical r1 = (com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical) r1
            kotlin.jvm.internal.ALambdaS14S2300000_34 r0 = new kotlin.jvm.internal.ALambdaS14S2300000_34
            java.lang.Object r2 = r6.l0
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r2 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r2
            r6 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1.setState(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            if (r5 != 0) goto L50
            java.lang.String r3 = ""
            goto L2f
        L50:
            r3 = r5
            goto L2f
        L52:
            r5 = r4
            if (r7 == 0) goto L1f
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS257S0300000_34.invoke$5(kotlin.jvm.internal.ALambdaS257S0300000_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        IMLog.LIZJ(message);
        Object obj2 = (Continuation) aLambdaS257S0300000_34.l0;
        if (obj2 instanceof ApiServerException) {
            int errorCode = ((ApiException) obj2).getErrorCode();
            boolean z = C1729080uzH.LIZ;
            if (errorCode == 2053) {
                ((TopMessageLogic) aLambdaS257S0300000_34.l2).updateLocalAweme((List) aLambdaS257S0300000_34.l1, null);
            }
        }
        ((TopMessageLogic) aLambdaS257S0300000_34.l2).removeFromUpdatingAwemeList((List) aLambdaS257S0300000_34.l1);
        Continuation continuation = (Continuation) aLambdaS257S0300000_34.l0;
        List list = (List) aLambdaS257S0300000_34.l1;
        Result.m1866constructorimpl(list);
        continuation.resumeWith(list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        Integer numValueOf;
        List<AbstractC1707310uQA> list;
        C1705440uN9 c1705440uN9 = (C1705440uN9) obj;
        IMModuleTag iMModuleTag = IMModuleTag.EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralReplyEmojiViewModel get data, message id is ");
        sb.append(((Message) aLambdaS257S0300000_34.l0).getUniqueId());
        sb.append(", ");
        if (c1705440uN9 != null && (list = c1705440uN9.LIZ) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c1705440uN9 != null) {
            ALambdaS257S0300000_34 aLambdaS257S0300000_342 = new ALambdaS257S0300000_34((AbstractC1705450uNA) aLambdaS257S0300000_34.l2, (AbstractC1705450uNA<C1705440uN9>) aLambdaS257S0300000_34.l1, (SessionInfo) aLambdaS257S0300000_34.l0, (Message) 13);
            Map<String, C1705260uMr> map = C1705250uMq.LIZ;
            String uniqueId = c1705440uN9.LIZIZ.getUniqueId();
            String conversationId = c1705440uN9.LIZIZ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C1705260uMr c1705260uMrLIZ = C1705250uMq.LIZ(conversationId);
            if (!c1705260uMrLIZ.LJIIJJI.contains(uniqueId)) {
                List<AbstractC1707310uQA> list2 = c1705440uN9.LIZ;
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj2 : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Object objInvoke = aLambdaS257S0300000_342.invoke(obj2);
                    if (objInvoke != null) {
                        arrayList.add(objInvoke);
                    }
                    i = i2;
                }
                c1705260uMrLIZ.LJIIJ.add(new C504790JkA(arrayList));
                c1705260uMrLIZ.LJIIJJI.add(uniqueId);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        B2CUrgeCommitResponse response = (B2CUrgeCommitResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.status_code != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code=");
            sb.append(response.status_code);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        } else {
            ((SystemContent) ((BaseContent) aLambdaS257S0300000_34.l0)).setNewTips(response.LJJLIIJ());
            ((SystemContent) ((BaseContent) aLambdaS257S0300000_34.l0)).setScene("b2c_urge_sent_notice");
            Message message = (Message) aLambdaS257S0300000_34.l1;
            if (message != null) {
                message.updateContent((BaseContent) aLambdaS257S0300000_34.l0);
            }
            Message message2 = (Message) aLambdaS257S0300000_34.l1;
            if (message2 != null) {
                message2.addLocalExt("delete_after_quit", "false");
            }
            Message message3 = (Message) aLambdaS257S0300000_34.l1;
            if (message3 != null) {
                message3.addLocalExt("delete_after_reply", "false");
            }
            Message message4 = (Message) aLambdaS257S0300000_34.l1;
            if (message4 != null) {
                message4.addLocalExt("insert_notice_updated", "true");
            }
            Message message5 = (Message) aLambdaS257S0300000_34.l1;
            UpdateMessageParam.LJIIIIZZ.getClass();
            UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
            builder.LIZJ = true;
            builder.LIZLLL = true;
            C1736770vBg.LJJIFFI(message5, builder.LIZ());
            View view = (View) aLambdaS257S0300000_34.l2;
            if (view instanceof TextView) {
                MessageViewHelper.LJIIZILJ((Message) aLambdaS257S0300000_34.l1, (SystemContent) ((BaseContent) aLambdaS257S0300000_34.l0), (TextView) view, null, null);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("widget ");
                sb2.append((View) aLambdaS257S0300000_34.l2);
                sb2.append(" is not a TextView");
                C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb2)), false, false, 14);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(response.status_msg)) {
                DuxToast.showText(((View) aLambdaS257S0300000_34.l2).getContext(), response.status_msg);
            }
            if (Intrinsics.areEqual(response.LJJLIIIJLJLI(), Boolean.TRUE)) {
                FragmentManager fragmentManagerLIZIZ = C1728220uxt.LIZIZ(12, (View) aLambdaS257S0300000_34.l2);
                UrgeReplyUtils.LIZ.getClass();
                UrgeReplyUtils.LIZJ(fragmentManagerLIZIZ, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        XrMobEnterFrom xrMobEnterFrom;
        List<Map<String, String>> list;
        Map map;
        if (((Boolean) obj).booleanValue()) {
            C1721670unK c1721670unK = (C1721670unK) aLambdaS257S0300000_34.l1;
            c1721670unK.LJ = R.drawable.im_ic_action_bar_call_video;
            c1721670unK.LIZJ(C0FEA.LIZ(R.string.__res_0x7f113aba));
            C1721670unK c1721670unK2 = (C1721670unK) aLambdaS257S0300000_34.l1;
            c1721670unK2.getClass();
            c1721670unK2.LJIILL = "video_chat";
            if (((InputPanelParams) aLambdaS257S0300000_34.l2).LIZ.getLoadingByHalfScreen()) {
                xrMobEnterFrom = XrMobEnterFrom.CHAT_HALF;
            } else {
                xrMobEnterFrom = XrMobEnterFrom.CHAT;
            }
            List<Map<String, String>> list2 = null;
            XrMobParams xrMobParams = new XrMobParams(xrMobEnterFrom.getValue(), XrMobEnterMethod.ACTION_BAR.getValue(), null, null);
            C1721670unK c1721670unK3 = (C1721670unK) aLambdaS257S0300000_34.l1;
            ChatCallSelectBottomChannel chatCallSelectBottomChannel = new ChatCallSelectBottomChannel(xrMobParams, (InputPanelParams) aLambdaS257S0300000_34.l2);
            C1721850unc c1721850unc = (C1721850unc) aLambdaS257S0300000_34.l0;
            C1721670unK c1721670unK4 = (C1721670unK) aLambdaS257S0300000_34.l1;
            chatCallSelectBottomChannel.LIZLLL = false;
            chatCallSelectBottomChannel.LIZJ = true;
            if (c1721850unc != null) {
                list2 = c1721850unc.LJIJJLI;
            }
            chatCallSelectBottomChannel.LJ = list2;
            if (c1721850unc != null && (list = c1721850unc.LJIJJLI) != null && (map = (Map) CollectionsKt___CollectionsKt.randomOrNull(list, Random.Default)) != null) {
                String str = (String) map.get("self_sticker_id");
                String str2 = (String) map.get("other_sticker_id");
                if (IMExtensionsKt.isNonNullOrEmpty(str) || IMExtensionsKt.isNonNullOrEmpty(str2)) {
                    c1721670unK4.getClass();
                    c1721670unK4.LJIILL = "prop_video_call";
                }
            }
            c1721670unK3.LJIIIIZZ = chatCallSelectBottomChannel;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) throws JSONException {
        String str;
        String str2;
        Map map = (Map) obj;
        if (map != null) {
            Map map2 = (Map) aLambdaS257S0300000_34.l0;
            for (Map.Entry entry : map.entrySet()) {
                C1743540vMb c1743540vMb = (C1743540vMb) map2.get(entry.getKey());
                String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(entry, 4);
                if (c1743540vMb != null) {
                    c1743540vMb.i = (Emoji) entry.getValue();
                    c1743540vMb.LJIILL(((Emoji) entry.getValue()).getAnimateUrl(), availableUploadPath, false);
                }
            }
        }
        List<Pair> list = (List) aLambdaS257S0300000_34.l1;
        C1743530vMa c1743530vMa = (C1743530vMa) aLambdaS257S0300000_34.l2;
        for (Pair pair : list) {
            if (((C1743540vMb) pair.getSecond()).b <= 0) {
                pair.getSecond().getClass();
                System.currentTimeMillis();
                C1744740vOX.LIZ((PhotoParam) pair.getFirst(), (InterfaceC558330LoK) pair.getSecond(), false);
            }
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            Map<String, String> map3 = c1743530vMa.LIZIZ;
            String str3 = null;
            if (map3 != null) {
                str = map3.get("enter_from");
            } else {
                str = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("enter_from", str);
            Map<String, String> map4 = c1743530vMa.LIZIZ;
            if (map4 != null) {
                str2 = map4.get(Scene.SCENE_SERVICE);
            } else {
                str2 = null;
            }
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str2);
            c1849320y7D.LJJIFFI("emoji_type", "original");
            c1849320y7D.LJJIFFI("enter_method", "click_plus");
            Map<String, String> map5 = c1743530vMa.LIZIZ;
            if (map5 != null) {
                str3 = map5.get("chat_type");
            }
            c1849320y7D.LJJIFFI("chat_type", str3);
            C1866710yZG.LJFF("favorite_emoji", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String avatarUrl;
        String nickName;
        InterfaceC1162304Zu interfaceC1162304Zu;
        ImageView imageView;
        Owner owner;
        Owner owner2;
        C1707860uR3 c1707860uR3 = (C1707860uR3) obj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS257S0300000_34.l1, R.id.jg2);
        FormatHalfTitleUI formatHalfTitleUI = (FormatHalfTitleUI) aLambdaS257S0300000_34.l2;
        View view = (View) aLambdaS257S0300000_34.l1;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FormatRoom formatRoom = c1707860uR3.LIZ;
        if (formatRoom != null && (owner2 = formatRoom.getOwner()) != null) {
            avatarUrl = owner2.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        ImFrescoHelper.LIZIZ(simpleDraweeView, avatarUrl, "FormatAvatarUI");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS46S0200000_34(formatHalfTitleUI, view, 13));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS257S0300000_34.l1, R.id.jhq);
        FormatRoom formatRoom2 = c1707860uR3.LIZ;
        if (formatRoom2 == null || (owner = formatRoom2.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            nickName = "";
        }
        textView.setText(nickName);
        C1711350uWg c1711350uWg = ((FormatHalfTitleUI) aLambdaS257S0300000_34.l2).getFormatPlayServiceLogic().e;
        if (c1711350uWg != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1711350uWg.A.LIZ(c1711350uWg, C1711350uWg.F[25])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue() && (imageView = (ImageView) aLambdaS257S0300000_34.l0) != null) {
            imageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        boolean z;
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value;
        FormatRoom.FormatUser formatInfo;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatRoom value2;
        String nickName;
        Owner owner;
        C1707860uR3 c1707860uR3 = (C1707860uR3) obj;
        TextView tvName = ((FormatTitleContentUI) aLambdaS257S0300000_34.l2).getTvName();
        if (tvName != null) {
            FormatRoom formatRoom = c1707860uR3.LIZ;
            if (formatRoom == null || (owner = formatRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                nickName = "";
            }
            tvName.setText(nickName);
        }
        TextView tvTopHint = ((FormatTitleContentUI) aLambdaS257S0300000_34.l2).getTvTopHint();
        if (tvTopHint != null) {
            C1711360uWh c1711360uWh = C1711360uWh.LIZ;
            FormatPlayServiceLogic formatPlayServiceLogic = ((FormatTitleContentUI) aLambdaS257S0300000_34.l2).getFormatPlayServiceLogic();
            boolean z2 = true;
            boolean zAreEqual = false;
            if (formatPlayServiceLogic != null && (c1711350uWg3 = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl12 = c1711350uWg3.kl1()) != null && (value2 = interfaceC1162704ZyKl12.getValue()) != null && value2.isAssistant()) {
                z = true;
            } else {
                z = false;
            }
            FormatPlayServiceLogic formatPlayServiceLogic2 = ((FormatTitleContentUI) aLambdaS257S0300000_34.l2).getFormatPlayServiceLogic();
            if (formatPlayServiceLogic2 == null || (c1711350uWg2 = formatPlayServiceLogic2.e) == null || (interfaceC1162204ZtQl1 = c1711350uWg2.ql1()) == null || !interfaceC1162204ZtQl1.getValue().booleanValue()) {
                z2 = false;
            }
            FormatPlayServiceLogic formatPlayServiceLogic3 = ((FormatTitleContentUI) aLambdaS257S0300000_34.l2).getFormatPlayServiceLogic();
            if (formatPlayServiceLogic3 != null && (c1711350uWg = formatPlayServiceLogic3.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value.getFormatInfo()) != null) {
                zAreEqual = Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE);
            }
            c1711360uWh.getClass();
            String str = "24小时在线";
            if (!z && z2) {
                str = zAreEqual ? "公开·所有人可互动" : "私密·仅自己可互动";
            }
            tvTopHint.setText(str);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) aLambdaS257S0300000_34.l1, new ACListenerS40S0100000_2((View) aLambdaS257S0300000_34.l0, 2568));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        DspMusicContent dspMusicContent;
        boolean zAreEqual;
        List list = (List) obj;
        DspMusicCardHandler dspMusicCardHandler = (DspMusicCardHandler) aLambdaS257S0300000_34.l2;
        List<Message> list2 = (List) aLambdaS257S0300000_34.l1;
        Intrinsics.checkNotNull(list);
        boolean z = ((Ref.BooleanRef) aLambdaS257S0300000_34.l0).element;
        dspMusicCardHandler.getClass();
        ArrayList arrayList = new ArrayList();
        for (Message message : list2) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            Object obj2 = null;
            if ((baseContentLIZ instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContentLIZ) != null && (dspMusicContent.getType() != 0 || z)) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C776960UTb c776960UTb = (C776960UTb) next;
                    if (dspMusicContent.getType() == 0) {
                        zAreEqual = Intrinsics.areEqual(c776960UTb.LIZ, C1729600v07.LJIILIIL(message));
                    } else {
                        zAreEqual = Intrinsics.areEqual(c776960UTb.LIZ, dspMusicContent.getMusicId());
                    }
                    if (zAreEqual) {
                        obj2 = next;
                        break;
                    }
                }
                arrayList.add(new C20453114tq(dspMusicCardHandler, message, obj2, true, 0L, 56));
            }
        }
        dspMusicCardHandler.LJIILJJIL(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        DspMusicContent dspMusicContent;
        boolean zAreEqual;
        ShareDspMusicDetailList shareDspMusicDetailList = (ShareDspMusicDetailList) obj;
        DspMusicCardHandler dspMusicCardHandler = (DspMusicCardHandler) aLambdaS257S0300000_34.l2;
        List<Message> list = (List) aLambdaS257S0300000_34.l1;
        Intrinsics.checkNotNull(shareDspMusicDetailList);
        boolean z = ((Ref.BooleanRef) aLambdaS257S0300000_34.l0).element;
        dspMusicCardHandler.getClass();
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            Object obj2 = null;
            if ((baseContentLIZ instanceof DspMusicContent) && (dspMusicContent = (DspMusicContent) baseContentLIZ) != null && (dspMusicContent.getType() == 0 || z)) {
                List<ShareDspMusicDetailList.Music> shareDspList = shareDspMusicDetailList.getShareDspList();
                if (shareDspList != null) {
                    Iterator<T> it = shareDspList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        ShareDspMusicDetailList.Music music = (ShareDspMusicDetailList.Music) next;
                        if (dspMusicContent.getType() != 0) {
                            zAreEqual = Intrinsics.areEqual(music.getId(), C1729600v07.LJIILIIL(message));
                        } else {
                            zAreEqual = Intrinsics.areEqual(music.getId(), dspMusicContent.getMusicId());
                        }
                        if (zAreEqual) {
                            obj2 = next;
                            break;
                        }
                    }
                }
                arrayList.add(new C20453114tq(dspMusicCardHandler, message, obj2, true, 0L, 56));
            }
        }
        dspMusicCardHandler.LJIILJJIL(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String secUid;
        String secUid2;
        String strLIZ;
        IMUser iMUser = (IMUser) obj;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindGroupPFPStyle 该轮次交换完成 quoteMsg.secSender = ");
        sb.append(((Message) aLambdaS257S0300000_34.l1).getSecSender());
        sb.append(" it?.secUid = ");
        String strLJIIJ = null;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        sb.append(secUid);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (((Message) aLambdaS257S0300000_34.l1).isRecalled()) {
            DuxTextView duxTextView = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).f10776Y;
            if (duxTextView != null) {
                if (C1728280uxz.LJIIIIZZ((StoryPictureContent) aLambdaS257S0300000_34.l0)) {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f11463e);
                } else {
                    strLIZ = C0FEA.LIZ(R.string.__res_0x7f11463d);
                }
                duxTextView.setText(strLIZ);
            }
            DuxTextView duxTextView2 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).Z;
            if (duxTextView2 != null) {
                C1707880uR5.LIZLLL(duxTextView2);
            }
            EllipsizeLayout ellipsizeLayout = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).f10775X;
            if (ellipsizeLayout != null) {
                C1707880uR5.LJFF(ellipsizeLayout);
            }
            DuxTextView duxTextView3 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).f10776Y;
            if (duxTextView3 != null) {
                C1707880uR5.LJFF(duxTextView3);
            }
        } else if (CommonExtKt.LJIILIIL((Message) aLambdaS257S0300000_34.l1)) {
            String secSender = ((Message) aLambdaS257S0300000_34.l1).getSecSender();
            if (iMUser != null) {
                secUid2 = iMUser.getSecUid();
            } else {
                secUid2 = null;
            }
            if (Intrinsics.areEqual(secSender, secUid2)) {
                IMLog2.LIZ(iMModuleTag, "bindGroupPFPStyle 该轮次交换完成", null);
                EllipsizeLayout ellipsizeLayout2 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).f10775X;
                if (ellipsizeLayout2 != null) {
                    C1707880uR5.LJFF(ellipsizeLayout2);
                }
                DuxTextView duxTextView4 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).f10776Y;
                if (duxTextView4 != null) {
                    C1707880uR5.LJFF(duxTextView4);
                }
                DuxTextView duxTextView5 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).f10776Y;
                if (duxTextView5 != null) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    if (iMUser != null) {
                        strLJIIJ = C1729700v0H.LJIIJ((Message) aLambdaS257S0300000_34.l1, iMUser, ((Message) aLambdaS257S0300000_34.l1).getConversationId());
                    }
                    duxTextView5.setText(GroupPFPHelper.LIZJ(strLJIIJ));
                }
                DuxTextView duxTextView6 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).Z;
                if (duxTextView6 != null) {
                    C1707880uR5.LJFF(duxTextView6);
                }
                DuxTextView duxTextView7 = ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS257S0300000_34.l2).Z;
                if (duxTextView7 != null) {
                    duxTextView7.setText(C0FEA.LIZ(R.string.__res_0x7f114637));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String secUid;
        String strLJIIJ;
        UrlModel avatarThumb;
        String strLIZ;
        StoryPictureContent storyPictureContent;
        IMUser iMUser = (IMUser) obj;
        String strLJIIJ2 = null;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(secUid, ((Message) aLambdaS257S0300000_34.l1).getSecSender())) {
            IMChangeStoryImageFeedViewHolder iMChangeStoryImageFeedViewHolder = (IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2;
            if (!iMChangeStoryImageFeedViewHolder.K) {
                AvatarImageView avatarImageView = iMChangeStoryImageFeedViewHolder.S;
                if (iMUser != null) {
                    avatarThumb = iMUser.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                ImFrescoHelper.LIZ(avatarImageView, avatarThumb, "IMChangeStoryImageFeedViewHolder");
                DuxTextView duxTextView = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).V;
                if (duxTextView != null) {
                    GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                    if (iMUser != null) {
                        strLJIIJ2 = C1729700v0H.LJIIJ((Message) aLambdaS257S0300000_34.l1, iMUser, ((Message) aLambdaS257S0300000_34.l1).getConversationId());
                    }
                    duxTextView.setText(GroupPFPHelper.LIZJ(strLJIIJ2));
                }
                DuxTextView duxTextView2 = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).W;
                if (duxTextView2 != null) {
                    if (ABIMExchangeLocationSetting.LIZ() && (storyPictureContent = (StoryPictureContent) aLambdaS257S0300000_34.l0) != null && storyPictureContent.isExchangeLocation()) {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f114632);
                    } else {
                        strLIZ = C0FEA.LIZ(R.string.__res_0x7f114640);
                    }
                    duxTextView2.setText(strLIZ);
                }
                EllipsizeLayout ellipsizeLayout = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).f10779X;
                if (ellipsizeLayout != null) {
                    C1707880uR5.LIZLLL(ellipsizeLayout);
                }
            } else {
                EllipsizeLayout ellipsizeLayout2 = iMChangeStoryImageFeedViewHolder.f10779X;
                if (ellipsizeLayout2 != null) {
                    C1707880uR5.LJFF(ellipsizeLayout2);
                }
                DuxTextView duxTextView3 = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).f10780Y;
                if (duxTextView3 != null) {
                    C1707880uR5.LJFF(duxTextView3);
                }
                DuxTextView duxTextView4 = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).f10780Y;
                if (duxTextView4 != null) {
                    GroupPFPHelper groupPFPHelper2 = GroupPFPHelper.a;
                    if (iMUser != null) {
                        strLJIIJ = C1729700v0H.LJIIJ((Message) aLambdaS257S0300000_34.l1, iMUser, ((Message) aLambdaS257S0300000_34.l1).getConversationId());
                    } else {
                        strLJIIJ = "";
                    }
                    duxTextView4.setText(GroupPFPHelper.LIZJ(strLJIIJ));
                }
                DuxTextView duxTextView5 = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).Z;
                if (duxTextView5 != null) {
                    C1707880uR5.LJFF(duxTextView5);
                }
                DuxTextView duxTextView6 = ((IMChangeStoryImageFeedViewHolder) aLambdaS257S0300000_34.l2).Z;
                if (duxTextView6 != null) {
                    duxTextView6.setText(C0FEA.LIZ(R.string.__res_0x7f114637));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        int i;
        List<C1751440vZL> listLJJLIIIJLJLI;
        VoiceRecognitionResponse voiceRecognitionResponse = (VoiceRecognitionResponse) obj;
        int i2 = 0;
        if (voiceRecognitionResponse != null && (listLJJLIIIJLJLI = voiceRecognitionResponse.LJJLIIIJLJLI()) != null) {
            List list = (List) aLambdaS257S0300000_34.l0;
            List list2 = (List) aLambdaS257S0300000_34.l1;
            C1751140vYr c1751140vYr = (C1751140vYr) aLambdaS257S0300000_34.l2;
            int i3 = 0;
            for (C1751440vZL c1751440vZL : listLJJLIIIJLJLI) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Message message = (Message) it.next();
                        if (C1748690vUu.LIZ(c1751440vZL.LIZIZ()) && Intrinsics.areEqual(String.valueOf(message.getMsgId()), c1751440vZL.LIZ())) {
                            list2.add(new C20453114tq(c1751140vYr, message, c1751440vZL, true, 0L, 56));
                            i3++;
                            break;
                        }
                    } else {
                        i2++;
                        break;
                    }
                }
            }
            i = i2;
            i2 = i3;
        } else {
            i = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i2, "audio_cnt");
        c1849320y7D.LJIL(i, "failed_cnt");
        C1866710yZG.LJFF("audio_auto_to_text", c1849320y7D.builder());
        ((C1751140vYr) aLambdaS257S0300000_34.l2).LJIILJJIL((List) aLambdaS257S0300000_34.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS257S0300000_34 r10, java.lang.Object r11) throws org.json.JSONException {
        /*
            X.0bFN r11 = (X.C970260bFN) r11
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Object r0 = r10.l2
            X.0vSn r0 = (X.C1747380vSn) r0
            java.lang.Object r7 = r10.l0
            com.bytedance.im.core.model.Message r7 = (com.bytedance.im.core.model.Message) r7
            java.lang.Object r3 = r10.l1
            android.view.View r3 = (android.view.View) r3
            r0.getClass()
            com.bytedance.im.core.model.Conversation r1 = r11.LIZ
            X.15NB r0 = r11.LIZIZ
            boolean r6 = X.C1747460vSv.LIZIZ(r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r5 = X.C576640Mcl.LIZ(r7)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent
            r4 = 0
            if (r0 != 0) goto L44
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "baseContent="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            r0 = 14
            X.C559630LqQ.LJI(r2, r4, r4, r0)
        L41:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L44:
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r5 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent) r5
            java.lang.String r4 = r5.getScene()
            if (r4 == 0) goto L69
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r1 = r5.getType()
            r0 = 164(0xa4, float:2.3E-43)
            if (r1 != r0) goto L60
            java.lang.String r1 = "activity_name"
            java.lang.String r0 = "incentive_chat"
            r2.put(r1, r0)
        L60:
            java.lang.String r1 = r7.getConversationId()
            java.lang.String r0 = ""
            X.C1854550yFe.LJJJJLI(r4, r1, r0, r2)
        L69:
            if (r6 == 0) goto L77
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            r1 = 2131838489(0x7f114619, float:1.9310203E38)
            r0 = 0
            com.bytedance.dux.toast.DuxToast.showToast(r2, r1, r0)
            goto L41
        L77:
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent> r1 = com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent.class
            r0 = 1
            java.lang.Object r2 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r7, r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent) r2
            if (r2 == 0) goto Lb8
            int r1 = r2.getType()
            r0 = 207(0xcf, float:2.9E-43)
            if (r1 != r0) goto La8
            boolean r0 = r7.isSelf()
            if (r0 == 0) goto La5
            java.lang.String r8 = "continued_chat_notice_new_makeup"
        L92:
            android.content.Context r5 = r3.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.bytedance.im.core.model.Conversation r6 = r11.LIZ
            r9 = 0
            r11 = 48
            r10 = r9
            X.C1747460vSv.LIZJ(r5, r6, r7, r8, r9, r10, r11)
            goto L41
        La5:
            java.lang.String r8 = "continued_chat_notice_friend_makeup"
            goto L92
        La8:
            java.util.Map r1 = r2.getMobExt()
            if (r1 == 0) goto Lb8
            java.lang.String r0 = "achieve_enter_method"
            java.lang.Object r8 = r1.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L92
        Lb8:
            java.lang.String r8 = "streak_achievement_click"
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS257S0300000_34.invoke$31(kotlin.jvm.internal.ALambdaS257S0300000_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        int i;
        C1721370umq c1721370umq = (C1721370umq) obj;
        if (c1721370umq.a != null) {
            if (ABTestTitleBarActiveLocationOpt.LIZ() && c1721370umq.e) {
                AvatarImageView avatarImageView = (AvatarImageView) aLambdaS257S0300000_34.l1;
                UrlModel urlModel = c1721370umq.a;
                final boolean z = ((ChatAvatarUI) aLambdaS257S0300000_34.l2).isColorRingShowing;
                BasePostprocessor basePostprocessor = new BasePostprocessor(z) { // from class: X.0wE3
                    public final boolean LIZ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final String getName() {
                        return "ChatAvatarActivePointProcessor";
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        return new SimpleCacheKey("ChatAvatarActivePointProcessor");
                    }

                    {
                        this.LIZ = z;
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
                            canvas.drawRect(0.0f, 0.0f, width, height, paint);
                            paint.reset();
                            paint.setAntiAlias(true);
                            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            if (this.LIZ) {
                                canvas.drawCircle((float) ((width * 9) / 10.0d), (float) ((height * 9) / 10.0d), (float) ((width / 30) * 9.0d), paint);
                            } else {
                                canvas.drawCircle((float) ((width * 5) / 6.0d), (float) ((height * 5) / 6.0d), (float) (width / 4.0d), paint);
                            }
                            CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                            Intrinsics.checkNotNull(closeableReferenceCloneOrNull);
                            return closeableReferenceCloneOrNull;
                        } finally {
                            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                        }
                    }
                };
                if (avatarImageView != null) {
                    if (C562910Lvi.LIZ(urlModel)) {
                        ImFrescoHelper.LIZ.getClass();
                        ImFrescoHelper.LJI(avatarImageView, "ChatAvatarUI", -1, -1);
                    } else {
                        C555440Ljf c555440Ljf = new C555440Ljf(avatarImageView);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cause_");
                        sb.append("ChatAvatarUI");
                        c555440Ljf.LIZ(StringBuilderCache.release(sb));
                        c555440Ljf.LIZ.setUrlModel(urlModel);
                        c555440Ljf.LIZ.setPostprocessor(basePostprocessor);
                        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJIJJ = true;
                        frescoLoadParams.LJJI = true;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                    }
                }
            } else {
                ImFrescoHelper.LIZ((AvatarImageView) aLambdaS257S0300000_34.l1, c1721370umq.a, "ChatAvatarUI");
            }
        } else if (c1721370umq.b != null) {
            if (ABTestTitleBarActiveLocationOpt.LIZ() && c1721370umq.e) {
                AvatarImageView avatarImageView2 = (AvatarImageView) aLambdaS257S0300000_34.l1;
                String str = c1721370umq.b;
                final boolean z2 = ((ChatAvatarUI) aLambdaS257S0300000_34.l2).isColorRingShowing;
                BasePostprocessor basePostprocessor2 = new BasePostprocessor(z2) { // from class: X.0wE3
                    public final boolean LIZ;

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final String getName() {
                        return "ChatAvatarActivePointProcessor";
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CacheKey getPostprocessorCacheKey() {
                        return new SimpleCacheKey("ChatAvatarActivePointProcessor");
                    }

                    {
                        this.LIZ = z2;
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
                            canvas.drawRect(0.0f, 0.0f, width, height, paint);
                            paint.reset();
                            paint.setAntiAlias(true);
                            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                            if (this.LIZ) {
                                canvas.drawCircle((float) ((width * 9) / 10.0d), (float) ((height * 9) / 10.0d), (float) ((width / 30) * 9.0d), paint);
                            } else {
                                canvas.drawCircle((float) ((width * 5) / 6.0d), (float) ((height * 5) / 6.0d), (float) (width / 4.0d), paint);
                            }
                            CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                            Intrinsics.checkNotNull(closeableReferenceCloneOrNull);
                            return closeableReferenceCloneOrNull;
                        } finally {
                            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                        }
                    }
                };
                if (avatarImageView2 != null) {
                    C555440Ljf c555440Ljf2 = new C555440Ljf(avatarImageView2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cause_");
                    sb2.append("ChatAvatarUI");
                    c555440Ljf2.LIZ(StringBuilderCache.release(sb2));
                    c555440Ljf2.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                    c555440Ljf2.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                    frescoLoadParams2.LJIJJ = true;
                    frescoLoadParams2.setPostprocessor(basePostprocessor2);
                    FrescoLoadParams frescoLoadParams3 = c555440Ljf2.LIZ;
                    frescoLoadParams3.LJJI = true;
                    frescoLoadParams3.LIZLLL = str;
                    ImFrescoHelper.loadFresco(frescoLoadParams3);
                }
            } else {
                ImFrescoHelper.LIZIZ((AvatarImageView) aLambdaS257S0300000_34.l1, c1721370umq.b, "ChatAvatarUI_0");
            }
        }
        GenericDraweeHierarchy hierarchy = ((AvatarImageView) aLambdaS257S0300000_34.l1).getHierarchy();
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(c1721370umq.c);
        hierarchy.setRoundingParams(roundingParams);
        ImageView imageView = (ImageView) aLambdaS257S0300000_34.l0;
        if (c1721370umq.e) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS257S0300000_34 aLambdaS257S0300000_34, Object obj) {
        String conversationId;
        UrlModel displayAvatar;
        boolean z;
        C1702080uHj c1702080uHj;
        IMUser imUser;
        C1702080uHj c1702080uHj2;
        C1702080uHj c1702080uHj3;
        IMUser imUser2;
        String roleTag;
        IMUser imUser3;
        C1702080uHj c1702080uHj4;
        C1702080uHj c1702080uHj5;
        C1702080uHj c1702080uHj6;
        String roleTag2;
        C1702080uHj c1702080uHj7;
        C1702170uHs c1702170uHsLJII;
        C1702080uHj c1702080uHj8;
        boolean z2;
        C1702170uHs c1702170uHsLJII2;
        IMMember iMMember = (IMMember) obj;
        boolean z3 = true;
        if (iMMember != null && iMMember.getUid() == ((BasicViewHolder) aLambdaS257S0300000_34.l2).Z2().getSender()) {
            ((Ref.BooleanRef) aLambdaS257S0300000_34.l1).element = true;
            T t2 = ((BasicViewHolder) aLambdaS257S0300000_34.l2).v2;
            String roleTag3 = null;
            if (t2 != 0 && (c1702170uHsLJII2 = t2.LJII()) != null) {
                c1702170uHsLJII2.LIZ = null;
            }
            BasicViewHolder basicViewHolder = (BasicViewHolder) aLambdaS257S0300000_34.l2;
            Conversation conversation = (Conversation) aLambdaS257S0300000_34.l0;
            Message messageZ2 = basicViewHolder.Z2();
            ((BasicViewHolder) aLambdaS257S0300000_34.l2).getPosition();
            if (basicViewHolder.n4 != null) {
                T t3 = basicViewHolder.v2;
                if (t3 != 0 && (c1702080uHj8 = t3.LIZLLL) != null) {
                    if (iMMember != null && iMMember.getMember() != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    c1702080uHj8.LIZIZ = z2;
                }
                T t4 = basicViewHolder.v2;
                if (t4 != 0 && (c1702170uHsLJII = t4.LJII()) != null) {
                    c1702170uHsLJII.LIZ = null;
                }
                if (conversation != null) {
                    conversationId = conversation.getConversationId();
                } else {
                    conversationId = null;
                }
                String strLJIIJJI = C1729700v0H.LJIIJJI(iMMember, conversationId);
                if (iMMember != null) {
                    displayAvatar = iMMember.getDisplayAvatar();
                } else {
                    displayAvatar = null;
                }
                basicViewHolder.m2(messageZ2, displayAvatar, strLJIIJJI, "avatar-bindGroupUserNewReal");
                if (conversation != null && ConversationExtKt.LJLLILLLL(conversation) && conversation.isMember()) {
                    z = true;
                } else {
                    z = false;
                }
                basicViewHolder.G2(messageZ2, strLJIIJJI, z);
                basicViewHolder.w2(conversation, iMMember);
                SessionInfo sessionInfo = basicViewHolder.n4;
                if (sessionInfo == null || !sessionInfo.isGroupChat()) {
                    z3 = false;
                }
                if (z3) {
                    if (basicViewHolder.y3()) {
                        User userLIZIZ = C0FQE.LIZIZ();
                        if (!C1748700vUv.LIZ(IMUser.Companion.fromUser(userLIZIZ))) {
                            TextView textView = basicViewHolder.i;
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                            T t5 = basicViewHolder.v2;
                            if (t5 != 0 && (c1702080uHj7 = t5.LIZLLL) != null) {
                                c1702080uHj7.LJIJI = 8;
                            }
                        } else {
                            TextView textView2 = basicViewHolder.i;
                            if (textView2 != null) {
                                if (userLIZIZ != null) {
                                    roleTag2 = userLIZIZ.getRoleTag();
                                } else {
                                    roleTag2 = null;
                                }
                                textView2.setText(roleTag2);
                            }
                            T t6 = basicViewHolder.v2;
                            if (t6 != 0 && (c1702080uHj6 = t6.LIZLLL) != null) {
                                if (userLIZIZ != null) {
                                    roleTag3 = userLIZIZ.getRoleTag();
                                }
                                c1702080uHj6.LJIJ = roleTag3;
                            }
                            TextView textView3 = basicViewHolder.i;
                            if (textView3 != null) {
                                textView3.setVisibility(0);
                            }
                            T t7 = basicViewHolder.v2;
                            if (t7 != 0 && (c1702080uHj5 = t7.LIZLLL) != null) {
                                c1702080uHj5.LJIJI = 0;
                            }
                        }
                    } else {
                        if (iMMember != null) {
                            imUser = iMMember.getImUser();
                        } else {
                            imUser = null;
                        }
                        if (!C1748700vUv.LIZ(imUser)) {
                            TextView textView4 = basicViewHolder.i;
                            if (textView4 != null) {
                                textView4.setVisibility(8);
                            }
                            T t8 = basicViewHolder.v2;
                            if (t8 != 0 && (c1702080uHj4 = t8.LIZLLL) != null) {
                                c1702080uHj4.LJIJI = 8;
                            }
                        } else {
                            TextView textView5 = basicViewHolder.i;
                            if (textView5 != null) {
                                if (iMMember != null && (imUser3 = iMMember.getImUser()) != null) {
                                    roleTag = imUser3.getRoleTag();
                                } else {
                                    roleTag = null;
                                }
                                textView5.setText(roleTag);
                            }
                            T t9 = basicViewHolder.v2;
                            if (t9 != 0 && (c1702080uHj3 = t9.LIZLLL) != null) {
                                if (iMMember != null && (imUser2 = iMMember.getImUser()) != null) {
                                    roleTag3 = imUser2.getRoleTag();
                                }
                                c1702080uHj3.LJIJ = roleTag3;
                            }
                            TextView textView6 = basicViewHolder.i;
                            if (textView6 != null) {
                                textView6.setVisibility(0);
                            }
                            T t10 = basicViewHolder.v2;
                            if (t10 != 0 && (c1702080uHj2 = t10.LIZLLL) != null) {
                                c1702080uHj2.LJIJI = 0;
                            }
                        }
                    }
                } else {
                    TextView textView7 = basicViewHolder.i;
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                    T t11 = basicViewHolder.v2;
                    if (t11 != 0 && (c1702080uHj = t11.LIZLLL) != null) {
                        c1702080uHj.LJIJI = 8;
                    }
                }
                basicViewHolder.k2();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel, Message message, SessionInfo sessionInfo, int i) {
        super(1);
        this.$t = i;
        this.l2 = awemeReplyEmojiListViewModel;
        this.l0 = message;
        this.l1 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS257S0300000_34(LongVideoInfoCellLogic longVideoInfoCellLogic, LongVideoInfoCellLogic longVideoInfoCellLogic2, Ref.ObjectRef<String> objectRef, ShareAwemeContent.LongVideoInfo longVideoInfo) {
        super(1);
        this.$t = longVideoInfo;
        this.l2 = longVideoInfoCellLogic;
        this.l0 = longVideoInfoCellLogic2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(AIMsgErrorRetryCellUI aIMsgErrorRetryCellUI, Message message, AIMsgErrorRetryState aIMsgErrorRetryState, int i) {
        super(1);
        this.$t = i;
        this.l2 = aIMsgErrorRetryCellUI;
        this.l0 = message;
        this.l1 = aIMsgErrorRetryState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(LiveStreamCoverCellLogic liveStreamCoverCellLogic, C1746200vQt c1746200vQt, InterfaceC909240Zex interfaceC909240Zex, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveStreamCoverCellLogic;
        this.l0 = c1746200vQt;
        this.l1 = interfaceC909240Zex;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(C1747380vSn c1747380vSn, Message message, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1747380vSn;
        this.l0 = message;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(AIPlogCellUI aIPlogCellUI, Message message, AIPlogState aIPlogState, int i) {
        super(1);
        this.$t = i;
        this.l2 = aIPlogCellUI;
        this.l0 = message;
        this.l1 = aIPlogState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(View view, Message message, Message message2, int i) {
        super(1);
        this.$t = i;
        this.l2 = view;
        this.l0 = message;
        this.l1 = message2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS257S0300000_34(FragmentActivity fragmentActivity, C1848030y58 c1848030y58, IImShareCallback iImShareCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = c1848030y58;
        this.l1 = iImShareCallback;
    }
}
