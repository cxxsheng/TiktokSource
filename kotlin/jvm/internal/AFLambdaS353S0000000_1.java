package kotlin.jvm.internal;

import X.AbstractC1467005hx;
import X.AnonymousClass0436;
import X.C03TP;
import X.C03WT;
import X.C03WY;
import X.C1027390cjW;
import X.C1053070dOw;
import X.C10734041p;
import X.C1093580eSH;
import X.C1349370l6q;
import X.C1390250mAm;
import X.C1404260mXN;
import X.C1653400t1D;
import X.C1653670t1e;
import X.C1653740t1l;
import X.C1660490tCe;
import X.C1693080u3D;
import X.C2032007qt;
import X.C21629519e6;
import X.C2208601BPj;
import X.C809602zD;
import X.C813402zp;
import X.C918503bg;
import X.C938403et;
import X.C938703ew;
import X.InterfaceC1021410cZs;
import X.InterfaceC10822044z;
import X.InterfaceC8236033n;
import X.InterfaceC8237033o;
import X.InterfaceC8241033s;
import X.InterfaceC8391039m;
import X.InterfaceC848903Dg;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.contactsKit.internal.AutoGrantUidPermissionHelper;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountKeyboardBarrierComponent;
import com.ss.android.ugc.aweme.aggregation.viewholder.AggregatedItemSlidesViewHolder;
import com.ss.android.ugc.aweme.aggregation.viewholder.AggregatedItemVideoViewHolder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCollectListLargeModeExp;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.bigcard.FeedSwipeGuideView;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserPagerView;
import com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView;
import com.ss.android.ugc.aweme.bigcard.viewholder.FeedCardPagerHolder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.adapter.vh.NearbyLifeServiceVideoCardViewHolder;
import com.ss.android.ugc.aweme.closefriends.feed.viewholder.CloseFriendsMomentPhotosViewHolder;
import com.ss.android.ugc.aweme.closefriends.moment3.base.BaseMomentComponentFactory;
import com.ss.android.ugc.aweme.closefriends.moment3.item.holder.MomentEmptyStatusViewHolder;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.OftenWatchInfoViewHolder;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.multi.SearchAutoColumnBoundaryHelper;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.sticker.vh.FeedStickerCardViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.ExplainReplayViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.FeedImageViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.ProductCardViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoErrorViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.playable.PlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.formatlvideo.FormatFeedVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModuleFactory;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.friends.ws.RelationChange;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.feed.vh.IMMsgFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.view.MentionFeedEmptyViewHolder;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.mate.feedcard.MateObdFeedAddMateCardManager;
import com.ss.android.ugc.aweme.mate.feedcard.exp.MateObdFeedCardSettings;
import com.ss.android.ugc.aweme.mate.feedcard.ui.HollowAvatarBorderView;
import com.ss.android.ugc.aweme.mate.feedcard.ui.MateObdFeedAddMateCardView;
import com.ss.android.ugc.aweme.mate.feedcard.vm.MateObdFeedAddMateCardVM;
import com.ss.android.ugc.aweme.notice.api.LiveInnerPushManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;
import com.ss.android.ugc.aweme.playlet.feed.bottom.PlayletVideoViewHolder;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.resume.AppResumeCheckComponent;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FrameLabelBuildHelper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.LoadingView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class AFLambdaS353S0000000_1 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(501);
    public final int $t;

    public static AFLambdaS353S0000000_1 get$arr$(int i) {
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = (AFLambdaS353S0000000_1) arr$.get(i);
        if (aFLambdaS353S0000000_1 != null) {
            return aFLambdaS353S0000000_1;
        }
        arr$.compareAndSet(i, null, new AFLambdaS353S0000000_1(i));
        return (AFLambdaS353S0000000_1) arr$.get(i);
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
            case 154:
                return invoke$154(this, obj);
            case 155:
                return invoke$155(this, obj);
            case 156:
                return invoke$156(this, obj);
            case 157:
                return invoke$157(this, obj);
            case 158:
                return invoke$158(this, obj);
            case 159:
                return invoke$159(this, obj);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this, obj);
            case 161:
                return invoke$161(this, obj);
            case 162:
                return invoke$162(this, obj);
            case 163:
                return invoke$163(this, obj);
            case 164:
                return invoke$164(this, obj);
            case 165:
                return invoke$165(this, obj);
            case 166:
                return invoke$166(this, obj);
            case 167:
                return invoke$167(this, obj);
            case 168:
                return invoke$168(this, obj);
            case 169:
                return invoke$169(this, obj);
            case 170:
                return invoke$170(this, obj);
            case 171:
                return invoke$171(this, obj);
            case 172:
                return invoke$172(this, obj);
            case 173:
                return invoke$173(this, obj);
            case 174:
                return invoke$174(this, obj);
            case 175:
                return invoke$175(this, obj);
            case 176:
                return invoke$176(this, obj);
            case 177:
                return invoke$177(this, obj);
            case 178:
                return invoke$178(this, obj);
            case 179:
                return invoke$179(this, obj);
            case 180:
                return invoke$180(this, obj);
            case 181:
                return invoke$181(this, obj);
            case 182:
                return invoke$182(this, obj);
            case 183:
                return invoke$183(this, obj);
            case 184:
                return invoke$184(this, obj);
            case 185:
                return invoke$185(this, obj);
            case 186:
                return invoke$186(this, obj);
            case 187:
                return invoke$187(this, obj);
            case 188:
                return invoke$188(this, obj);
            case 189:
                return invoke$189(this, obj);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this, obj);
            case 191:
                return invoke$191(this, obj);
            case 192:
                return invoke$192(this, obj);
            case 193:
                return invoke$193(this, obj);
            case 194:
                return invoke$194(this, obj);
            case 195:
                return invoke$195(this, obj);
            case 196:
                return invoke$196(this, obj);
            case 197:
                return invoke$197(this, obj);
            case 198:
                return invoke$198(this, obj);
            case 199:
                return invoke$199(this, obj);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this, obj);
            case 201:
                return invoke$201(this, obj);
            case 202:
                return invoke$202(this, obj);
            case 203:
                return invoke$203(this, obj);
            case 204:
                return invoke$204(this, obj);
            case 205:
                return invoke$205(this, obj);
            case 206:
                return invoke$206(this, obj);
            case 207:
                return invoke$207(this, obj);
            case 208:
                return invoke$208(this, obj);
            case 209:
                return invoke$209(this, obj);
            case 210:
                return invoke$210(this, obj);
            case 211:
                return invoke$211(this, obj);
            case 212:
                return invoke$212(this, obj);
            case 213:
                return invoke$213(this, obj);
            case 214:
                return invoke$214(this, obj);
            case 215:
                return invoke$215(this, obj);
            case 216:
                return invoke$216(this, obj);
            case 217:
                return invoke$217(this, obj);
            case 218:
                return invoke$218(this, obj);
            case 219:
                return invoke$219(this, obj);
            case 220:
                return invoke$220(this, obj);
            case 221:
                return invoke$221(this, obj);
            case 222:
                return invoke$222(this, obj);
            case 223:
                return invoke$223(this, obj);
            case 224:
                return invoke$224(this, obj);
            case 225:
                return invoke$225(this, obj);
            case 226:
                return invoke$226(this, obj);
            case 227:
                return invoke$227(this, obj);
            case 228:
                return invoke$228(this, obj);
            case 229:
                return invoke$229(this, obj);
            case 230:
                return invoke$230(this, obj);
            case 231:
                return invoke$231(this, obj);
            case 232:
                return invoke$232(this, obj);
            case 233:
                return invoke$233(this, obj);
            case 234:
                return invoke$234(this, obj);
            case 235:
                return invoke$235(this, obj);
            case 236:
                return invoke$236(this, obj);
            case 237:
                return invoke$237(this, obj);
            case 238:
                return invoke$238(this, obj);
            case 239:
                return invoke$239(this, obj);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this, obj);
            case 241:
                return invoke$241(this, obj);
            case 242:
                return invoke$242(this, obj);
            case 243:
                return invoke$243(this, obj);
            case 244:
                return invoke$244(this, obj);
            case 245:
                return invoke$245(this, obj);
            case 246:
                return invoke$246(this, obj);
            case 247:
                return invoke$247(this, obj);
            case 248:
                return invoke$248(this, obj);
            case 249:
                return invoke$249(this, obj);
            case 250:
                return invoke$250(this, obj);
            case 251:
                return invoke$251(this, obj);
            case 252:
                return invoke$252(this, obj);
            case 253:
                return invoke$253(this, obj);
            case 254:
                return invoke$254(this, obj);
            case 255:
                return invoke$255(this, obj);
            case 256:
                return invoke$256(this, obj);
            case 257:
                return invoke$257(this, obj);
            case 258:
                return invoke$258(this, obj);
            case 259:
                return invoke$259(this, obj);
            case 260:
                return invoke$260(this, obj);
            case 261:
                return invoke$261(this, obj);
            case 262:
                return invoke$262(this, obj);
            case 263:
                return invoke$263(this, obj);
            case 264:
                return invoke$264(this, obj);
            case 265:
                return invoke$265(this, obj);
            case 266:
                return invoke$266(this, obj);
            case 267:
                return invoke$267(this, obj);
            case 268:
                return invoke$268(this, obj);
            case 269:
                return invoke$269(this, obj);
            case 270:
                return invoke$270(this, obj);
            case 271:
                return invoke$271(this, obj);
            case 272:
                return invoke$272(this, obj);
            case 273:
                return invoke$273(this, obj);
            case 274:
                return invoke$274(this, obj);
            case 275:
                return invoke$275(this, obj);
            case 276:
                return invoke$276(this, obj);
            case 277:
                return invoke$277(this, obj);
            case 278:
                return invoke$278(this, obj);
            case 279:
                return invoke$279(this, obj);
            case 280:
                return invoke$280(this, obj);
            case 281:
                return invoke$281(this, obj);
            case 282:
                return invoke$282(this, obj);
            case 283:
                return invoke$283(this, obj);
            case 284:
                return invoke$284(this, obj);
            case 285:
                return invoke$285(this, obj);
            case 286:
                return invoke$286(this, obj);
            case 287:
                return invoke$287(this, obj);
            case 288:
                return invoke$288(this, obj);
            case 289:
                return invoke$289(this, obj);
            case 290:
                return invoke$290(this, obj);
            case 291:
                return invoke$291(this, obj);
            case 292:
                return invoke$292(this, obj);
            case 293:
                return invoke$293(this, obj);
            case 294:
                return invoke$294(this, obj);
            case 295:
                return invoke$295(this, obj);
            case 296:
                return invoke$296(this, obj);
            case 297:
                return invoke$297(this, obj);
            case 298:
                return invoke$298(this, obj);
            case 299:
                return invoke$299(this, obj);
            case 300:
                return invoke$300(this, obj);
            case 301:
                return invoke$301(this, obj);
            case 302:
                return invoke$302(this, obj);
            case 303:
                return invoke$303(this, obj);
            case 304:
                return invoke$304(this, obj);
            case 305:
                return invoke$305(this, obj);
            case 306:
                return invoke$306(this, obj);
            case 307:
                return invoke$307(this, obj);
            case 308:
                return invoke$308(this, obj);
            case 309:
                return invoke$309(this, obj);
            case 310:
                return invoke$310(this, obj);
            case 311:
                return invoke$311(this, obj);
            case 312:
                return invoke$312(this, obj);
            case 313:
                return invoke$313(this, obj);
            case 314:
                return invoke$314(this, obj);
            case 315:
                return invoke$315(this, obj);
            case 316:
                return invoke$316(this, obj);
            case 317:
                return invoke$317(this, obj);
            case 318:
                return invoke$318(this, obj);
            case 319:
                return invoke$319(this, obj);
            case 320:
                return invoke$320(this, obj);
            case 321:
                return invoke$321(this, obj);
            case 322:
                return invoke$322(this, obj);
            case 323:
                return invoke$323(this, obj);
            case 324:
                return invoke$324(this, obj);
            case 325:
                return invoke$325(this, obj);
            case 326:
                return invoke$326(this, obj);
            case 327:
                return invoke$327(this, obj);
            case 328:
                return invoke$328(this, obj);
            case 329:
                return invoke$329(this, obj);
            case 330:
                return invoke$330(this, obj);
            case 331:
                return invoke$331(this, obj);
            case 332:
                return invoke$332(this, obj);
            case 333:
                return invoke$333(this, obj);
            case 334:
                return invoke$334(this, obj);
            case 335:
                return invoke$335(this, obj);
            case 336:
                return invoke$336(this, obj);
            case 337:
                return invoke$337(this, obj);
            case 338:
                return invoke$338(this, obj);
            case 339:
                return invoke$339(this, obj);
            case 340:
                return invoke$340(this, obj);
            case 341:
                return invoke$341(this, obj);
            case 342:
                return invoke$342(this, obj);
            case 343:
                return invoke$343(this, obj);
            case 344:
                return invoke$344(this, obj);
            case 345:
                return invoke$345(this, obj);
            case 346:
                return invoke$346(this, obj);
            case 347:
                return invoke$347(this, obj);
            case 348:
                return invoke$348(this, obj);
            case 349:
                return invoke$349(this, obj);
            case 350:
                return invoke$350(this, obj);
            case 351:
                return invoke$351(this, obj);
            case 352:
                return invoke$352(this, obj);
            case 353:
                return invoke$353(this, obj);
            case 354:
                return invoke$354(this, obj);
            case 355:
                return invoke$355(this, obj);
            case 356:
                return invoke$356(this, obj);
            case 357:
                return invoke$357(this, obj);
            case 358:
                return invoke$358(this, obj);
            case 359:
                return invoke$359(this, obj);
            case 360:
                return invoke$360(this, obj);
            case 361:
                return invoke$361(this, obj);
            case 362:
                return invoke$362(this, obj);
            case 363:
                return invoke$363(this, obj);
            case 364:
                return invoke$364(this, obj);
            case 365:
                return invoke$365(this, obj);
            case 366:
                return invoke$366(this, obj);
            case 367:
                return invoke$367(this, obj);
            case 368:
                return invoke$368(this, obj);
            case 369:
                return invoke$369(this, obj);
            case 370:
                return invoke$370(this, obj);
            case 371:
                return invoke$371(this, obj);
            case 372:
                return invoke$372(this, obj);
            case 373:
                return invoke$373(this, obj);
            case 374:
                return invoke$374(this, obj);
            case 375:
                return invoke$375(this, obj);
            case 376:
                return invoke$376(this, obj);
            case 377:
                return invoke$377(this, obj);
            case 378:
                return invoke$378(this, obj);
            case 379:
                return invoke$379(this, obj);
            case 380:
                return invoke$380(this, obj);
            case 381:
                return invoke$381(this, obj);
            case 382:
                return invoke$382(this, obj);
            case 383:
                return invoke$383(this, obj);
            case 384:
                return invoke$384(this, obj);
            case 385:
                return invoke$385(this, obj);
            case 386:
                return invoke$386(this, obj);
            case 387:
                return invoke$387(this, obj);
            case 388:
                return invoke$388(this, obj);
            case 389:
                return invoke$389(this, obj);
            case 390:
                return invoke$390(this, obj);
            case 391:
                return invoke$391(this, obj);
            case 392:
                return invoke$392(this, obj);
            case 393:
                return invoke$393(this, obj);
            case 394:
                return invoke$394(this, obj);
            case 395:
                return invoke$395(this, obj);
            case 396:
                return invoke$396(this, obj);
            case 397:
                return invoke$397(this, obj);
            case 398:
                return invoke$398(this, obj);
            case 399:
                return invoke$399(this, obj);
            case 400:
                return invoke$400(this, obj);
            case 401:
                return invoke$401(this, obj);
            case 402:
                return invoke$402(this, obj);
            case 403:
                return invoke$403(this, obj);
            case 404:
                return invoke$404(this, obj);
            case 405:
                return invoke$405(this, obj);
            case 406:
                return invoke$406(this, obj);
            case 407:
                return invoke$407(this, obj);
            case 408:
                return invoke$408(this, obj);
            case 409:
                return invoke$409(this, obj);
            case 410:
                return invoke$410(this, obj);
            case 411:
                return invoke$411(this, obj);
            case 412:
                return invoke$412(this, obj);
            case 413:
                return invoke$413(this, obj);
            case 414:
                return invoke$414(this, obj);
            case 415:
                return invoke$415(this, obj);
            case 416:
                return invoke$416(this, obj);
            case 417:
                return invoke$417(this, obj);
            case 418:
                return invoke$418(this, obj);
            case 419:
                return invoke$419(this, obj);
            case 420:
                return invoke$420(this, obj);
            case 421:
                return invoke$421(this, obj);
            case 422:
                return invoke$422(this, obj);
            case 423:
                return invoke$423(this, obj);
            case 424:
                return invoke$424(this, obj);
            case 425:
                return invoke$425(this, obj);
            case 426:
                return invoke$426(this, obj);
            case 427:
                return invoke$427(this, obj);
            case 428:
                return invoke$428(this, obj);
            case 429:
                return invoke$429(this, obj);
            case 430:
                return invoke$430(this, obj);
            case 431:
                return invoke$431(this, obj);
            case 432:
                return invoke$432(this, obj);
            case 433:
                return invoke$433(this, obj);
            case 434:
                return invoke$434(this, obj);
            case 435:
                return invoke$435(this, obj);
            case 436:
                return invoke$436(this, obj);
            case 437:
                return invoke$437(this, obj);
            case 438:
                return invoke$438(this, obj);
            case 439:
                return invoke$439(this, obj);
            case 440:
                return invoke$440(this, obj);
            case 441:
                return invoke$441(this, obj);
            case 442:
                return invoke$442(this, obj);
            case 443:
                return invoke$443(this, obj);
            case 444:
                return invoke$444(this, obj);
            case 445:
                return invoke$445(this, obj);
            case 446:
                return invoke$446(this, obj);
            case 447:
                return invoke$447(this, obj);
            case 448:
                return invoke$448(this, obj);
            case 449:
                return invoke$449(this, obj);
            case 450:
                return invoke$450(this, obj);
            case 451:
                return invoke$451(this, obj);
            case 452:
                return invoke$452(this, obj);
            case 453:
                return invoke$453(this, obj);
            case 454:
                return invoke$454(this, obj);
            case 455:
                return invoke$455(this, obj);
            case 456:
                return invoke$456(this, obj);
            case 457:
                return invoke$457(this, obj);
            case 458:
                return invoke$458(this, obj);
            case 459:
                return invoke$459(this, obj);
            case 460:
                return invoke$460(this, obj);
            case 461:
                return invoke$461(this, obj);
            case 462:
                return invoke$462(this, obj);
            case 463:
                return invoke$463(this, obj);
            case 464:
                return invoke$464(this, obj);
            case 465:
                return invoke$465(this, obj);
            case 466:
                return invoke$466(this, obj);
            case 467:
                return invoke$467(this, obj);
            case 468:
                return invoke$468(this, obj);
            case 469:
                return invoke$469(this, obj);
            case 470:
                return invoke$470(this, obj);
            case 471:
                return invoke$471(this, obj);
            case 472:
                return invoke$472(this, obj);
            case 473:
                return invoke$473(this, obj);
            case 474:
                return invoke$474(this, obj);
            case 475:
                return invoke$475(this, obj);
            case 476:
                return invoke$476(this, obj);
            case 477:
                return invoke$477(this, obj);
            case 478:
                return invoke$478(this, obj);
            case 479:
                return invoke$479(this, obj);
            case 480:
                return invoke$480(this, obj);
            case 481:
                return invoke$481(this, obj);
            case 482:
                return invoke$482(this, obj);
            case 483:
                return invoke$483(this, obj);
            case 484:
                return invoke$484(this, obj);
            case 485:
                return invoke$485(this, obj);
            case 486:
                return invoke$486(this, obj);
            case 487:
                return invoke$487(this, obj);
            case 488:
                return invoke$488(this, obj);
            case 489:
                return invoke$489(this, obj);
            case 490:
                return invoke$490(this, obj);
            case 491:
                return invoke$491(this, obj);
            case 492:
                return invoke$492(this, obj);
            case 493:
                return invoke$493(this, obj);
            case 494:
                return invoke$494(this, obj);
            case 495:
                return invoke$495(this, obj);
            case 496:
                return invoke$496(this, obj);
            case 497:
                return invoke$497(this, obj);
            case 498:
                return invoke$498(this, obj);
            case 499:
                return invoke$499(this, obj);
            case LivePhotoEditExperiments.DEFAULT /* 500 */:
                return invoke$500(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS353S0000000_1(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return ((IFeedPauseModeBizModuleFactory) obj).createModule();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        final View view = (View) obj;
        return new AnimatorListenerAdapter() { // from class: X.03ad
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view2 = view;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        final View view = (View) obj;
        return new AnimatorListenerAdapter() { // from class: X.03aY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view2 = view;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                View view2 = view;
                if (view2 != null) {
                    view2.setAlpha(0.0f);
                }
                View view3 = view;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$413(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$414(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$428(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$453(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$454(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$455(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$456(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$457(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$458(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$459(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$460(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$461(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$462(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Long.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MomentEmptyStatusViewHolder(it.LIZ, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z = true;
        if (((Number) obj).intValue() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return SearchAutoColumnBoundaryHelper.LIZ(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        if (((Number) obj).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new AntiAddictionViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ExplainReplayViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new VideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeedImageViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new InteractivePlayableVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PlayableVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ProductCardViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new VideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FrameLayout(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new OftenWatchInfoViewHolder(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new VideoErrorViewHolder(params.LIZ, params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C938703ew.LIZ(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -419430401;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -419430401;
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() & (-2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        if (((Number) obj).intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() & (-3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() & (-5));
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 8);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() & (-9));
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() | 16);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() & (-2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() & (-17));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((ArrayList) AutoGrantUidPermissionHelper.LIZ).remove((C03WT) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C918503bg it = (C918503bg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return Integer.valueOf(aweme.getAwemeType());
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03TP it = (C03TP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03TP it = (C03TP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03TP it = (C03TP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.LJIIIIZZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.LJIIIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Exception e = (Exception) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$306(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, ((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        if (((Number) obj).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        if (((Number) obj).intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new IMMsgFeedViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return String.valueOf(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme tryPreload = (Aweme) obj;
        Intrinsics.checkNotNullParameter(tryPreload, "$this$tryPreload");
        return Boolean.valueOf(C1660490tCe.LJIIJJI(tryPreload));
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        if (arrayList != null) {
            arrayList.clear();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Boolean.valueOf(StringExtKt.isNotNullOrEmpty((String) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -419430401;
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 12);
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PlayletVideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1467005hx(context) { // from class: X.04Gq
            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                ImageStopLossLanect.clearImage(this);
            }

            @Override // X.AbstractC1467005hx
            public Pair<Integer, Integer> getDefaultImageSize() {
                return new Pair<>(Integer.valueOf(DuxUnitExtensionKt.dp2px(28)), Integer.valueOf(DuxUnitExtensionKt.dp2px(28)));
            }

            @Override // X.AbstractC1467005hx
            public Pair<Integer, Integer> getImageSize() {
                int height;
                int width;
                if (GrouponCollectListLargeModeExp.LIZ()) {
                    TagDesc rawData = getRawData();
                    if (rawData != null && rawData.getWidth() > 0 && rawData.getHeight() > 0) {
                        height = rawData.getHeight();
                        width = rawData.getWidth();
                    } else {
                        height = 28;
                        width = 28;
                    }
                    return new Pair<>(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, width * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, height * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return super.getImageSize();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1467005hx, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.pa.tag12.LifeMallTopToolsPanelImageTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_panel_tagview_LifeMallTopToolsPanelImageTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$412(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$420(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uid = it.getUid();
        if (uid == null) {
            return "";
        }
        return uid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$427(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        if (((Number) obj).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getFirst();
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$438(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$439(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Disposable it = (Disposable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isDisposed());
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$442(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$443(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$444(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$445(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$446(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$447(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$448(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$449(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return 10;
    }

    public static /* bridge */ /* synthetic */ Object invoke$450(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$451(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$464(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new CoinPendantView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$465(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$467(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08332e);
    }

    public static /* bridge */ /* synthetic */ Object invoke$468(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08332a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$469(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f0833cc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$470(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f083327);
    }

    public static /* bridge */ /* synthetic */ Object invoke$471(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08331a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$472(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08331c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$473(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08327c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$474(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08331f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$475(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f083324);
    }

    public static /* bridge */ /* synthetic */ Object invoke$476(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08344c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$477(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f082682);
    }

    public static /* bridge */ /* synthetic */ Object invoke$478(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08337f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$479(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f0805ce);
    }

    public static /* bridge */ /* synthetic */ Object invoke$481(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08318b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$483(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08268c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$484(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f0826a2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$485(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f083312);
    }

    public static /* bridge */ /* synthetic */ Object invoke$486(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08328d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$488(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f08332d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$489(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return Integer.valueOf(R.drawable.__res_0x7f083309);
    }

    public static /* bridge */ /* synthetic */ Object invoke$491(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        GlobalAcViewModelImpl.LJIIJJI().LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$498(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZIZ(parent, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return String.valueOf(((Number) obj).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof AccountKeyboardBarrierComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isLive());
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Boolean.valueOf(!C21629519e6.LJIILLIIL((Aweme) obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return -419430401;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String aid;
        Aweme aweme = (Aweme) obj;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return 5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ((Number) obj).intValue();
        return 5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MateMultiUserPagerView(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User it = (User) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Disposable it = (Disposable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isDisposed());
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1467005hx(context) { // from class: X.04GX
            @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                ImageStopLossLanect.clearImage(this);
            }

            @Override // X.AbstractC1467005hx
            public Pair<Integer, Integer> getDefaultImageSize() {
                return new Pair<>(Integer.valueOf(DuxUnitExtensionKt.dp2px(10)), Integer.valueOf(DuxUnitExtensionKt.dp2px(10)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1467005hx, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.v.NearbyC2FeedFooterTagImageView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_view_NearbyC2FeedFooterTagImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new NearbyLifeServiceVideoCardViewHolder(params);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof JSONObject);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsController onUcColorRingDataNotReady fail error = ");
        sb.append((Throwable) obj);
        ALog.i("CloseFriendsController", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentMemoryCacheHelper observeUcChange fail as ");
        sb.append((Throwable) obj);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d100d);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CrashlyticsWrapper.log("Moment_TypeConfig", "use close photos view holder");
        return new CloseFriendsMomentPhotosViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d1021);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d2626);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d2626);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d2626);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d100d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!StringUtils.isEmpty(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh comment Mention2GroupModule queryWithCallback cancel ");
        sb.append((Throwable) obj);
        C1053070dOw.LIZIZ(StringBuilderCache.release(sb)).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        CommentLoggerBuilder commentLoggerBuilderLIZ = C1053070dOw.LIZ(message);
        commentLoggerBuilderLIZ.LJ("CommentWatermarkSwitchComponent", "switchCommentWatermark");
        commentLoggerBuilderLIZ.LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String string;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        return Boolean.valueOf(C1027390cjW.LIZ(string));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIILL = true;
        IFeedViewHolder horizonPhotosViewHolder = C1349370l6q.LIZ().getHorizonPhotosViewHolder(it);
        Intrinsics.checkNotNull(horizonPhotosViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return (VideoViewHolder) horizonPhotosViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        if (((Number) obj).longValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String uid;
        Face2FaceUser it = (Face2FaceUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        User user = it.user;
        if (user != null && (uid = user.getUid()) != null) {
            return uid;
        }
        return "null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String uid;
        Face2FaceUser it = (Face2FaceUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        User user = it.user;
        if (user != null && (uid = user.getUid()) != null) {
            return uid;
        }
        return "null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String uid;
        Face2FaceUser it = (Face2FaceUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        User user = it.user;
        if (user != null && (uid = user.getUid()) != null) {
            return uid;
        }
        return "null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maintainFavorites, remove action failed: ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log(6, "FavoritesApiWrapper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 7000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedViewHolder horizonPhotosViewHolder = C1349370l6q.LIZ().getHorizonPhotosViewHolder(it);
        Intrinsics.checkNotNull(horizonPhotosViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return horizonPhotosViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC8241033s normalHorizonSlidesViewHolder = PhotosService.LIZIZ.LJJJ().getNormalHorizonSlidesViewHolder(it);
        Intrinsics.checkNotNull(normalHorizonSlidesViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return (BaseFeedViewHolder) normalHorizonSlidesViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IFeedViewHolder horizonFamiliarViewHolder = C1349370l6q.LIZ().getHorizonFamiliarViewHolder(it);
        Intrinsics.checkNotNull(horizonFamiliarViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return horizonFamiliarViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d088e, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "run(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolder videoViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC8241033s interfaceC8241033sLJI = PhotosService.LIZIZ.LJI(it);
        if (!(interfaceC8241033sLJI instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) interfaceC8241033sLJI) == null) {
            return new VideoViewHolder(it);
        }
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 115) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d09df, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FormatFeedVideoViewHolder formatFeedVideoViewHolderLIZJ = C1349370l6q.LIZ().LIZJ(it);
        Intrinsics.checkNotNullExpressionValue(formatFeedVideoViewHolderLIZJ, "createFormatFeedVideoViewHolder(...)");
        return formatFeedVideoViewHolderLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 113) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(CommercializeGlueService.LJJIFFI().LJIJ(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d088e, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C1653670t1e.LIZ(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 5100) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        MentionFeedEmptyViewHolder mentionFeedEmptyViewHolderLJIILIIL = C1349370l6q.LIZ().LJIILIIL(params.LIZ);
        Intrinsics.checkNotNullExpressionValue(mentionFeedEmptyViewHolderLJIILIIL, "createMentionFeedEmptyViewHolder(...)");
        return mentionFeedEmptyViewHolderLJIILIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 5000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d0b34, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "run(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(C2032007qt.LIZ(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put("show_time", System.currentTimeMillis());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setBasePriceTextSize(DimensUtilKt.getDpFloat(12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 112) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 4008) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewLJIIIIZZ = C1349370l6q.LIZ().LJIIIIZZ(it.LIZJ, it.LIZ);
        Intrinsics.checkNotNullExpressionValue(viewLJIIIIZZ, "run(...)");
        return viewLJIIIIZZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        FeedStickerCardViewHolder feedStickerCardViewHolderLJIIIZ = C1349370l6q.LIZ().LJIIIZ(params);
        Intrinsics.checkNotNullExpressionValue(feedStickerCardViewHolderLJIIIZ, "createRecommendStickerCardViewHolder(...)");
        return feedStickerCardViewHolderLJIIIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 4000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedRecommendSingleUserPagerView feedRecommendSingleUserPagerViewLIZIZ = C1349370l6q.LIZ().LIZIZ(it.LIZIZ, it.LIZLLL);
        Intrinsics.checkNotNullExpressionValue(feedRecommendSingleUserPagerViewLIZIZ, "run(...)");
        return feedRecommendSingleUserPagerViewLIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        FeedCardPagerHolder feedCardPagerHolderLJII = C1349370l6q.LIZ().LJII(params);
        Intrinsics.checkNotNullExpressionValue(feedCardPagerHolderLJII, "createRecommendUserCardViewHolder(...)");
        return feedCardPagerHolderLJII;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(CommercializeGlueService.LJJIFFI().LJIILL(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == -1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(it.LIZIZ, R.layout.__res_0x7f0d08be);
        Intrinsics.checkNotNullExpressionValue(view, "run(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d1ddc, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "run(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d220e, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d2284, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "run(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d3b98, it.LIZ, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams setMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(setMarginLayoutParams, "$this$setMarginLayoutParams");
        setMarginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Paint applyPaintParams = (Paint) obj;
        Intrinsics.checkNotNullParameter(applyPaintParams, "$this$applyPaintParams");
        applyPaintParams.setTextSize(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams setMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(setMarginLayoutParams, "$this$setMarginLayoutParams");
        setMarginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams setMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(setMarginLayoutParams, "$this$setMarginLayoutParams");
        setMarginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d096a, it.LIZ, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        float retentionScore;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ExtraInfoModel extraInfoModel = it.getExtraInfoModel();
        if (extraInfoModel != null) {
            retentionScore = extraInfoModel.getRetentionScore();
        } else {
            retentionScore = -1.0f;
        }
        return Float.valueOf(retentionScore);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) it.getOtherParam("has_read_content");
        boolean z = true;
        if (num != null && num.intValue() == 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((Set) RestoreChooseFirstFeedConfig.LIZJ.getValue()).contains(Integer.valueOf(it.getAwemeType())));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$253(kotlin.jvm.internal.AFLambdaS353S0000000_1 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedFilterChargeContent.LIZ()
            if (r0 <= 0) goto L1a
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            r1 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r0.LJ(r2)
            if (r0 != 0) goto L1b
        L1a:
            r1 = 1
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$253(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03TP it = (C03TP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ().isEmpty()) {
            return null;
        }
        return new JSONObject(it.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C03WY it = (C03WY) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<Object, Object> mapLIZIZ = it.LIZIZ();
        if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
            return new JSONObject(it.LIZIZ());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FragmentActivity it = (FragmentActivity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isDestroyed());
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        return Boolean.valueOf(RecommendFeedFilterHelper.LIZ.LIZJ(it, "feed_response"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$275(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d11d7, it.LIZ, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$276(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateMarginLayoutParams, "$this$updateMarginLayoutParams");
        updateMarginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$277(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateMarginLayoutParams, "$this$updateMarginLayoutParams");
        updateMarginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FragmentActivity it = (FragmentActivity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isFinishing());
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(ViewExtentionKt.getResToColor(R.color.ConstTextInverse));
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolder videoViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC8241033s interfaceC8241033sLJII = PhotosService.LIZIZ.LJII(it);
        if (!(interfaceC8241033sLJII instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) interfaceC8241033sLJII) == null) {
            return new VideoViewHolder(it);
        }
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        BaseFeedViewHolder baseFeedViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC8241033s feedShareSlidesPhotosViewHolder = PhotosService.LIZIZ.LJJJ().getFeedShareSlidesPhotosViewHolder(it);
        if ((feedShareSlidesPhotosViewHolder instanceof VideoViewHolder) && (baseFeedViewHolder = (BaseFeedViewHolder) feedShareSlidesPhotosViewHolder) != null) {
            return baseFeedViewHolder;
        }
        return new VideoViewHolder(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolder videoViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC8241033s feedShareStoryPhotosViewHolder = FamiliarFeedService.INSTANCE.getFeedShareStoryPhotosViewHolder(it);
        if (!(feedShareStoryPhotosViewHolder instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) feedShareStoryPhotosViewHolder) == null) {
            return new VideoViewHolder(it);
        }
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams it = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams typeParam = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(typeParam, "typeParam");
        return Boolean.valueOf(C1093580eSH.LIZIZ.LIZIZ().LIZLLL(typeParam.LIZ, typeParam.getEventType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        VideoViewHolder videoViewHolder = new VideoViewHolder(it, 0, new ArrayList(), new C1653400t1D());
        videoViewHolder.LJJIIZI(new C1390250mAm());
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryCheckApprenticeHelpAndShow failed, e=");
        sb.append((Throwable) obj);
        ALog.e("FriendVideoShareVM", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Iterator<Function1<Boolean, Unit>> it = RelationChange.b.iterator();
        while (it.hasNext()) {
            it.next().invoke(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams it = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            NoticeManager.LIZJ().pullUnReadNotifyCountByAppResume();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(it, new LinearLayout.LayoutParams(UnitUtils.dp2px(176.0d), -2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$303(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            PerfServiceImpl.LIZ().getDexImageManager().clearDirtyData();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$304(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        InterfaceC1021410cZs it = (InterfaceC1021410cZs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMsgReachClientFactory.Companion companion = IMsgReachClientFactory.Companion.LIZ;
        return Boolean.valueOf(IMsgReachClientFactory.Companion.LIZJ(it));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$307(kotlin.jvm.internal.AFLambdaS353S0000000_1 r0, java.lang.Object r1) {
        /*
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L10
            int r0 = r1.intValue()
            r1 = 1
            if (r0 != r1) goto L10
        Lb:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L10:
            r1 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$307(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$308(kotlin.jvm.internal.AFLambdaS353S0000000_1 r0, java.lang.Object r1) {
        /*
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L10
            int r0 = r1.intValue()
            r1 = 1
            if (r0 != r1) goto L10
        Lb:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L10:
            r1 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$308(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams it = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!((Collection) it.getValue()).isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cc8, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
        return (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSkylightPreloader generateComponents fail, error ");
        sb.append((Throwable) obj);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 6000) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d088c, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh ttt pet2 隐藏挂件 faile ");
        sb.append((Throwable) obj);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.LayoutParams it = (ViewGroup.LayoutParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LinearLayout.LayoutParams) {
            ((ViewGroup.MarginLayoutParams) it).setMarginEnd(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final Context context = it.LIZIZ;
        final String str = it.LIZLLL;
        return new AbsFeedCardPagerView(context, str) { // from class: X.10mc

            /* renamed from: m, reason: collision with root package name */
            public final MateObdFeedAddMateCardView f3952m;
            public final String n;

            @Override // X.InterfaceC1675930tbY
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC19352610gj
            public final void LIZJ() {
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1675930tbY
            public final void W0(int i) {
            }

            @Override // X.InterfaceC1675930tbY
            public final void X0() {
            }

            @Override // X.InterfaceC1675930tbY
            public final void Y0() {
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
            public int getAwemeType() {
                return 4022;
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
            public double getCustomSwipeGuideLayoutBottomMargin() {
                return 12.0d;
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
            public String getDefaultBgUrl() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
            public int getViewHolderType() {
                return 53;
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
            public MateObdFeedAddMateCardView getMCardView() {
                return this.f3952m;
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View, X.InterfaceC1675930tbY
            public String getTag() {
                return this.n;
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
            public final void unBind() {
                super.unBind();
                EventBusWrapper.unregister(MateObdFeedAddMateCardManager.LIZ);
                MateObdFeedAddMateCardManager.LIZIZ("unbind mate!");
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView
            public final void LJFF(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C19389610mh.LIZ(msg);
            }

            @Override // X.InterfaceC1675930tbY
            public final void Z0(Boolean bool) {
                final String aid;
                MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                Aweme mAweme = getMAweme();
                if (mAweme != null) {
                    aid = mAweme.getAid();
                } else {
                    aid = null;
                }
                MateObdFeedAddMateCardManager.LIZ().setValue(new AbstractC19389910mk(aid) { // from class: X.10mj
                    public final String LIZ;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        return (obj2 instanceof C19389810mj) && Intrinsics.areEqual(this.LIZ, ((C19389810mj) obj2).LIZ);
                    }

                    public final int hashCode() {
                        String str2 = this.LIZ;
                        if (str2 == null) {
                            return 0;
                        }
                        return str2.hashCode();
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MateObdCardSkip(aid=");
                        sb.append(this.LIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = aid;
                    }
                });
                EventBusWrapper.unregister(mateObdFeedAddMateCardManager);
                MateObdFeedAddMateCardManager.LIZIZ("Add mate card skip!");
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.fee73.ui.MateObdFeedAddMateCardPagerView", "com_ss_android_ugc_aweme_mate_feedcard_ui_MateObdFeedAddMateCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
            public final void onViewHolderSelected(int i) {
                super.onViewHolderSelected(i);
                MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                MateObdFeedAddMateCardManager.LIZ().setValue(C19390210mn.LIZ);
                EventBusWrapper.register(mateObdFeedAddMateCardManager);
                MateObdFeedAddMateCardManager.LIZIZ("Add mate card show!");
                String enterFrom = getMEventType();
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("obd_bigcard_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.feedcard.mob.FeedMateObdCardUtils", "com.ss.android.ugc.aweme.mate.feedcard.mob.FeedMateObdCardUtils", "onCardShow", "(Ljava/lang/String;)V", "0");
            }

            @Override // com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView, X.InterfaceC1675930tbY
            public final void bind(Aweme aweme) {
                View viewInflate;
                this.h = aweme;
                EventBusWrapper.register(MateObdFeedAddMateCardManager.LIZ);
                MateObdFeedAddMateCardManager.LIZIZ("bind mate!");
                if (aweme == null || aweme.getAuthor() == null) {
                    ArrayList arrayList = (ArrayList) ((MateObdFeedAddMateCardVM) MateObdFeedAddMateCardManager.LIZIZ.getValue()).c;
                    if (arrayList.isEmpty()) {
                        EnsureManager.ensureNotReachHere("obd_card_bind_empty");
                    }
                    MateObdFeedAddMateCardView mCardView = getMCardView();
                    mCardView.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(mCardView.l);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bind ");
                    sb.append(arrayList.size());
                    sb.append(" users");
                    RelationLog.i("MateObdFeedAddMateCardView", StringBuilderCache.release(sb));
                    int size = arrayList.size();
                    if (size != 0 && size != 1) {
                        if (size != 2) {
                            ViewGroup avatarContainer = mCardView.l;
                            Intrinsics.checkNotNullExpressionValue(avatarContainer, "avatarContainer");
                            viewInflate = LayoutInflater.from(mCardView.getContext()).inflate(R.layout.__res_0x7f0d133a, avatarContainer);
                            HollowAvatarBorderView hollowAvatarBorderView = (HollowAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.be7);
                            float fLIZIZ = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(Double.valueOf(97.5d));
                            float fLIZIZ2 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(37);
                            float fLIZIZ3 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(53);
                            hollowAvatarBorderView.c = fLIZIZ;
                            hollowAvatarBorderView.d = fLIZIZ2;
                            hollowAvatarBorderView.e = fLIZIZ3;
                            hollowAvatarBorderView.f = true;
                            SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bde);
                            HollowAvatarBorderView hollowAvatarBorderView2 = (HollowAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bfy);
                            float fLIZIZ4 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(37);
                            float fLIZIZ5 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(53);
                            hollowAvatarBorderView2.c = -com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(23);
                            hollowAvatarBorderView2.d = fLIZIZ4;
                            hollowAvatarBorderView2.e = fLIZIZ5;
                            hollowAvatarBorderView2.f = true;
                            Intrinsics.checkNotNull(hollowAvatarBorderView);
                            MateObdFeedAddMateCardView.LJIJ(hollowAvatarBorderView, (User) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1), com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(74));
                            Intrinsics.checkNotNull(smartAvatarBorderView);
                            MateObdFeedAddMateCardView.LJIJ(smartAvatarBorderView, (User) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList), com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(106));
                            Intrinsics.checkNotNull(hollowAvatarBorderView2);
                            MateObdFeedAddMateCardView.LJIJ(hollowAvatarBorderView2, (User) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2), com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(74));
                            Intrinsics.checkNotNull(viewInflate);
                        } else {
                            ViewGroup avatarContainer2 = mCardView.l;
                            Intrinsics.checkNotNullExpressionValue(avatarContainer2, "avatarContainer");
                            viewInflate = LayoutInflater.from(mCardView.getContext()).inflate(R.layout.__res_0x7f0d1339, avatarContainer2);
                            UIUtils.updateLayoutMargin(viewInflate, com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(-8), -3, -3, -3);
                            SmartAvatarBorderView smartAvatarBorderView2 = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.be7);
                            HollowAvatarBorderView hollowAvatarBorderView3 = (HollowAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bfy);
                            float fLIZIZ6 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(Double.valueOf(-25.5d));
                            float fLIZIZ7 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(44);
                            float fLIZIZ8 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(44);
                            hollowAvatarBorderView3.c = fLIZIZ6;
                            hollowAvatarBorderView3.d = fLIZIZ7;
                            hollowAvatarBorderView3.e = fLIZIZ8;
                            hollowAvatarBorderView3.f = true;
                            Intrinsics.checkNotNull(smartAvatarBorderView2);
                            MateObdFeedAddMateCardView.LJIJ(smartAvatarBorderView2, (User) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList), com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(88));
                            Intrinsics.checkNotNull(hollowAvatarBorderView3);
                            MateObdFeedAddMateCardView.LJIJ(hollowAvatarBorderView3, (User) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1), com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(88));
                            Intrinsics.checkNotNull(viewInflate);
                        }
                    } else {
                        ViewGroup avatarContainer3 = mCardView.l;
                        Intrinsics.checkNotNullExpressionValue(avatarContainer3, "avatarContainer");
                        viewInflate = LayoutInflater.from(mCardView.getContext()).inflate(R.layout.__res_0x7f0d1338, avatarContainer3);
                        UIUtils.updateLayoutMargin(viewInflate, com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(-20), -3, -3, -3);
                        SmartAvatarBorderView smartAvatarBorderView3 = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar);
                        Intrinsics.checkNotNull(smartAvatarBorderView3);
                        MateObdFeedAddMateCardView.LJIJ(smartAvatarBorderView3, (User) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList), com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZIZ(106));
                        Intrinsics.checkNotNull(viewInflate);
                    }
                    if (StringExtKt.isNotNullOrEmpty(MateObdFeedCardSettings.LIZ().LIZJ())) {
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lkr);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) MateObdFeedCardSettings.LIZ().LIZJ());
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    if (mCardView.getMUIParam() == null) {
                        mCardView.LJII();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                int measuredHeight;
                String strLJFF;
                Activity activity;
                View viewFindViewById;
                View viewFindViewById2;
                super(context, str);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(str, "eventType");
                LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d133c, this);
                MateObdFeedAddMateCardView mateObdFeedAddMateCardView = new MateObdFeedAddMateCardView(context, this);
                mateObdFeedAddMateCardView.setId(R.id.jmi);
                SceneContextHookUtil.setViewInvokePoint(mateObdFeedAddMateCardView, "com.ss.android.ugc.aweme.mate.feedcard.ui.MateObdFeedAddMateCardPagerView.<init>()");
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content)).addView(mateObdFeedAddMateCardView, new FrameLayout.LayoutParams(-1, -1));
                boolean z = context instanceof Activity;
                Activity activity2 = z ? (Activity) context : null;
                if (activity2 != null && (viewFindViewById2 = activity2.findViewById(R.id._2au_res_0x7f0ab82b)) != null) {
                    measuredHeight = viewFindViewById2.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                IMExtKt.setHeight(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vi_res_0x7f0aaed9), (!z || (activity = (Activity) context) == null || (viewFindViewById = activity.findViewById(R.id._00y_res_0x7f0aafb6)) == null || viewFindViewById.getMeasuredHeight() == 0) ? measuredHeight + StatusBarUtils.getStatusBarHeight(context) : measuredHeight);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jmi);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.f3952m = (MateObdFeedAddMateCardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.n = "MateObdFeedAddMateCardPagerView";
                super.LJ();
                MateObdFeedAddMateCardView mCardView = getMCardView();
                InterfaceC19389510mg interfaceC19389510mg = new InterfaceC19389510mg() { // from class: X.10md
                    @Override // X.InterfaceC19389510mg
                    public final void LIZ() {
                        MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                        MateObdFeedAddMateCardManager.LIZ().setValue(C19390110mm.LIZ);
                        MateObdFeedAddMateCardManager.LIZIZ("Add mate card pass!");
                        C827030WPq.LIZ(getMEventType(), FreeSpaceBox.TYPE);
                    }

                    @Override // X.InterfaceC19389510mg
                    public final void onClickClose() {
                        MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                        MateObdFeedAddMateCardManager.LIZ().setValue(C19390110mm.LIZ);
                        MateObdFeedAddMateCardManager.LIZIZ("Add mate card pass!");
                        C827030WPq.LIZ(getMEventType(), "close");
                    }

                    @Override // X.InterfaceC19389510mg
                    public final void LIZIZ() {
                        MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                        MateObdFeedAddMateCardManager.LIZ().setValue(C19390010ml.LIZ);
                        MateObdFeedAddMateCardManager.LIZIZ("Add mate!");
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//mate_obd");
                        smartRouteBuildRoute.withParam("enter_from", getMEventType());
                        smartRouteBuildRoute.withParam("key_force_bottom_to_top_enter_anim", true);
                        smartRouteBuildRoute.withParam("key_mate_obd_scene", 7);
                        smartRouteBuildRoute.open();
                        C827030WPq.LIZ(getMEventType(), "add_friend");
                    }
                };
                mCardView.getClass();
                mCardView.f11180m = interfaceC19389510mg;
                mCardView.LJIIIZ();
                String strLJII = MateObdFeedCardSettings.LIZ().LJII();
                if (strLJII != null) {
                    mCardView.h.setText(strLJII);
                }
                String strLJI = MateObdFeedCardSettings.LIZ().LJI();
                if (strLJI != null) {
                    mCardView.i.setText(strLJI);
                }
                String strLIZ = MateObdFeedCardSettings.LIZ().LIZ();
                if (strLIZ != null) {
                    mCardView.k.setText(strLIZ);
                }
                String strLIZIZ = MateObdFeedCardSettings.LIZ().LIZIZ();
                if (strLIZIZ != null) {
                    mCardView.j.setText(strLIZIZ);
                }
                mCardView.LJIIZILJ();
                FeedSwipeGuideView feedSwipeGuideView = (FeedSwipeGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlw);
                feedSwipeGuideView.LIZ();
                if (StringExtKt.isNotNullOrEmpty(MateObdFeedCardSettings.LIZ().LJFF()) && (strLJFF = MateObdFeedCardSettings.LIZ().LJFF()) != null) {
                    feedSwipeGuideView.setText(strLJFF);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIJJI.LJ = false;
        IFeedViewHolder horizonPhotosViewHolder = C1349370l6q.LIZ().getHorizonPhotosViewHolder(it);
        Intrinsics.checkNotNull(horizonPhotosViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return (VideoViewHolder) horizonPhotosViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d2474, it.LIZ, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        Aweme tryPreload = (Aweme) obj;
        Intrinsics.checkNotNullParameter(tryPreload, "$this$tryPreload");
        if (C21629519e6.LJJJIL(tryPreload) && !C1660490tCe.LJIIJJI(tryPreload)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 57, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d265c, it.LIZ, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeAweme error: ");
        sb.append((Throwable) obj);
        ALog.e("PlayletCenterHighDiggUtils", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User user = (User) obj;
        boolean z = false;
        if (user != null && user.getFollowStatus() == 2) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        User user = (User) obj;
        boolean z = false;
        if (user != null && user.getFollowStatus() == 2) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IItemClickInterceptor it = (IItemClickInterceptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String simpleName = it.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        InterfaceC10822044z interfaceC10822044z;
        KeyEvent.Callback it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof InterfaceC10822044z) && (interfaceC10822044z = (InterfaceC10822044z) it) != null) {
            interfaceC10822044z.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        InterfaceC10822044z interfaceC10822044z;
        KeyEvent.Callback it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof InterfaceC10822044z) && (interfaceC10822044z = (InterfaceC10822044z) it) != null) {
            interfaceC10822044z.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                i = 30;
            } else {
                i = 20;
            }
        } else {
            i = 10;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report campus card guide dialog shown request failed: ");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log(6, "CampusGuideDialogHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchPrivacySearchState: fail\n");
        sb.append((Throwable) obj);
        CrashlyticsWrapper.log("PrivacySearchManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateMarginLayoutParams, "$this$updateMarginLayoutParams");
        updateMarginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateMarginLayoutParams, "$this$updateMarginLayoutParams");
        updateMarginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        if (((Boolean) obj).booleanValue()) {
            i = 600;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        View itemView = (View) obj;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ad1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setDuration(800L);
        setText.setInterpolator(PathInterpolatorCompat.create(0.6f, 0.0f, 0.4f, 1.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pendant click err, t=");
        sb.append((Throwable) obj);
        ALog.e("PendantClickPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("back click err, t=");
        sb.append((Throwable) obj);
        ALog.e("BackPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(ViewExtentionKt.getResToColor(R.color.__res_0x7f060095));
    }

    public static /* bridge */ /* synthetic */ Object invoke$407(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(ViewExtentionKt.getResToColor(R.color.__res_0x7f060095));
    }

    public static /* bridge */ /* synthetic */ Object invoke$410(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$411(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        long j;
        if (((Boolean) obj).booleanValue()) {
            j = 60000;
        } else {
            j = 15000;
        }
        return Long.valueOf(j);
    }

    public static /* bridge */ /* synthetic */ Object invoke$416(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et params = (C938403et) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(params.LIZJ, R.layout.__res_0x7f0d1589, params.LIZ, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$417(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        if (((Number) obj).intValue() == 0) {
            i = 10;
        } else {
            i = 20;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$418(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        if (((Number) obj).intValue() == 0) {
            i = 10;
        } else {
            i = 20;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZIZ(parent, AFLambdaS414S0000000_1.get$arr$(111));
    }

    public static /* bridge */ /* synthetic */ Object invoke$426(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$429(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getWidgetGuideData error: ");
        sb.append(((Throwable) obj).getMessage());
        campaignLogger.e("WidgetIncentiveTaskServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$432(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$440(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        if (((Boolean) obj).booleanValue() && FrameLabelBuildHelper.LIZ) {
            FrameLabelBuildHelper.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$441(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        View itemView = (View) obj;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2y8_res_0x7f0abc03);
    }

    public static /* bridge */ /* synthetic */ Object invoke$463(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie preDownLoad, res=");
        sb.append(zBooleanValue);
        campaignLogger.i("BigAwardViewUtils", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 6002) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$480(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        if (((Number) obj).intValue() == 1) {
            i = R.drawable.__res_0x7f08278f;
        } else {
            i = R.drawable.__res_0x7f082790;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$482(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        if (((Number) obj).intValue() == 1) {
            i = R.drawable.__res_0x7f083269;
        } else {
            i = R.drawable.__res_0x7f08326a;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$487(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int i;
        if (((Number) obj).intValue() == 2) {
            i = R.drawable.__res_0x7f083314;
        } else {
            i = R.drawable.__res_0x7f083316;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d088d, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$490(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Effect effect = (Effect) obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        return Boolean.valueOf(Intrinsics.areEqual(effect.getEffectId(), "1063068"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$493(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isEmpty());
    }

    public static /* bridge */ /* synthetic */ Object invoke$494(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZIZ(parent, AFLambdaS414S0000000_1.get$arr$(117));
    }

    public static /* bridge */ /* synthetic */ Object invoke$495(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZIZ(parent, AFLambdaS414S0000000_1.get$arr$(118));
    }

    public static /* bridge */ /* synthetic */ Object invoke$496(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZIZ(parent, AFLambdaS414S0000000_1.get$arr$(119));
    }

    public static /* bridge */ /* synthetic */ Object invoke$497(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return AnonymousClass0436.LIZIZ(parent, AFLambdaS414S0000000_1.get$arr$(120));
    }

    public static /* bridge */ /* synthetic */ Object invoke$499(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new LoadingView(context, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static /* bridge */ /* synthetic */ Object invoke$500(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        return String.valueOf(MathKt__MathJVMKt.roundToInt(((Number) obj).intValue() / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density));
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(5 - it.longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d0fe9, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LJIIJJI.LJ = true;
        return new AggregatedItemSlidesViewHolder(params, new C1653740t1l());
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d0fe9, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LJIIJJI.LJ = false;
        return new AggregatedItemSlidesViewHolder(params, new C1653740t1l());
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(it.LIZJ, R.layout.__res_0x7f0d0fe9, it.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t1k] */
    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams params = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        return new AggregatedItemVideoViewHolder(params, new DefaultFeedPlayerAbilityProvider() { // from class: X.0t1k
            public boolean LJIIJ;

            @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
            public final void LJIJJ() {
                Fragment fragment;
                super.LJIJJ();
                VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
                if (videoViewHolderProducerParams != null && (fragment = videoViewHolderProducerParams.LJ) != null) {
                    QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
                    qGroupPresenter2.add(new C1656410t64(fragment));
                    qGroupPresenter2.add(new C1654860t3Z(fragment));
                    this.LJII = qGroupPresenter2;
                }
            }

            @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
            public final void LJIIL(int i) {
                this.LJIIJ = false;
                super.LJIIL(i);
            }

            @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
            public final boolean LJIILL(Aweme aweme) {
                if (C1282270jMc.LIZ(aweme) && this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
            public final void LJIIIIZZ(String eventType, Aweme aweme, int i) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LJIIJ = true;
                super.LJIIIIZZ(eventType, aweme, i);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIJJI.LJ = true;
        IFeedViewHolder horizonPhotosViewHolder = C1349370l6q.LIZ().getHorizonPhotosViewHolder(it);
        Intrinsics.checkNotNull(horizonPhotosViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return horizonPhotosViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LJIIJJI.LJ = false;
        IFeedViewHolder horizonPhotosViewHolder = C1349370l6q.LIZ().getHorizonPhotosViewHolder(it);
        Intrinsics.checkNotNull(horizonPhotosViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
        return (VideoViewHolder) horizonPhotosViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new MateSingleUserPagerView(it.LIZIZ, it.LIZLLL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(it);
            return StringBuilderCache.release(sb);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et inflaterParams = (C938403et) obj;
        Intrinsics.checkNotNullParameter(inflaterParams, "inflaterParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflaterParams.LIZJ, R.layout.__res_0x7f0d26a5, inflaterParams.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et inflaterParams = (C938403et) obj;
        Intrinsics.checkNotNullParameter(inflaterParams, "inflaterParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflaterParams.LIZJ, R.layout.__res_0x7f0d26a5, inflaterParams.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et inflaterParams = (C938403et) obj;
        Intrinsics.checkNotNullParameter(inflaterParams, "inflaterParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflaterParams.LIZJ, R.layout.__res_0x7f0d26a5, inflaterParams.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) throws Throwable {
        C938403et inflaterParams = (C938403et) obj;
        Intrinsics.checkNotNullParameter(inflaterParams, "inflaterParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflaterParams.LIZJ, R.layout.__res_0x7f0d26a5, inflaterParams.LIZ, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentCacheManager AwemeDbCacheQuery.queryAll() error as ");
        sb.append(((Throwable) obj).getMessage());
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentCacheManager loadFullUcTable, doError as ");
        sb.append(((Throwable) obj).getMessage());
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentCacheManager observeDataChange error as ");
        sb.append((Throwable) obj);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentMemoryCacheHelper observeDbDataChange fail as ");
        sb.append((Throwable) obj);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UcMomentMemoryCacheHelper observeUcChange fail as ");
        sb.append((Throwable) obj);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        IBaseListFragmentComponentFactory factory = (IBaseListFragmentComponentFactory) obj;
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (!(factory instanceof BaseMomentComponentFactory) && !Intrinsics.areEqual(factory.getId(), "flipper_feed_factory") && !Intrinsics.areEqual(factory.getId(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.story.FeedStoryComponentFactory")) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        FeedImageViewHolder feedImageViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC8236033n) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(it);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof FeedImageViewHolder) || (feedImageViewHolder = (FeedImageViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new FeedImageViewHolder(it);
        }
        return feedImageViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        VideoViewHolder videoViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC8237033o) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(it);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new VideoViewHolder(it);
        }
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C21629519e6.LJIL(it.LIZ) && !C21629519e6.LJJLIIIIJ(it.LIZ) && !FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
            C1404260mXN.LJFF(it.LIZ);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJI == 35000 && C21629519e6.LJIJ(it.LIZ)) {
            C1404260mXN.LJFF(it.LIZ);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(it.LIZIZ, R.layout.__res_0x7f0d2626);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJI == 35000 && C21629519e6.LJIJJ(it.LIZ)) {
            C1404260mXN.LJFF(it.LIZ);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJI == 35000 && C21629519e6.LJIL(it.LIZ)) {
            C1404260mXN.LJFF(it.LIZ);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJI == 35000 && C21629519e6.LJJ(it.LIZ)) {
            C1404260mXN.LJFF(it.LIZ);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f081d83);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextPrimary));
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060280));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        InterfaceC8391039m interfaceC8391039m = (InterfaceC8391039m) obj;
        RecommendFeedFilterHelper recommendFeedFilterHelper = RecommendFeedFilterHelper.LIZ;
        try {
            Intrinsics.checkNotNull(interfaceC8391039m);
            RecommendFeedFilterHelper.LIZLLL(interfaceC8391039m);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dis1.fi.RecommendFeedFilterHelper$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView setRightIconAttrs = (ImageView) obj;
        Intrinsics.checkNotNullParameter(setRightIconAttrs, "$this$setRightIconAttrs");
        Drawable drawable = ContextCompat.getDrawable(setRightIconAttrs.getContext(), R.drawable.__res_0x7f085c39);
        if (drawable != null) {
            setRightIconAttrs.setImageDrawable(drawable);
        }
        double d = 20;
        setRightIconAttrs.getLayoutParams().width = UnitUtils.dp2px(d);
        setRightIconAttrs.getLayoutParams().height = UnitUtils.dp2px(d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 68 && C1660490tCe.LJIIJJI(it.LIZ) && !C21629519e6.LJJLIIIJLJLI(it.LIZ) && !C21629519e6.LJJLIIIIJ(it.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 2 && !C21629519e6.LJJLIIIJLJLI(it.LIZ) && !C21629519e6.LJJLIIIIJ(it.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        List removeList = (List) obj;
        Intrinsics.checkNotNullParameter(removeList, "removeList");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(removeList, 48));
        valueAnimatorOfFloat.setDuration(120L);
        return valueAnimatorOfFloat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C21629519e6.LJJLIIIJLJLI(it.LIZ) && FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJIII(it.getEventType()) && !AggregatedPlayerRefactorExperiment.LIZLLL(it.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJIILIIL(it.LIZ) && !C1693080u3D.LIZLLL(it.LIZ)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        FeedImageViewHolder feedImageViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC8236033n) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(it);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof FeedImageViewHolder) || (feedImageViewHolder = (FeedImageViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new FeedImageViewHolder(it);
        }
        return feedImageViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        VideoViewHolder videoViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC8237033o) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(it);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new VideoViewHolder(it);
        }
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        FeedImageViewHolder feedImageViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC8236033n) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(it);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof FeedImageViewHolder) || (feedImageViewHolder = (FeedImageViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new FeedImageViewHolder(it);
        }
        return feedImageViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IFeedViewHolder iFeedViewHolderCreateViewHolder;
        Object next;
        VideoViewHolder videoViewHolder;
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_quick_uimodule_extension_FeedConfigExt.iterator();
        while (true) {
            iFeedViewHolderCreateViewHolder = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (next instanceof InterfaceC8237033o) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FeedConfigExt feedConfigExt = (FeedConfigExt) next;
        if (feedConfigExt != null) {
            iFeedViewHolderCreateViewHolder = feedConfigExt.createViewHolder(it);
        }
        if (!(iFeedViewHolderCreateViewHolder instanceof VideoViewHolder) || (videoViewHolder = (VideoViewHolder) iFeedViewHolderCreateViewHolder) == null) {
            return new VideoViewHolder(it);
        }
        return videoViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams setMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(setMarginLayoutParams, "$this$setMarginLayoutParams");
        setMarginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setMarginLayoutParams.topMargin = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        boolean z = true;
        if ((aweme == null || !aweme.isStory()) && !C21629519e6.LJIJI(it.getAweme())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        boolean z = true;
        if (aweme == null || !aweme.isStory() || C21629519e6.LJJJZ(it.getAweme())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme aweme;
        Aweme aweme2;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (!SettingsManager.getInstance().getBooleanValue("familiar_cache_not_filter_story24", false) ? !((aweme = it.getAweme()) == null || !aweme.isStory() || C21629519e6.LJJJZ(it.getAweme())) : !((aweme2 = it.getAweme()) == null || !aweme2.isStory())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$274(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$278(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue + 1), Integer.valueOf(iIntValue + 2)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$279(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue + 1), Integer.valueOf(iIntValue + 2)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams updateMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateMarginLayoutParams, "$this$updateMarginLayoutParams");
        updateMarginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 118, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        updateMarginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 79, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = new View(it);
        view.setBackgroundResource(R.drawable.__res_0x7f080acc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean zLJIIJJI;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 68 && !Intrinsics.areEqual(it.getEventType(), "compilation_recommend") && !C21629519e6.LJJLIIIJLJLI(it.LIZ) && !it.LIZ.isStory()) {
            zLJIIJJI = C1660490tCe.LJIIJJI(it.LIZ);
        } else {
            zLJIIJJI = false;
        }
        return Boolean.valueOf(zLJIIJJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luckyCatFragmentChange:");
        sb.append(bool);
        ALog.i("GlobalGrayManager", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            GlobalGrayManager.INSTANCE.getClass();
            GlobalGrayManager.LJFF("luckyCatFragment");
        } else {
            GlobalGrayManager.INSTANCE.getClass();
            GlobalGrayManager.LIZ("luckyCatFragment");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        List<BcmRawChain.Item> list = ((BcmRawChain) obj).getList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BcmRawChain.Item) it.next()).getBtm());
        }
        return new JSONArray((Collection) arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luckyCatFragmentChange: ");
        sb.append(bool);
        c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            GlobalGrayManagerOp.INSTANCE.getClass();
            GlobalGrayManagerOp.LIZLLL("luckyCatFragment");
        } else {
            GlobalGrayManagerOp.INSTANCE.getClass();
            GlobalGrayManagerOp.LIZ("luckyCatFragment");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$305(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        LinearLayout.LayoutParams layoutParams;
        ImageView it = (ImageView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setImageResource(R.drawable.__res_0x7f0815f4);
        ViewGroup.LayoutParams layoutParams2 = it.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = null;
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(8));
            layoutParams.width = DuxUnitExtensionKt.dp2px(16);
            layoutParams.height = DuxUnitExtensionKt.dp2px(16);
            layoutParams3 = layoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(it, layoutParams3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLiveInitObservable isInit ");
        sb.append(bool);
        log.d("LiveDynamicPreloadResourceTask", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            LiveOuterService.LLLLLLIL().tryPreloadMultiLinkResource();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f084424);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ecc);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TextView it = (TextView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setShadowLayer(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        String strOptString;
        String request = (String) obj;
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            strOptString = new JSONObject(request).optString("action");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.sma12.SmartClientBusinessTasks$onSetupNormal$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            strOptString = "";
        }
        if (strOptString.equals("pull_live_push")) {
            LiveInnerPushManager.LIZ.getClass();
            LiveInnerPushManager.LIZ().showLivePushWithSmartClient();
            return "{ \"result\": true }";
        }
        return "{ \"result\": true }";
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Aweme aweme = (Aweme) obj;
        String strOptString = "";
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            try {
                strOptString = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "game_info").optString("mp_name", "");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTTitleConfig$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return strOptString;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Aweme aweme = (Aweme) obj;
        String strOptString = "";
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            try {
                strOptString = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "game_info").optString("desc", "");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardTemplateHolderFactory$getACTTitleConfig$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return strOptString;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 68) {
            List<ImageUrlStruct> list = aweme.images;
            if (list != null && !list.isEmpty()) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f08302a);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setStartDelay(200L);
        setText.setDuration(1500L);
        setText.setInterpolator(PathInterpolatorCompat.create(0.6f, 0.0f, 0.4f, 1.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setStartDelay(400L);
        setText.setDuration(800L);
        setText.setInterpolator(PathInterpolatorCompat.create(0.6f, 0.0f, 0.4f, 1.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ValueAnimator setText = (ValueAnimator) obj;
        Intrinsics.checkNotNullParameter(setText, "$this$setText");
        setText.setStartDelay(200L);
        setText.setDuration(800L);
        setText.setInterpolator(PathInterpolatorCompat.create(0.6f, 0.0f, 0.4f, 1.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$408(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$409(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$415(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        try {
            imageView.setImageTintList(null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.AnchorPermissionChecker$showErrorNotice$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "$this$null");
        textView.setText("收藏成功，去“地点收藏”看看");
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f060246));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "$this$null");
        Drawable drawable = ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082a00);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(it).mutate()");
            imageView.setImageDrawable(drawableMutate);
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.white));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Aweme aweme = (Aweme) obj;
        C2208601BPj c2208601BPj = C2208601BPj.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MAGrayOpComponent]: teen feedConsumeContent:");
        sb.append(aweme);
        c2208601BPj.LIZLLL("Gray", StringBuilderCache.release(sb));
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        Integer numValueOf = Integer.valueOf(aweme.hashCode());
        globalGrayManagerOp.getClass();
        GlobalGrayManagerOp.LIZJ(numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$466(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082a00);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f0601f4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        if (aweme.getAwemeType() == 68 && !Intrinsics.areEqual(it.getEventType(), "compilation_recommend") && C21629519e6.LJJLI(aweme) && AggregatedPlayerRefactorExperiment.LJFF() && (aweme.isMixAweme() || aweme.isStory())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C21629519e6.LJJLI(it.LIZ) && AggregatedPlayerRefactorExperiment.LJFF() && ((it.LIZ.isMixAweme() || it.LIZ.isStory() || it.LIZ.isSeriesAweme()) && !C21629519e6.LJIJI(it.LIZ))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean zLJIJ;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C21629519e6.LJJJLIIL(it.LIZ) || C21629519e6.LJJJJI(it.LIZ)) {
            zLJIJ = PhotosService.LIZIZ.LJIJ(it.LIZ, true);
        } else {
            zLJIJ = false;
        }
        return Boolean.valueOf(zLJIJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f08302a);
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() == 121 && it.LIZ.getVideo() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View setBackgroundAttrs = (View) obj;
        Intrinsics.checkNotNullParameter(setBackgroundAttrs, "$this$setBackgroundAttrs");
        ViewGroup.LayoutParams layoutParams = setBackgroundAttrs.getLayoutParams();
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(setBackgroundAttrs.getContext(), 8.0f));
            marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(setBackgroundAttrs.getContext(), 8.0f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        List list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeUcDelete call deleteUids = ");
        sb.append(list);
        C813402zp.LIZ(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C809602zD.LIZIZ.remove(it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$162(kotlin.jvm.internal.AFLambdaS353S0000000_1 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r2 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            int r1 = r0.getAwemeType()
            r0 = 68
            if (r1 != r0) goto L3c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r0)
            if (r0 != 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = X.C1660490tCe.LJIIJJI(r0)
            if (r0 != 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = r0.isStory()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils r0 = com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils.INSTANCE
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.horizon.experiment.HorizonStorySettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
        L3c:
            r0 = 0
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L42:
            r0 = 1
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$162(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$166(kotlin.jvm.internal.AFLambdaS353S0000000_1 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r2 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            int r1 = r0.getAwemeType()
            r0 = 68
            if (r1 != r0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r0)
            if (r0 != 0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = X.C21629519e6.LJJLIIIIJ(r0)
            if (r0 != 0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.LIZ
            boolean r0 = r0.isStory()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils r0 = com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils.INSTANCE
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.horizon.experiment.HorizonStorySettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            r0 = 1
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L42:
            r0 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$166(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean z;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.getAwemeType() != 2 && it.LIZ.getAwemeType() != 68 && it.LIZ.getAwemeType() != 122 && !C21629519e6.LJJLIIIJLJLI(it.LIZ) && !C21629519e6.LJJLIIIIJ(it.LIZ) && !C1093580eSH.LIZIZ.LIZIZ().LIZLLL(it.LIZ, it.getEventType())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        List addList = (List) obj;
        Intrinsics.checkNotNullParameter(addList, "addList");
        Iterator it = addList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(0.0f);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(addList, 49));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setStartDelay(80L);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$210(kotlin.jvm.internal.AFLambdaS353S0000000_1 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r4 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.114G r3 = X.C114G.LIZIZ
            int r0 = r4.LJ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r4.getEventType()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZ
            boolean r2 = r3.LJI(r0, r2, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZ
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r0)
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r1 = r0.getFamiliarStoryService()
            java.lang.String r0 = r4.getEventType()
            boolean r0 = r1.LJJIII(r0)
            if (r0 == 0) goto L45
            if (r2 != 0) goto L45
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.LIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme
            if (r0 != 0) goto L45
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment.LIZLLL(r1)
            if (r0 != 0) goto L45
            r0 = 1
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L45:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$210(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        IExternalExperimentService experimentService;
        IIMService iIMService;
        IExternalExperimentService experimentService2;
        C938403et it = (C938403et) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IIMService iIMService2 = IMProxy.get();
        if (iIMService2 != null && (experimentService = iIMService2.getExperimentService()) != null && experimentService.LJ() && (iIMService = IMProxy.get()) != null && (experimentService2 = iIMService.getExperimentService()) != null && experimentService2.LJIILLIIL()) {
            return C1349370l6q.LIZ().LJ(it.LIZIZ, it.LIZLLL);
        }
        return C1349370l6q.LIZ().LIZ(it.LIZJ, it.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LinearLayout linearLayout = new LinearLayout(it);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setBackground(new ColorDrawable(-1));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(it);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
        textView.setText("随机调整顶部或底部蒙层");
        textView.setTextColor(-65536);
        textView.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout.addView(textView);
        return linearLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        FeedAnchorLayout it = (FeedAnchorLayout) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams3 = it.getLayoutParams();
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
            layoutParams2.setMarginStart((int) ((0 * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5d));
            layoutParams2.bottomMargin = (int) ((12 * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5d);
            layoutParams = layoutParams2;
        } else {
            layoutParams = it.getLayoutParams();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(it, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scale _type ");
        sb.append(imageView.getScaleType());
        ALog.i("IncentiveBackTask", StringBuilderCache.release(sb));
        imageView.setImageResource(R.drawable.__res_0x7f082302);
        imageView.setImageTintList(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = new View(it);
        view.setBackgroundColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060097));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        View view = new View(it);
        view.setBackgroundColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f060097));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        return view;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "$this$null");
        Drawable drawable = ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082f15);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(it).mutate()");
            imageView.setImageDrawable(drawableMutate);
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.white));
        }
        float f = 4;
        imageView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$452(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        imageView.setImageResource(R.drawable.__res_0x7f085ccc);
        imageView.setImageTintList(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        boolean zLJIJ = false;
        if (AggregatedPlayerRefactorExperiment.LJFF() && ((aweme.isMixAweme() || aweme.isStory()) && C21629519e6.LJJLI(aweme) && (C21629519e6.LJJJLIIL(aweme) || C21629519e6.LJJJJI(aweme)))) {
            zLJIJ = PhotosService.LIZIZ.LJIJ(aweme, true);
        }
        return Boolean.valueOf(zLJIJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$99(kotlin.jvm.internal.AFLambdaS353S0000000_1 r6, java.lang.Object r7) {
        /*
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "observeUcModify call uid = "
            r1.append(r0)
            java.lang.Object r0 = r7.getFirst()
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ", items = "
            r1.append(r0)
            java.lang.Object r0 = r7.getSecond()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C813402zp.LIZ(r0)
            java.lang.Object r6 = r7.getFirst()
            java.lang.Object r5 = r7.getSecond()
            java.util.List r5 = (java.util.List) r5
            java.util.Map<java.lang.String, java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>> r4 = X.C809602zD.LIZIZ
            boolean r0 = r4.containsKey(r6)
            if (r0 == 0) goto L7a
            r0 = r4
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r6)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L72
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L4d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L6a
            java.lang.String r0 = r0.getAid()
        L60:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r5, r0)
            if (r0 == 0) goto L4d
            r3.add(r1)
            goto L4d
        L6a:
            r0 = 0
            goto L60
        L6c:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r3)
            if (r0 != 0) goto L77
        L72:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L77:
            r4.put(r6, r0)
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS353S0000000_1.invoke$99(kotlin.jvm.internal.AFLambdaS353S0000000_1, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FrameLayout.LayoutParams layoutParams;
        C10734041p c10734041p = (C10734041p) obj;
        Intrinsics.checkNotNullParameter(c10734041p, "<this>");
        try {
            TextView textView = c10734041p.LIZIZ;
            textView.setTextSize(10.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF8EB"));
            textView.setTypeface(Typeface.DEFAULT);
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = -2;
                layoutParams.gravity = 81;
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ExtKt$defaultIconData$2$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.i("IconData", "customIconAction err=" + th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        FrameLayout.LayoutParams layoutParams;
        Typeface fontSync;
        C10734041p c10734041p = (C10734041p) obj;
        Intrinsics.checkNotNullParameter(c10734041p, "<this>");
        try {
            TextView textView = c10734041p.LIZIZ;
            textView.setTextSize(13.0f);
            Context context = textView.getContext();
            if (context != null && (fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface")) != null) {
                textView.setTypeface(fontSync, 2);
            }
            textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, textView.getLineHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDBB2"), Shader.TileMode.CLAMP));
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = -2;
                layoutParams.height = -2;
                layoutParams.gravity = 17;
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.LuckyBagServiceImpl$showUnloginAwardInfo$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("customIconAction err=");
            sb.append(th);
            ALog.i("IconData", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Integer numValueOf = null;
        if (zBooleanValue) {
            String str = AppResumeCheckComponent.j;
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                numValueOf = Integer.valueOf(topActivity.hashCode());
            }
            AppResumeCheckComponent.j = String.valueOf(numValueOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter background, curAc: ");
            sb.append(topActivity);
            sb.append(", hash: ");
            sb.append(AppResumeCheckComponent.j);
            ALog.i("AppResumeChecker", StringBuilderCache.release(sb));
        } else {
            String str2 = AppResumeCheckComponent.j;
            Activity topActivity2 = ActivityStack.getTopActivity();
            if (topActivity2 instanceof InterfaceC848903Dg) {
                topActivity2 = ActivityStack.getActivityStack()[r1.length - 2];
            }
            if (topActivity2 != null) {
                numValueOf = Integer.valueOf(topActivity2.hashCode());
            }
            String strValueOf = String.valueOf(numValueOf);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enter foreground, curAc: ");
            sb2.append(topActivity2);
            sb2.append(", hash: ");
            sb2.append(strValueOf);
            ALog.i("AppResumeChecker", StringBuilderCache.release(sb2));
            if (!Intrinsics.areEqual(strValueOf, AppResumeCheckComponent.j)) {
                AppResumeCheckComponent.k = true;
                Intrinsics.checkNotNull(topActivity2);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$492(AFLambdaS353S0000000_1 aFLambdaS353S0000000_1, Object obj) {
        final View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setStartDelay(133L);
        objectAnimatorOfFloat.setDuration(167L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03ie
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(0);
            }
        });
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.01f);
        valueAnimatorOfFloat.setDuration(167L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 339));
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.2f, 1.0f));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.01f, 1.0f);
        valueAnimatorOfFloat2.setDuration(167L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view, 340));
        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.8f, 0.0f, 0.67f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(133L);
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, animatorSet);
        return animatorSet2;
    }
}
