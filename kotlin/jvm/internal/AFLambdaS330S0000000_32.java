package kotlin.jvm.internal;

import X.AbstractC1590530rNo;
import X.AbstractC1614710s0o;
import X.AbstractC1614940s1B;
import X.C06XN;
import X.C0ZOT;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1576350r0w;
import X.C1576880r1n;
import X.C1576920r1r;
import X.C1579840r6Z;
import X.C1580610r7o;
import X.C1580620r7p;
import X.C1580630r7q;
import X.C1580650r7s;
import X.C1580660r7t;
import X.C1585160rF9;
import X.C1585850rGG;
import X.C1587810rJQ;
import X.C1587840rJT;
import X.C1587900rJZ;
import X.C1589300rLp;
import X.C1589730rMW;
import X.C1589860rMj;
import X.C1589890rMm;
import X.C1590180rNF;
import X.C1590190rNG;
import X.C1590260rNN;
import X.C1590280rNP;
import X.C1590310rNS;
import X.C1590380rNZ;
import X.C1590390rNa;
import X.C1590400rNb;
import X.C1590410rNc;
import X.C1590550rNq;
import X.C1591090rOi;
import X.C1592160rQR;
import X.C1592220rQX;
import X.C1592340rQj;
import X.C1592360rQl;
import X.C1592420rQr;
import X.C1592480rQx;
import X.C1592530rR2;
import X.C1592540rR3;
import X.C1593820rT7;
import X.C1593840rT9;
import X.C1594060rTV;
import X.C1594170rTg;
import X.C1594220rTl;
import X.C1594670rUU;
import X.C1597370rYq;
import X.C15979067i;
import X.C1602310rgo;
import X.C1602340rgr;
import X.C1602350rgs;
import X.C1602360rgt;
import X.C1603050ri0;
import X.C1603060ri1;
import X.C1608930rrU;
import X.C1610960rul;
import X.C1610980run;
import X.C1611310rvK;
import X.C1612190rwk;
import X.C1612200rwl;
import X.C1614900s17;
import X.C1614930s1A;
import X.C1616870s4I;
import X.C1620960sAt;
import X.C1621160sBD;
import X.C1621170sBE;
import X.C1621310sBS;
import X.C1621330sBU;
import X.C1621630sBy;
import X.C1622970sE8;
import X.C1623220sEX;
import X.C1624200sG7;
import X.C1627510sLS;
import X.C1628270sMg;
import X.C1635900sYz;
import X.C1636010sZA;
import X.C1638990sdy;
import X.C1640790sgs;
import X.C1640800sgt;
import X.C1641050shI;
import X.C1641210shY;
import X.C1641220shZ;
import X.C1641900sif;
import X.C1642370sjQ;
import X.C1644110smE;
import X.C1644670sn8;
import X.C1646420spx;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1646460sq1;
import X.C1646760sqV;
import X.C1647680srz;
import X.C1649970svg;
import X.C1673506aA;
import X.C1709906g2;
import X.C18B2;
import X.C21198317qk;
import X.C21201217rD;
import X.C21201417rF;
import X.C21247217yd;
import X.C2430809Xr;
import X.C2498109js;
import X.C442650HHg;
import X.C470590IQs;
import X.C658270Pl8;
import X.InterfaceC1148640ft5;
import X.InterfaceC1589240rLj;
import X.InterfaceC1591810rPs;
import X.InterfaceC15980067j;
import X.InterfaceC1605440rlr;
import X.InterfaceC1614020rzh;
import X.InterfaceC1620970sAu;
import X.InterfaceC1624110sFy;
import X.InterfaceC1636390sZm;
import X.InterfaceC1640640sgd;
import X.InterfaceC1643650slU;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import Y.AConsumerS119S0100000_32;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.LiveExperienceProxyService;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.messagewindow.MsgWindowService;
import com.bytedance.android.live.panel.PanelService;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import com.bytedance.android.live.room.api.experience.perf.LivePerfBizType;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.core.TabAnimDelegate;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.UserInfoVM;
import com.bytedance.android.live.service.ToolbarPlatformService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxTextMessageParams__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ComponentConfigManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.interactivity.FrequentChatConfig;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ASTNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ArrayNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.AstRuleDetail__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.BinaryNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.BoolNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.CallNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ConditionNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.DoubleNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.EventParamInfoList;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.FeatureValue__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.Feature__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.IdentifierNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.IncrementStrategies__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.Int64Node__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.MapNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NfaPattern;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.PairNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.RuleDetail__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StrategyRule__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StringNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.UnaryNode__ProtoDecoder;
import com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo;
import com.bytedance.android.livesdk.gift.model.ExtraEffectInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.platform.business.ai.GiftAsyncSortManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelPreloadView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListRepo;
import com.bytedance.android.livesdk.gift.platform.business.tray2.VSGiftMessageManager;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.bytedance.android.livesdk.interactivity.InteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.BarrageService;
import com.bytedance.android.livesdk.interactivity.api.CommentService;
import com.bytedance.android.livesdk.interactivity.api.DiggService;
import com.bytedance.android.livesdk.interactivity.api.IHighlightService;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenService;
import com.bytedance.android.livesdk.interactivity.api.QuickCommentService;
import com.bytedance.android.livesdk.interactivity.api.RoomChannelService;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItemList;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalEggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.EggItem;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.GeneralCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.SpecialDanmakuPlay;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInfo;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetChannelUserListResponse_UserInfo__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChatInfo;
import com.bytedance.android.livesdk.interactivity.api.comment.data.PanelComponentItem;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationResult__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.like.model.DoubleLikeDetail__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSNoMessageValueNode;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanelStub;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.ChatEmojiGuideInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.ChatImageGuideInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FrequentChatInfo__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.FusionEmojiBanList__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.HighlightConfig__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.LikeIconInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MsgOptPanel__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OperateItem__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.OptItem__ProtoDecoder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FastChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.interactivity.api.settings.config.PSHighlightCommentTopicConfig;
import com.bytedance.android.livesdk.interactivity.api.settings.config.PSHighlightCommonConfig;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.common.CommonAudienceWidthAdjustStrategy;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.roomtype.gamelive.PadGameAudienceHeightPublicScreenAdjustStrategy;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.bytedance.android.livesdk.interactivity.like.utils.LikeAnimUtil;
import com.bytedance.android.livesdk.interactivity.service.richcontent.config.LiveRichContentConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.message.model.MagicBoxDescriptionKt;
import com.bytedance.android.livesdk.message.model.RoomMessageExtra;
import com.bytedance.android.livesdk.rank.setting.participate.model.ParticipateStatusModel;
import com.bytedance.android.livesdk.revenue.service.room.RevRoomServiceImpl;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.MVIWidgetPresenter;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelInfo__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.lazy.ITextWrapper;
import com.bytedance.android.livesdkapi.service.IPerfBalanceService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.badger.IBadger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.redirect.helper.OptimizeMainThreadScheduler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import com.bytedance.keva.Keva;
import com.bytedance.live.richcontent.engine.SpanRendClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.DanmakuSetting;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.coremedia.iso.boxes.PerformerBox;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AFLambdaS330S0000000_32 extends Lambda implements Function0 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(438);
    public final int $t;

    public static AFLambdaS330S0000000_32 get$arr$(int i) {
        AFLambdaS330S0000000_32 aFLambdaS330S0000000_32 = (AFLambdaS330S0000000_32) arr$.get(i);
        if (aFLambdaS330S0000000_32 != null) {
            return aFLambdaS330S0000000_32;
        }
        arr$.compareAndSet(i, null, new AFLambdaS330S0000000_32(i));
        return (AFLambdaS330S0000000_32) arr$.get(i);
    }

    public static final Object invoke$200(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(ICommonMessageData.class);
    }

    public static final Object invoke$203(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$205(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(ICommonMessageData.class);
    }

    public static final Object invoke$210(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$231(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$232(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$233(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$234(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Object invoke$236(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$242(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$243(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$244(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    public static final Object invoke$246(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$247(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$249(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IText.class);
    }

    public static final Object invoke$263(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(ICommonMessageData.class);
    }

    public static final Object invoke$274(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$275(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$276(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$277(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$278(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$3(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$303(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$304(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$416(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(ITextWrapper.class);
    }

    public static final Object invoke$426(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$427(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$428(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$429(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Object invoke$432(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return null;
    }

    public static final Object invoke$59(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return null;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "LiveExpPushHelper";
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static final Object invoke$100(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return NFA.f;
    }

    public static final Object invoke$104(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return NfaPattern.j;
    }

    public static final Object invoke$106(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return EventParamInfoList.c;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "ExpBizPerfObserver";
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "BasicPerfSourceProducer";
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "ForceDegradeProducer";
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new Observer() { // from class: X.0sdh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean zBooleanValue;
                int i;
                WeakReference<DataCenter> weakReference;
                DataCenter dataCenter;
                Boolean bool;
                KVData kVData = (KVData) obj;
                if (kVData != null && (bool = (Boolean) kVData.getData(Boolean.TRUE)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                if (GiftEffectManager.LIZ != zBooleanValue) {
                    GiftEffectManager.LIZ = zBooleanValue;
                    if (!zBooleanValue && (weakReference = GiftEffectManager.LIZIZ) != null && (dataCenter = weakReference.get()) != null) {
                        dataCenter.lambda$put$1("cmd_clear_gift_message", new Object());
                    }
                    if (GiftEffectManager.LIZ) {
                        i = R.string.__res_0x7f119978;
                    } else {
                        i = R.string.__res_0x7f119977;
                    }
                    C21198317qk.LIZ(i, 0);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "KeepLastPerfProducer";
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "LocalTestProducer";
    }

    public static final Object invoke$199(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ChatItem.i;
    }

    public static final Object invoke$201(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return EggItem.g;
    }

    public static final Object invoke$202(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C2430809Xr.d;
    }

    public static final Object invoke$204(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ChatCarnivalMessage.D;
    }

    public static final Object invoke$206(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return CarnivalDanmakuItemList.c;
    }

    public static final Object invoke$207(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return CarnivalEggItem.h;
    }

    public static final Object invoke$208(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C2430809Xr.d;
    }

    public static final Object invoke$209(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return SpecialDanmakuPlay.d;
    }

    public static final Object invoke$211(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return GeneralCarnivalMessage.B;
    }

    public static final Object invoke$239(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ChannelInfo.e;
    }

    public static final Object invoke$240(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return SecretChatInfo.f;
    }

    public static final Object invoke$241(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return PanelComponentItem.h;
    }

    public static final Object invoke$248(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1579840r6Z.j;
    }

    public static final Object invoke$261(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ChatEmojiGuideInfo.c;
    }

    public static final Object invoke$262(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ChatImageGuideInfo.c;
    }

    public static final Object invoke$264(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LikeIconInfo.d;
    }

    public static final Object invoke$266(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return AudienceMsgOptPanelStub.c;
    }

    public static final Object invoke$271(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LikeIconInfo.d;
    }

    public static final Object invoke$272(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return MatchChatInfo.g;
    }

    public static final Object invoke$305(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return EmojiDetail.d;
    }

    public static final Object invoke$306(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return FastChatInfo.e;
    }

    public static final Object invoke$307(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return FixedChatInfo.h;
    }

    public static /* bridge */ /* synthetic */ Object invoke$313(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$314(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$321(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$328(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$339(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "执行销毁方法";
    }

    public static /* bridge */ /* synthetic */ Object invoke$342(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$343(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "切换到高优重保、低优降级同时生效的策略";
    }

    public static /* bridge */ /* synthetic */ Object invoke$344(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "切换到默认的策略";
    }

    public static /* bridge */ /* synthetic */ Object invoke$355(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "start process user badge dsl";
    }

    public static /* bridge */ /* synthetic */ Object invoke$393(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "LiveExpRoomContext";
    }

    public static /* bridge */ /* synthetic */ Object invoke$437(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return "NewExpContext";
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS330S0000000_32(int i) {
        super(0);
        this.$t = i;
    }

    public static final Object invoke$101(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        StrategyRule__ProtoDecoder.Companion.getClass();
        return StrategyRule__ProtoDecoder.META;
    }

    public static final Object invoke$102(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        StrategyRule__ProtoDecoder.Companion.getClass();
        return StrategyRule__ProtoDecoder.META;
    }

    public static final Object invoke$103(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        PairNode__ProtoDecoder.Companion.getClass();
        return PairNode__ProtoDecoder.META;
    }

    public static final Object invoke$105(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$107(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$108(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$109(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        StrategyRule__ProtoDecoder.Companion.getClass();
        return StrategyRule__ProtoDecoder.META;
    }

    public static final Object invoke$110(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        AstRuleDetail__ProtoDecoder.Companion.getClass();
        return AstRuleDetail__ProtoDecoder.META;
    }

    public static final Object invoke$111(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Feature__ProtoDecoder.Companion.getClass();
        return Feature__ProtoDecoder.META;
    }

    public static final Object invoke$112(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        StrategyRule__ProtoDecoder.Companion.getClass();
        return StrategyRule__ProtoDecoder.META;
    }

    public static final Object invoke$113(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        IncrementStrategies__ProtoDecoder.Companion.getClass();
        return IncrementStrategies__ProtoDecoder.META;
    }

    public static final Object invoke$114(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        DefaultResult__ProtoDecoder.Companion.getClass();
        return DefaultResult__ProtoDecoder.META;
    }

    public static final Object invoke$115(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Feature__ProtoDecoder.Companion.getClass();
        return Feature__ProtoDecoder.META;
    }

    public static final Object invoke$116(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RuleDetail__ProtoDecoder.Companion.getClass();
        return RuleDetail__ProtoDecoder.META;
    }

    public static final Object invoke$117(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$12(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new GiftAsyncSortManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1646440spz.LJIILJJIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return GiftPreloadSettingsKt.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new VSGiftMessageManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1647680srz();
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Keva.getRepo("rev_live_gift_data");
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1644670sn8.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new GiftContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1646440spz.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1709906g2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1585850rGG();
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1709906g2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1585160rF9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1594060rTV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1585160rF9();
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1594060rTV();
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1597370rYq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580650r7s();
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580620r7p();
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580630r7q();
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1597370rYq();
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1576350r0w();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580650r7s();
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580620r7p();
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580630r7q();
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1576880r1n();
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1576920r1r();
    }

    public static final Object invoke$2(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1628270sMg();
    }

    public static final Object invoke$212(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RoomChannelInfo__ProtoDecoder.Companion.getClass();
        return RoomChannelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$213(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$214(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$215(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$216(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$217(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$218(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$219(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$220(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$221(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$222(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RoomChannelInfo__ProtoDecoder.Companion.getClass();
        return RoomChannelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$223(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$224(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RoomChannelInfo__ProtoDecoder.Companion.getClass();
        return RoomChannelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$225(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$226(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$227(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$228(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$229(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1616870s4I();
    }

    public static final Object invoke$230(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RoomChannelInfo__ProtoDecoder.Companion.getClass();
        return RoomChannelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$235(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RoomChannelInfo__ProtoDecoder.Companion.getClass();
        return RoomChannelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$237(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RoomChannelInfo__ProtoDecoder.Companion.getClass();
        return RoomChannelInfo__ProtoDecoder.META;
    }

    public static final Object invoke$238(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GetChannelUserListResponse_UserInfo__ProtoDecoder.Companion.getClass();
        return GetChannelUserListResponse_UserInfo__ProtoDecoder.META;
    }

    public static final Object invoke$24(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        IVoteModel.Companion.getClass();
        return IVoteModel.Companion.LJIIIIZZ;
    }

    public static final Object invoke$245(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        WordAssociationResult__ProtoDecoder.Companion.getClass();
        return WordAssociationResult__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new StringBuilder();
    }

    public static final Object invoke$250(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        DoubleLikeDetail__ProtoDecoder.Companion.getClass();
        return DoubleLikeDetail__ProtoDecoder.META;
    }

    public static final Object invoke$252(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$253(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new LinkedList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new LinkedList();
    }

    public static final Object invoke$259(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        OperateItem__ProtoDecoder.Companion.getClass();
        return OperateItem__ProtoDecoder.META;
    }

    public static final Object invoke$260(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        OperateItem__ProtoDecoder.Companion.getClass();
        return OperateItem__ProtoDecoder.META;
    }

    public static final Object invoke$265(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        InputFunction__ProtoDecoder.Companion.getClass();
        return InputFunction__ProtoDecoder.META;
    }

    public static final Object invoke$267(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        InputFunctionList__ProtoDecoder.Companion.getClass();
        return InputFunctionList__ProtoDecoder.META;
    }

    public static final Object invoke$268(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        FrequentChatInfo__ProtoDecoder.Companion.getClass();
        return FrequentChatInfo__ProtoDecoder.META;
    }

    public static final Object invoke$269(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        FusionEmojiBanList__ProtoDecoder.Companion.getClass();
        return FusionEmojiBanList__ProtoDecoder.META;
    }

    public static final Object invoke$270(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        HighlightConfig__ProtoDecoder.Companion.getClass();
        return HighlightConfig__ProtoDecoder.META;
    }

    public static final Object invoke$273(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        MsgOptPanel__ProtoDecoder.Companion.getClass();
        return MsgOptPanel__ProtoDecoder.META;
    }

    public static final Object invoke$279(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        OptItem__ProtoDecoder.Companion.getClass();
        return OptItem__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        InterfaceC1624110sFy.LIZ.getClass();
        return C1624200sG7.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$281(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new PSHighlightType.CommonHighlightComp(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new StringBuilder();
    }

    public static /* bridge */ /* synthetic */ Object invoke$302(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C2498109js.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$310(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new LimitQueue(50);
    }

    public static /* bridge */ /* synthetic */ Object invoke$311(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580610r7o();
    }

    public static /* bridge */ /* synthetic */ Object invoke$324(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1635900sYz.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$329(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new Matrix();
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new StringBuffer();
    }

    public static /* bridge */ /* synthetic */ Object invoke$330(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AccelerateDecelerateInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$332(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new LinearInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$340(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1594170rTg();
    }

    public static /* bridge */ /* synthetic */ Object invoke$341(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1594670rUU();
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryr
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$352(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1612200rwl();
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0rys
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$376(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590260rNN();
    }

    public static /* bridge */ /* synthetic */ Object invoke$377(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590380rNZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$378(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1590530rNo() { // from class: X.0rNm
            public long LJIILLIIL;
            public long LJIIZILJ;
            public final String LJIJ = UGCMonitor.EVENT_COMMENT;
            public long LJIJI;

            @Override // X.AbstractC1590530rNo
            public final void LJ() {
                super.LJ();
                this.LJIILLIIL = 0L;
                this.LJIIZILJ = 0L;
                this.LJIJI = 0L;
            }

            @Override // X.AbstractC1590530rNo
            public final void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                AbstractC1587520rIx<?> abstractC1587520rIx2;
                T t2;
                ICommonChatMessage iCommonChatMessage;
                int i;
                IPublicAreaCommon orInitPublicAreaCommon;
                Map<String, String> trackingParams;
                String content;
                int length;
                IBaseUser userInfo;
                String nickName;
                super.LIZ(abstractC1587520rIx);
                C1591060rOf.LIZ(PSNoMessageValueNode.ChatMessageCount);
                String str = null;
                if (abstractC1587520rIx instanceof C1587410rIm) {
                    abstractC1587520rIx2 = abstractC1587520rIx;
                } else {
                    abstractC1587520rIx2 = null;
                }
                if (abstractC1587520rIx2 != null) {
                    long j = this.LJIILLIIL;
                    ICommonChatMessage iCommonChatMessage2 = (ICommonChatMessage) abstractC1587520rIx2.LIZIZ;
                    if (iCommonChatMessage2 != null && (content = iCommonChatMessage2.getContent()) != null) {
                        int length2 = content.length();
                        ICommonChatMessage iCommonChatMessage3 = (ICommonChatMessage) abstractC1587520rIx2.LIZIZ;
                        if (iCommonChatMessage3 != null && (userInfo = iCommonChatMessage3.getUserInfo()) != null && (nickName = userInfo.getNickName()) != null) {
                            length = nickName.length();
                        } else {
                            length = 0;
                        }
                        i = length2 + length;
                    } else {
                        i = 0;
                    }
                    this.LJIILLIIL = j + i;
                    this.LJIIZILJ += abstractC1587520rIx2.LJIL() % 100;
                    IPublicScreenMessage iPublicScreenMessage = (IPublicScreenMessage) abstractC1587520rIx2.LIZIZ;
                    if (iPublicScreenMessage != null && (orInitPublicAreaCommon = iPublicScreenMessage.getOrInitPublicAreaCommon()) != null && (trackingParams = orInitPublicAreaCommon.getTrackingParams()) != null) {
                        str = trackingParams.get("is_potential_flag");
                    }
                    if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                        this.LJIIIIZZ++;
                    }
                }
                if (abstractC1587520rIx != null && (t2 = abstractC1587520rIx.LIZIZ) != 0 && (t2 instanceof ICommonChatMessage) && (iCommonChatMessage = (ICommonChatMessage) t2) != null && iCommonChatMessage.getChatSource() == 13) {
                    this.LJIJI++;
                }
            }

            @Override // X.AbstractC1590530rNo
            public final void LIZIZ(Map<String, String> statMap) {
                Intrinsics.checkNotNullParameter(statMap, "statMap");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIJ);
                sb.append(this.LJIIIZ);
                statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LIZJ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJIJ);
                sb2.append(this.LJIILJJIL);
                statMap.put(StringBuilderCache.release(sb2), String.valueOf(LIZJ(this.LJFF, this.LIZJ)));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LJIJ);
                sb3.append(this.LJIIJ);
                statMap.put(StringBuilderCache.release(sb3), String.valueOf(LIZJ(this.LJI, this.LIZJ)));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LJIJ);
                sb4.append(this.LJIIJJI);
                statMap.put(StringBuilderCache.release(sb4), String.valueOf(LIZJ(this.LJII, this.LIZJ)));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LJIJ);
                sb5.append(this.LJIIL);
                statMap.put(StringBuilderCache.release(sb5), String.valueOf(this.LIZLLL));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LJIJ);
                sb6.append(this.LJIILIIL);
                statMap.put(StringBuilderCache.release(sb6), String.valueOf(this.LJ));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(this.LJIJ);
                sb7.append("_length_avg");
                statMap.put(StringBuilderCache.release(sb7), String.valueOf(LIZJ(this.LJIILLIIL, this.LIZJ)));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(this.LJIJ);
                sb8.append("_score_avg");
                statMap.put(StringBuilderCache.release(sb8), String.valueOf(LIZJ(this.LJIIZILJ, this.LIZJ)));
                statMap.put("comment_pv_potential", String.valueOf(this.LJIIIIZZ));
                statMap.put("comment_from_interaction_theme_num", String.valueOf(this.LJIJI));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$379(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1590530rNo() { // from class: X.0rNn
            public long LJIILLIIL;
            public long LJIIZILJ;
            public final String LJIJ = "enter_message";

            @Override // X.AbstractC1590530rNo
            public final void LJ() {
                super.LJ();
                this.LJIIZILJ = 0L;
                this.LJIILLIIL = 0L;
            }

            @Override // X.AbstractC1590530rNo
            public final void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                int level;
                IBaseUseHonor userHonor;
                C1591060rOf.LIZ(PSNoMessageValueNode.MemberMessageCount);
                if (abstractC1587520rIx != null && (abstractC1587520rIx instanceof C1587630rJ8)) {
                    this.LIZJ++;
                    long j = this.LJFF;
                    IBaseUser iBaseUserLJJIFFI = abstractC1587520rIx.LJJIFFI();
                    if (iBaseUserLJJIFFI != null && (userHonor = iBaseUserLJJIFFI.getUserHonor()) != null) {
                        level = userHonor.getLevel();
                    } else {
                        level = 0;
                    }
                    this.LJFF = j + level;
                    IBaseUser iBaseUserLJJIFFI2 = abstractC1587520rIx.LJJIFFI();
                    if (iBaseUserLJJIFFI2 != null) {
                        int gender = iBaseUserLJJIFFI2.getGender();
                        if (gender == this.LIZ) {
                            this.LIZLLL++;
                        }
                        if (gender == this.LIZIZ) {
                            this.LJ++;
                        }
                    }
                    long j2 = this.LJI;
                    Long arriveDelay = abstractC1587520rIx.LJIILJJIL;
                    Intrinsics.checkNotNullExpressionValue(arriveDelay, "arriveDelay");
                    this.LJI = j2 + arriveDelay.longValue();
                    long j3 = this.LJII;
                    Long showDelay = abstractC1587520rIx.LJIILL;
                    Intrinsics.checkNotNullExpressionValue(showDelay, "showDelay");
                    this.LJII = j3 + showDelay.longValue();
                    IMemberMessage iMemberMessage = (IMemberMessage) abstractC1587520rIx.LIZIZ;
                    if (iMemberMessage != null) {
                        if (iMemberMessage.getUserEnterTipType() == 1 || iMemberMessage.getAnchorEnterTipType() == 1) {
                            this.LJIILLIIL++;
                        }
                        if (iMemberMessage.getUserEnterTipType() == 2 || iMemberMessage.getAnchorEnterTipType() == 2) {
                            this.LJIIZILJ++;
                        }
                    }
                }
            }

            @Override // X.AbstractC1590530rNo
            public final void LIZIZ(Map<String, String> statMap) {
                Intrinsics.checkNotNullParameter(statMap, "statMap");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIJ);
                sb.append(this.LJIIIZ);
                statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LIZJ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJIJ);
                sb2.append(this.LJIILJJIL);
                statMap.put(StringBuilderCache.release(sb2), String.valueOf(LIZJ(this.LJFF, this.LIZJ)));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LJIJ);
                sb3.append(this.LJIIJ);
                statMap.put(StringBuilderCache.release(sb3), String.valueOf(LIZJ(this.LJI, this.LIZJ)));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LJIJ);
                sb4.append(this.LJIIJJI);
                statMap.put(StringBuilderCache.release(sb4), String.valueOf(LIZJ(this.LJII, this.LIZJ)));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LJIJ);
                sb5.append(this.LJIIL);
                statMap.put(StringBuilderCache.release(sb5), String.valueOf(this.LIZLLL));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LJIJ);
                sb6.append(this.LJIILIIL);
                statMap.put(StringBuilderCache.release(sb6), String.valueOf(this.LJ));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(this.LJIJ);
                sb7.append("_fans_pv");
                statMap.put(StringBuilderCache.release(sb7), String.valueOf(this.LJIILLIIL));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(this.LJIJ);
                sb8.append("_fresh_pv");
                statMap.put(StringBuilderCache.release(sb8), String.valueOf(this.LJIIZILJ));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryt
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$380(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590550rNq("follow_message");
    }

    public static /* bridge */ /* synthetic */ Object invoke$381(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1590530rNo() { // from class: X.0rNl
            public final String LJIILLIIL = "gift_message";
            public long LJIIZILJ;
            public long LJIJ;

            @Override // X.AbstractC1590530rNo
            public final void LJ() {
                super.LJ();
                this.LJIIZILJ = 0L;
                this.LJIJ = 0L;
            }

            @Override // X.AbstractC1590530rNo
            public final void LIZIZ(Map<String, String> statMap) {
                Intrinsics.checkNotNullParameter(statMap, "statMap");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIILLIIL);
                sb.append(this.LJIIIZ);
                statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LIZJ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJIILLIIL);
                sb2.append(this.LJIILJJIL);
                statMap.put(StringBuilderCache.release(sb2), String.valueOf(LIZJ(this.LJFF, this.LIZJ)));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LJIILLIIL);
                sb3.append(this.LJIIJ);
                statMap.put(StringBuilderCache.release(sb3), String.valueOf(LIZJ(this.LJI, this.LIZJ)));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LJIILLIIL);
                sb4.append(this.LJIIJJI);
                statMap.put(StringBuilderCache.release(sb4), String.valueOf(LIZJ(this.LJII, this.LIZJ)));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LJIILLIIL);
                sb5.append(this.LJIIL);
                statMap.put(StringBuilderCache.release(sb5), String.valueOf(this.LIZLLL));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LJIILLIIL);
                sb6.append(this.LJIILIIL);
                statMap.put(StringBuilderCache.release(sb6), String.valueOf(this.LJ));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(this.LJIILLIIL);
                sb7.append("_dashang_num_avg");
                statMap.put(StringBuilderCache.release(sb7), String.valueOf(LIZJ(this.LJIIZILJ, this.LIZJ)));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(this.LJIILLIIL);
                sb8.append("_dashang_money_avg");
                statMap.put(StringBuilderCache.release(sb8), String.valueOf(LIZJ(this.LJIJ, this.LIZJ)));
            }

            @Override // X.AbstractC1590530rNo
            public final void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx) throws NumberFormatException {
                T t2;
                IRoomMessage iRoomMessage;
                C1577600r2x c1577600r2x;
                C2553109sk c2553109sk;
                long j;
                super.LIZ(abstractC1587520rIx);
                if (abstractC1587520rIx != null && (t2 = abstractC1587520rIx.LIZIZ) != 0) {
                    if (t2 instanceof IRoomMessage) {
                        C1591060rOf.LIZ(PSNoMessageValueNode.RoomMessageCount);
                    }
                    T t3 = abstractC1587520rIx.LIZIZ;
                    if (t3 instanceof IRoomMessage) {
                        iRoomMessage = (IRoomMessage) t3;
                    } else {
                        iRoomMessage = null;
                    }
                    int diamondCount = 0;
                    if (iRoomMessage != null && iRoomMessage.isGiftTypeMessage()) {
                        T t4 = abstractC1587520rIx.LIZIZ;
                        Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.IRoomMessage");
                        InterfaceC2424709Vi roomMessageExtra = ((IRoomMessage) t4).getRoomMessageExtra();
                        if (roomMessageExtra != null && (c2553109sk = ((RoomMessageExtra) roomMessageExtra).b) != null) {
                            String strLIZLLL = c2553109sk.LIZLLL();
                            long jLongValue = 0;
                            if (strLIZLLL != null) {
                                j = Long.parseLong(strLIZLLL);
                            } else {
                                j = 0;
                            }
                            this.LJIIZILJ += j;
                            InterfaceC1636390sZm interfaceC1636390sZm = (InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class);
                            Long lLJ = c2553109sk.LJ();
                            if (lLJ != null) {
                                jLongValue = lLJ.longValue();
                            }
                            if (interfaceC1636390sZm.findLiteGiftById(jLongValue) != null) {
                                this.LJIJ += r0.getDiamondCount() * j;
                                return;
                            }
                            long j2 = this.LJIJ;
                            Integer numLIZJ = c2553109sk.LIZJ();
                            if (numLIZJ != null) {
                                diamondCount = numLIZJ.intValue();
                            }
                            this.LJIJ = j2 + (j * diamondCount);
                            return;
                        }
                        return;
                    }
                    if (abstractC1587520rIx instanceof C1587670rJC) {
                        IGiftMessage iGiftMessage = (IGiftMessage) abstractC1587520rIx.LIZIZ;
                        if (iGiftMessage == null) {
                            return;
                        }
                        this.LJIIZILJ += iGiftMessage.getRepeatCount();
                        if (((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).findLiteGiftById(iGiftMessage.getGiftId()) != null) {
                            this.LJIJ += r0.getDiamondCount() * iGiftMessage.getRepeatCount();
                            return;
                        }
                        long j3 = this.LJIJ;
                        long repeatCount = iGiftMessage.getRepeatCount();
                        IGift gift = iGiftMessage.getGift();
                        if (gift != null) {
                            diamondCount = gift.getDiamondCount();
                        }
                        this.LJIJ = j3 + (repeatCount * diamondCount);
                        return;
                    }
                    if (!(abstractC1587520rIx instanceof C1587440rIp) || (c1577600r2x = (C1577600r2x) abstractC1587520rIx.LIZIZ) == null) {
                        return;
                    }
                    this.LJIIZILJ += c1577600r2x.g;
                    if (c1577600r2x.getRealGift() != null) {
                        this.LJIJ += r0.getDiamondCount() * c1577600r2x.g;
                    } else {
                        this.LJIJ += c1577600r2x.f * c1577600r2x.g;
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$382(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1590530rNo() { // from class: X.0rNp
            public final String LJIILLIIL = "highlevel_or_fans_enter";

            @Override // X.AbstractC1590530rNo
            public final void LIZIZ(Map<String, String> statMap) {
                Intrinsics.checkNotNullParameter(statMap, "statMap");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIILLIIL);
                sb.append(this.LJIIIZ);
                statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LIZJ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJIILLIIL);
                sb2.append(this.LJIILJJIL);
                statMap.put(StringBuilderCache.release(sb2), String.valueOf(LIZJ(this.LJFF, this.LIZJ)));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LJIILLIIL);
                sb3.append(this.LJIIJ);
                statMap.put(StringBuilderCache.release(sb3), String.valueOf(LIZJ(this.LJI, this.LIZJ)));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.LJIILLIIL);
                sb4.append(this.LJIIJJI);
                statMap.put(StringBuilderCache.release(sb4), String.valueOf(LIZJ(this.LJII, this.LIZJ)));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.LJIILLIIL);
                sb5.append(this.LJIIL);
                statMap.put(StringBuilderCache.release(sb5), String.valueOf(this.LIZLLL));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(this.LJIILLIIL);
                sb6.append(this.LJIILIIL);
                statMap.put(StringBuilderCache.release(sb6), String.valueOf(this.LJ));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$383(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590550rNq("like");
    }

    public static /* bridge */ /* synthetic */ Object invoke$384(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590280rNP();
    }

    public static /* bridge */ /* synthetic */ Object invoke$385(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590410rNc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$386(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1589300rLp();
    }

    public static /* bridge */ /* synthetic */ Object invoke$387(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1590550rNq("share");
    }

    public static /* bridge */ /* synthetic */ Object invoke$388(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1590530rNo() { // from class: X.0rNr
            public final String LJIILLIIL = "shopping_message";

            @Override // X.AbstractC1590530rNo
            public final void LIZIZ(Map<String, String> statMap) {
                Intrinsics.checkNotNullParameter(statMap, "statMap");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIILLIIL);
                sb.append(this.LJIIIZ);
                statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LIZJ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJIILLIIL);
                sb2.append(this.LJIIJ);
                statMap.put(StringBuilderCache.release(sb2), "0");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.LJIILLIIL);
                sb3.append(this.LJIIJJI);
                statMap.put(StringBuilderCache.release(sb3), String.valueOf(LIZJ(this.LJII, this.LIZJ)));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryu
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$391(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new Paint(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$392(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ArrayDeque(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$394(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new QuickCommentService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$395(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ToolbarPlatformService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$396(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new LiveExperienceProxyService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$397(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new PanelService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$398(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new MsgWindowService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$399(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new MsgWindowService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryv
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$400(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new InteractivityInjectService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$401(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new BarrageService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$402(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new PublicScreenService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$403(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new RoomChannelService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$404(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new CommentService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$405(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new DiggService();
    }

    public static /* bridge */ /* synthetic */ Object invoke$406(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new DiggService();
    }

    public static final Object invoke$407(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$408(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        AssetEffectMixInfo.Companion.getClass();
        return C1638990sdy.LIZLLL;
    }

    public static final Object invoke$409(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryw
        };
    }

    public static final Object invoke$410(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ExtraEffectInfo.Companion.getClass();
        return C1640790sgs.LIZLLL;
    }

    public static final Object invoke$411(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        SendTogetherInfo.Companion.getClass();
        return C1641220shZ.LJ;
    }

    public static final Object invoke$412(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        SeriesPlayGiftData.Companion.getClass();
        return C1641210shY.LJII;
    }

    public static final Object invoke$413(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        LuckyBoxTextMessageParams__ProtoDecoder.Companion.getClass();
        return LuckyBoxTextMessageParams__ProtoDecoder.META;
    }

    public static final Object invoke$414(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$415(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        MagicBoxDescriptionKt.Companion.getClass();
        return C1636010sZA.LIZLLL;
    }

    public static final Object invoke$417(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static final Object invoke$418(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CommonMessageData__ProtoDecoder.Companion.getClass();
        return CommonMessageData__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryx
        };
    }

    public static final Object invoke$420(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ParticipateStatusModel.Companion.getClass();
        return ParticipateStatusModel.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$422(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new DataCenter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1627510sLS() { // from class: X.0ryy
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$431(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new Scheduler() { // from class: X.0sX9
            public final Handler a;

            @Override // io.reactivex.Scheduler
            public final AbstractC1633840sVf createWorker() {
                return new AbstractC1633840sVf(this.a) { // from class: X.0sX8
                    public final Handler a;
                    public volatile boolean b;

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return this.b;
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                        this.b = true;
                        QmiHandler.removeCallbacksAndMessages2(this.a, this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        this.a = handler;
                    }

                    @Override // X.AbstractC1633840sVf
                    public final Disposable LIZJ(Runnable run, long j, TimeUnit unit) {
                        Intrinsics.checkNotNullParameter(run, "run");
                        Intrinsics.checkNotNullParameter(unit, "unit");
                        if (this.b) {
                            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed()");
                            return emptyDisposable;
                        }
                        ObjectHelper.requireNonNull(run, "run is null");
                        Lazy lazy = OptimizeMainThreadScheduler.LIZ;
                        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && j == 0) {
                            run.run();
                            EmptyDisposable emptyDisposable2 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable2, "disposed()");
                            return emptyDisposable2;
                        }
                        RunnableC568700MCb runnableC568700MCb = new RunnableC568700MCb(this.a, run);
                        Message messageObtain = Message.obtain(this.a, runnableC568700MCb);
                        messageObtain.obj = this;
                        this.a.sendMessageDelayed(messageObtain, unit.toMillis(j));
                        if (this.b) {
                            QmiHandler.removeCallbacks2(this.a, runnableC568700MCb);
                            EmptyDisposable emptyDisposable3 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable3, "disposed()");
                            return emptyDisposable3;
                        }
                        return runnableC568700MCb;
                    }
                };
            }

            {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "OptimizeMainThreadScheduler$MainThreadHandlerScheduler_<init>");
                this.a = transmitHandler;
            }

            @Override // io.reactivex.Scheduler
            public final Disposable scheduleDirect(Runnable run, long j, TimeUnit unit) {
                Intrinsics.checkNotNullParameter(run, "run");
                Intrinsics.checkNotNullParameter(unit, "unit");
                ObjectHelper.requireNonNull(run, "run is null");
                Lazy lazy = OptimizeMainThreadScheduler.LIZ;
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && j == 0) {
                    run.run();
                    EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed()");
                    return emptyDisposable;
                }
                RunnableC568700MCb runnableC568700MCb = new RunnableC568700MCb(this.a, run);
                this.a.sendMessageDelayed(Message.obtain(this.a, runnableC568700MCb), unit.toMillis(j));
                return runnableC568700MCb;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$433(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AccelerateDecelerateInterpolator();
    }

    public static /* bridge */ /* synthetic */ Object invoke$434(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new LiveCastDanmakuSetting();
    }

    public static /* bridge */ /* synthetic */ Object invoke$435(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new DanmakuSetting();
    }

    public static /* bridge */ /* synthetic */ Object invoke$436(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ILogger() { // from class: X.0rvP
            @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
            public final void log(String str, String str2) {
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
            public final boolean supportDebugInfo() {
                return false;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new TabAnimDelegate();
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        C0ZOT.LIZIZ("reset middle width empty");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1612190rwk();
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ElementMiddleVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new UserInfoVM();
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new Scheduler() { // from class: X.0sXB
            public final Handler a;

            @Override // io.reactivex.Scheduler
            public final AbstractC1633840sVf createWorker() {
                return new AbstractC1633840sVf(this.a) { // from class: X.0sXA
                    public final Handler a;
                    public volatile boolean b;

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return this.b;
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                        this.b = true;
                        QmiHandler.removeCallbacksAndMessages2(this.a, this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        this.a = handler;
                    }

                    @Override // X.AbstractC1633840sVf
                    public final Disposable LIZJ(Runnable run, long j, TimeUnit unit) {
                        Intrinsics.checkNotNullParameter(run, "run");
                        Intrinsics.checkNotNullParameter(unit, "unit");
                        if (this.b) {
                            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
                            return emptyDisposable;
                        }
                        ObjectHelper.requireNonNull(run, "run is null");
                        Lazy lazy = com.bytedance.android.live.schema.api.utils.OptimizeMainThreadScheduler.LIZ;
                        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && j == 0) {
                            run.run();
                            EmptyDisposable emptyDisposable2 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable2, "disposed(...)");
                            return emptyDisposable2;
                        }
                        RunnableC568690MCa runnableC568690MCa = new RunnableC568690MCa(this.a, run);
                        Message messageObtain = Message.obtain(this.a, runnableC568690MCa);
                        messageObtain.obj = this;
                        this.a.sendMessageDelayed(messageObtain, unit.toMillis(j));
                        if (this.b) {
                            QmiHandler.removeCallbacks2(this.a, runnableC568690MCa);
                            EmptyDisposable emptyDisposable3 = EmptyDisposable.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(emptyDisposable3, "disposed(...)");
                            return emptyDisposable3;
                        }
                        return runnableC568690MCa;
                    }
                };
            }

            {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "OptimizeMainThreadScheduler$MainThreadHandlerScheduler_<init>");
                this.a = transmitHandler;
            }

            @Override // io.reactivex.Scheduler
            public final Disposable scheduleDirect(Runnable run, long j, TimeUnit unit) {
                Intrinsics.checkNotNullParameter(run, "run");
                Intrinsics.checkNotNullParameter(unit, "unit");
                ObjectHelper.requireNonNull(run, "run is null");
                Lazy lazy = com.bytedance.android.live.schema.api.utils.OptimizeMainThreadScheduler.LIZ;
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() && j == 0) {
                    run.run();
                    EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
                    return emptyDisposable;
                }
                RunnableC568690MCa runnableC568690MCa = new RunnableC568690MCa(this.a, run);
                this.a.sendMessageDelayed(Message.obtain(this.a, runnableC568690MCa), unit.toMillis(j));
                return runnableC568690MCa;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1592160rQR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1592160rQR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ComponentConfigManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1673506aA.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1673506aA.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1580660r7t();
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new DelegateWidgetLoadTaskScheduler();
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1592160rQR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1592160rQR();
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C18B2();
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new ToolbarBubbleManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1614940s1B<ActivityTopBannerViewIntent, AbstractC1614710s0o>() { // from class: X.0s10
            @Override // X.InterfaceC1615150s1W
            public final void LIZ(ActivityTopBannerViewIntent input) {
                InRoomBannerManager inRoomBannerManager;
                IRoom iRoom;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(input, "input");
                DataCenter dataCenter = this.LIZIZ;
                Disposable disposableSubscribe = null;
                if (dataCenter != null) {
                    inRoomBannerManager = (InRoomBannerManager) dataCenter.get("data_in_room_banner_manager", (String) null);
                } else {
                    inRoomBannerManager = null;
                }
                DataCenter dataCenter2 = this.LIZIZ;
                if (dataCenter2 != null) {
                    iRoom = (IRoom) dataCenter2.get("data_room", (String) null);
                } else {
                    iRoom = null;
                }
                if (inRoomBannerManager != null) {
                    if (iRoom != null) {
                        lValueOf = Long.valueOf(iRoom.getRoomId());
                    } else {
                        lValueOf = null;
                    }
                    Observable observableLJFF = inRoomBannerManager.LJFF(0, lValueOf);
                    if (observableLJFF != null) {
                        disposableSubscribe = observableLJFF.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, iRoom, 58), 132), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, iRoom, 59), 132));
                    }
                }
                Object obj = this.LIZJ;
                if (obj instanceof MVIWidgetPresenter) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.utils.MVIWidgetPresenter<INTENT of com.bytedance.android.live.core.arch.mvi.usercase.MVIUserCase, STATE of com.bytedance.android.live.core.arch.mvi.usercase.MVIUserCase>");
                    MVIWidgetPresenter mVIWidgetPresenter = (MVIWidgetPresenter) obj;
                    if (disposableSubscribe != null) {
                        mVIWidgetPresenter.LIZIZ.add(disposableSubscribe);
                    } else {
                        mVIWidgetPresenter.getClass();
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1614900s17();
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AbstractC1614940s1B<ActivityTopBannerViewIntent, AbstractC1614710s0o>() { // from class: X.0s13
            @Override // X.InterfaceC1615150s1W
            public final void LIZ(ActivityTopBannerViewIntent input) {
                boolean zBooleanValue;
                String strValueOf;
                String strValueOf2;
                String strValueOf3;
                String strValueOf4;
                String strValueOf5;
                String str;
                String strBuild;
                IBaseUser owner;
                String idString;
                String idString2;
                Integer numValueOf;
                String serverDeviceId;
                String serverDeviceId2;
                String str2;
                String str3;
                String string;
                String string2;
                String string3;
                String str4;
                String str5;
                String str6;
                IBaseUser owner2;
                Boolean bool;
                Intrinsics.checkNotNullParameter(input, "input");
                if (input instanceof C1614870s14) {
                    C1614870s14 c1614870s14 = (C1614870s14) input;
                    String str7 = c1614870s14.LIZ;
                    DataCenter dataCenter = this.LIZIZ;
                    IRoom iRoom = null;
                    if (dataCenter != null) {
                        iRoom = (IRoom) dataCenter.get("data_room", (String) null);
                    }
                    DataCenter dataCenter2 = this.LIZIZ;
                    if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    IMiddlewareUserCenter iMiddlewareUserCenterLIZ = C1684706by.LIZ();
                    String str8 = "live_take_detail";
                    if (TextUtils.isEmpty(str7)) {
                        strBuild = "";
                    } else {
                        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                        if (!(filter instanceof IMiddlewarePageFilter)) {
                            strValueOf = "";
                            strValueOf2 = "";
                        } else {
                            if (!filter.getMap().containsKey("enter_from")) {
                                strValueOf2 = "";
                            } else {
                                strValueOf2 = String.valueOf(filter.getMap().get("enter_from"));
                            }
                            strValueOf = filter.getMap().containsKey("source") ? String.valueOf(filter.getMap().get("source")) : "";
                        }
                        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
                        if (!(filter2 instanceof IMiddlewareRoomFilter)) {
                            strValueOf3 = "";
                            strValueOf4 = "";
                            strValueOf5 = "";
                        } else {
                            if (!filter2.getMap().containsKey("anchor_id")) {
                                strValueOf3 = "";
                            } else {
                                strValueOf3 = String.valueOf(filter2.getMap().get("anchor_id"));
                            }
                            if (!filter2.getMap().containsKey("log_pb")) {
                                strValueOf4 = "";
                            } else {
                                strValueOf4 = String.valueOf(filter2.getMap().get("log_pb"));
                            }
                            strValueOf5 = filter2.getMap().containsKey("request_id") ? String.valueOf(filter2.getMap().get("request_id")) : "";
                        }
                        UrlBuilder urlBuilder = new UrlBuilder(str7);
                        if (iRoom != null) {
                            urlBuilder.addParam("room_id", iRoom.getId());
                        }
                        urlBuilder.addParam("mode", "live_room");
                        if (iRoom != null && (owner = iRoom.getOwner()) != null && (idString = owner.getIdString()) != null) {
                            urlBuilder.addParam("anchor_id", idString);
                        }
                        urlBuilder.addParam("is_anchor", String.valueOf(zBooleanValue));
                        urlBuilder.addParam("enter_from", strValueOf2);
                        urlBuilder.addParam("source_v3", strValueOf);
                        urlBuilder.addParam("anchor_id", strValueOf3);
                        urlBuilder.addParam("log_pb", strValueOf4);
                        urlBuilder.addParam("request_id", strValueOf5);
                        if (zBooleanValue) {
                            str = "live_take_detail";
                        } else {
                            str = "live_detail";
                        }
                        urlBuilder.addParam("event_page", str);
                        urlBuilder.addParam("event_belong", "live_interact");
                        strBuild = urlBuilder.build();
                    }
                    Uri.Builder builderAppendQueryParameter = Uri.parse(strBuild).buildUpon().appendQueryParameter("request_page", "top");
                    if (iRoom == null || (owner2 = iRoom.getOwner()) == null || (idString2 = owner2.getIdString()) == null) {
                        idString2 = "";
                    }
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", idString2);
                    String currentUserIdStr = iMiddlewareUserCenterLIZ.getCurrentUserIdStr();
                    if (currentUserIdStr == null) {
                        currentUserIdStr = "";
                    }
                    Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("user_id", currentUserIdStr);
                    if (iRoom != null) {
                        numValueOf = Integer.valueOf(iRoom.getRoomLayout());
                    } else {
                        numValueOf = null;
                    }
                    Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("room_layout", String.valueOf(numValueOf)).appendQueryParameter("position", "right");
                    String str9 = c1614870s14.LIZIZ;
                    if (str9 == null) {
                        str9 = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("log_id", str9);
                    IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
                    if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(iRoom)) {
                        builderAppendQueryParameter5.appendQueryParameter("room_type", "carousel");
                    }
                    String string4 = builderAppendQueryParameter5.toString();
                    DataCenter dataCenter3 = this.LIZIZ;
                    if (!TextUtils.isEmpty(string4) && dataCenter3 != null) {
                        IRoom iRoom2 = (IRoom) dataCenter3.get("data_room", (String) null);
                        boolean zBooleanValue2 = ((Boolean) dataCenter3.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
                        ILiveLogFilter filter3 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                        if (!(filter3 instanceof IMiddlewarePageFilter)) {
                            str2 = "";
                            str3 = "";
                        } else {
                            if (!filter3.getMap().containsKey("enter_from")) {
                                str3 = "";
                            } else {
                                str3 = filter3.getMap().get("enter_from");
                            }
                            str2 = filter3.getMap().containsKey("source") ? filter3.getMap().get("source") : "";
                        }
                        ILiveLogFilter filter4 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
                        if (!(filter4 instanceof IMiddlewareRoomFilter)) {
                            string = "";
                            string2 = "";
                            string3 = "";
                        } else {
                            if (!filter4.getMap().containsKey("anchor_id") || (str6 = filter4.getMap().get("anchor_id")) == null || !(str6 instanceof String)) {
                                string2 = "";
                            } else {
                                string2 = str6.toString();
                            }
                            if (!filter4.getMap().containsKey("log_pb") || (str5 = filter4.getMap().get("log_pb")) == null || !(str5 instanceof String)) {
                                string = "";
                            } else {
                                string = str5.toString();
                            }
                            string3 = (filter4.getMap().containsKey("request_id") && (str4 = filter4.getMap().get("request_id")) != null && (str4 instanceof String)) ? str4.toString() : "";
                        }
                        UrlBuilder urlBuilder2 = new UrlBuilder(string4);
                        if (iRoom2 != null) {
                            urlBuilder2.addParam("room_id", iRoom2.getId());
                            urlBuilder2.addParam("mode", "live_room");
                            if (iRoom2.getOwner() != null && TextUtils.isEmpty(iRoom2.getOwner().getIdString())) {
                                urlBuilder2.addParam("anchor_id", iRoom2.getOwner().getIdString());
                            }
                        }
                        urlBuilder2.addParam("is_anchor", String.valueOf(zBooleanValue2));
                        urlBuilder2.addParam("enter_from", str3);
                        urlBuilder2.addParam("source_v3", str2);
                        urlBuilder2.addParam("anchor_id", string2);
                        urlBuilder2.addParam("log_pb", string);
                        urlBuilder2.addParam("request_id", string3);
                        if (!zBooleanValue2) {
                            str8 = "live_detail";
                        }
                        urlBuilder2.addParam("event_page", str8);
                        urlBuilder2.addParam("event_belong", "live_interact");
                        string4 = urlBuilder2.build();
                    }
                    Intrinsics.checkNotNullExpressionValue(string4, "getTopLeftBannerUrl(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("finalUrl=");
                    sb.append(string4);
                    ALogger.i("tag_banner_TOP", StringBuilderCache.release(sb));
                    LIZIZ(new C1614750s0s(str7, string4));
                    C04QF c04qfLJI = C936980aNh.LJI();
                    String str10 = "0";
                    long roomId = 0;
                    if (c04qfLJI != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (iRoom != null) {
                            roomId = iRoom.getRoomId();
                        }
                        linkedHashMap.put("room_id", String.valueOf(roomId));
                        Object obj = c1614870s14.LIZIZ;
                        if (obj == null) {
                            obj = -1;
                        }
                        linkedHashMap.put("log_id", obj.toString());
                        linkedHashMap.put("position", "right");
                        String currentUserIdStr2 = iMiddlewareUserCenterLIZ.getCurrentUserIdStr();
                        if (currentUserIdStr2 == null) {
                            currentUserIdStr2 = "";
                        }
                        linkedHashMap.put("user_id", currentUserIdStr2);
                        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                        if (iMiddleWareHostContext != null && (serverDeviceId2 = iMiddleWareHostContext.getServerDeviceId()) != null) {
                            str10 = serverDeviceId2;
                        }
                        linkedHashMap.put("did", str10);
                        c04qfLJI.sendLog("livesdk_live_banner_show_verify", linkedHashMap, new Object[0]);
                        return;
                    }
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (iRoom != null) {
                        roomId = iRoom.getRoomId();
                    }
                    linkedHashMap2.put("room_id", String.valueOf(roomId));
                    Object obj2 = c1614870s14.LIZIZ;
                    if (obj2 == null) {
                        obj2 = -1;
                    }
                    linkedHashMap2.put("log_id", obj2.toString());
                    linkedHashMap2.put("position", "right");
                    String currentUserIdStr3 = iMiddlewareUserCenterLIZ.getCurrentUserIdStr();
                    if (currentUserIdStr3 == null) {
                        currentUserIdStr3 = "";
                    }
                    linkedHashMap2.put("user_id", currentUserIdStr3);
                    IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                    if (iMiddleWareHostContext2 != null && (serverDeviceId = iMiddleWareHostContext2.getServerDeviceId()) != null) {
                        str10 = serverDeviceId;
                    }
                    linkedHashMap2.put("did", str10);
                    middlewareLiveLoggerInst.sendLog("livesdk_live_banner_show_verify", linkedHashMap2, new Object[0]);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Integer.valueOf(R.id._1fm_res_0x7f0ab2a2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1623220sEX();
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1620960sAt();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1621330sBU();
    }

    public static final Object invoke$78(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ArrayNode__ProtoDecoder.Companion.getClass();
        return ArrayNode__ProtoDecoder.META;
    }

    public static final Object invoke$79(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        BinaryNode__ProtoDecoder.Companion.getClass();
        return BinaryNode__ProtoDecoder.META;
    }

    public static final Object invoke$80(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        BoolNode__ProtoDecoder.Companion.getClass();
        return BoolNode__ProtoDecoder.META;
    }

    public static final Object invoke$81(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        CallNode__ProtoDecoder.Companion.getClass();
        return CallNode__ProtoDecoder.META;
    }

    public static final Object invoke$82(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ConditionNode__ProtoDecoder.Companion.getClass();
        return ConditionNode__ProtoDecoder.META;
    }

    public static final Object invoke$83(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        DoubleNode__ProtoDecoder.Companion.getClass();
        return DoubleNode__ProtoDecoder.META;
    }

    public static final Object invoke$84(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        IdentifierNode__ProtoDecoder.Companion.getClass();
        return IdentifierNode__ProtoDecoder.META;
    }

    public static final Object invoke$85(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Int64Node__ProtoDecoder.Companion.getClass();
        return Int64Node__ProtoDecoder.META;
    }

    public static final Object invoke$86(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        MapNode__ProtoDecoder.Companion.getClass();
        return MapNode__ProtoDecoder.META;
    }

    public static final Object invoke$87(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        PairNode__ProtoDecoder.Companion.getClass();
        return PairNode__ProtoDecoder.META;
    }

    public static final Object invoke$88(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        StringNode__ProtoDecoder.Companion.getClass();
        return StringNode__ProtoDecoder.META;
    }

    public static final Object invoke$89(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        UnaryNode__ProtoDecoder.Companion.getClass();
        return UnaryNode__ProtoDecoder.META;
    }

    public static final Object invoke$90(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$91(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$92(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$93(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$94(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$95(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        IdentifierNode__ProtoDecoder.Companion.getClass();
        return IdentifierNode__ProtoDecoder.META;
    }

    public static final Object invoke$96(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$97(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$98(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ASTNode__ProtoDecoder.Companion.getClass();
        return ASTNode__ProtoDecoder.META;
    }

    public static final Object invoke$99(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        FeatureValue__ProtoDecoder.Companion.getClass();
        return FeatureValue__ProtoDecoder.META;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C1646440spz.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C1646440spz.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Float.valueOf(C1641050shI.LIZ(-37));
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Float.valueOf(C1641050shI.LIZ(-39));
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Float.valueOf(C1641050shI.LIZ(-42));
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(GiftPreloadSettingsKt.LIZ().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (C1649970svg) C1646420spx.LJJJJ.getValue(null, C1646420spx.LIZ[42]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C21201217rD.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C21201217rD.LIZJ().getAsyncRequestAssets());
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C1646760sqV.LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        C21198317qk.LIZIZ("已切换为“主播面板”", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        C21198317qk.LIZIZ("开启失败", 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C21201217rD.LIZJ().getCancelWriteSp());
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((AssetsService) C1486800ogV.LIZ(AssetsService.class)).s);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C21201217rD.LJ().getGiftImageOpt());
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (AssetsService) C1486800ogV.LIZ(AssetsService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        C21201417rF.LIZ.getClass();
        return Boolean.valueOf(C21201417rF.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C21201217rD.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (C1642370sjQ) C1646440spz.LJL.getValue(null, C1646440spz.LIZ[74]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (C1642370sjQ) C1646440spz.LJL.getValue(null, C1646440spz.LIZ[74]);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (InterfaceC1643650slU) C658270Pl8.LIZ(InterfaceC1643650slU.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C21201217rD.LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((IHighlightService) ServiceManager.LJIIJ(IHighlightService.class)).createHighlightContext();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SSettingKey<C1608930rrU>() { // from class: X.0rrO
            {
                new C1608930rrU();
                new C1608930rrU();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1611310rvK>() { // from class: X.0rvJ
            {
                new C1611310rvK();
                new C1611310rvK();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1610960rul>() { // from class: X.0rvI
            {
                new C1610960rul();
                new C1610960rul();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$280(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1594220rTl(true, false, C1587840rJT.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$282(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1591090rOi>() { // from class: X.0rOs
            {
                new C1591090rOi();
                new C1591090rOi();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$283(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1589890rMm>() { // from class: X.0rMn
            {
                new C1589890rMm();
                new C1589890rMm();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$284(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1592540rR3>() { // from class: X.0rQW
            {
                C1592550rR4.LIZ();
                C1592550rR4.LIZ();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$285(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1592360rQl>() { // from class: X.0rQY
            {
                new C1592360rQl();
                new C1592360rQl();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$286(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1592220rQX.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$287(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C470590IQs>() { // from class: X.0rQm
            {
                boolean z = false;
                int i = 3;
                int i2 = 2;
                boolean z2 = true;
                int i3 = 10;
                new Object(z, i, i, i2, i2, i, i, z2, i3, LiveAudienceAvatarConfig.DEFAULT) { // from class: X.0IQs

                    @SerializedName("enable")
                    public final boolean LIZ;

                    @SerializedName("scroll_msg_count_floor")
                    public final int LIZIZ;

                    @SerializedName("scroll_msg_count_upper")
                    public final int LIZJ;

                    @SerializedName("scroll_times_floor")
                    public final int LIZLLL;

                    @SerializedName("scroll_times_upper")
                    public final int LJ;

                    @SerializedName("fold_times_floor")
                    public final int LJFF;

                    @SerializedName("fold_times_upper")
                    public final int LJI;

                    @SerializedName("discard_delay_msg_enable")
                    public final boolean LJII;

                    @SerializedName("discard_delay_msg_time_sec")
                    public final int LJIIIIZZ;

                    @SerializedName("monitor_tag")
                    public final String LJIIIZ;

                    public final Object[] LIZ() {
                        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C470590IQs) {
                            return CheckNpe.checkEqual(((C470590IQs) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("PublicScreenUpdateHotOptConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(monitorTag, "monitorTag");
                        this.LIZ = z;
                        this.LIZIZ = i;
                        this.LIZJ = i;
                        this.LIZLLL = i2;
                        this.LJ = i2;
                        this.LJFF = i;
                        this.LJI = i;
                        this.LJII = z2;
                        this.LJIIIIZZ = i3;
                        this.LJIIIZ = monitorTag;
                    }
                };
                new Object(z, i, i, i2, i2, i, i, z2, i3, LiveAudienceAvatarConfig.DEFAULT) { // from class: X.0IQs

                    @SerializedName("enable")
                    public final boolean LIZ;

                    @SerializedName("scroll_msg_count_floor")
                    public final int LIZIZ;

                    @SerializedName("scroll_msg_count_upper")
                    public final int LIZJ;

                    @SerializedName("scroll_times_floor")
                    public final int LIZLLL;

                    @SerializedName("scroll_times_upper")
                    public final int LJ;

                    @SerializedName("fold_times_floor")
                    public final int LJFF;

                    @SerializedName("fold_times_upper")
                    public final int LJI;

                    @SerializedName("discard_delay_msg_enable")
                    public final boolean LJII;

                    @SerializedName("discard_delay_msg_time_sec")
                    public final int LJIIIIZZ;

                    @SerializedName("monitor_tag")
                    public final String LJIIIZ;

                    public final Object[] LIZ() {
                        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C470590IQs) {
                            return CheckNpe.checkEqual(((C470590IQs) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("PublicScreenUpdateHotOptConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
                    }

                    {
                        Intrinsics.checkNotNullParameter(monitorTag, "monitorTag");
                        this.LIZ = z;
                        this.LIZIZ = i;
                        this.LIZJ = i;
                        this.LIZLLL = i2;
                        this.LJ = i2;
                        this.LJFF = i;
                        this.LJI = i;
                        this.LJII = z2;
                        this.LJIIIIZZ = i3;
                        this.LJIIIZ = monitorTag;
                    }
                };
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$290(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1589860rMj>() { // from class: X.0rQZ
            {
                new C1589860rMj();
                new C1589860rMj();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$291(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1589860rMj>() { // from class: X.0rQa
            {
                new C1589860rMj();
                new C1589860rMj();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$292(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1592420rQr>() { // from class: X.0rQq
            {
                new C1592420rQr();
                new C1592420rQr();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$293(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1593820rT7>() { // from class: X.0rQb
            {
                new C1593820rT7();
                new C1593820rT7();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$294(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590390rNa>() { // from class: X.0rQc
            {
                new C1590390rNa();
                new C1590390rNa();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$295(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590390rNa>() { // from class: X.0rQd
            {
                new C1590390rNa();
                new C1590390rNa();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$296(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590310rNS>() { // from class: X.0rQe
            {
                new C1590310rNS();
                new C1590310rNS();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$297(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590310rNS>() { // from class: X.0rQf
            {
                new C1590310rNS();
                new C1590310rNS();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$298(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590400rNb>() { // from class: X.0rQg
            {
                new C1590400rNb();
                new C1590400rNb();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$299(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590400rNb>() { // from class: X.0rQh
            {
                new C1590400rNb();
                new C1590400rNb();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1610980run>() { // from class: X.0rvE
            {
                new C1610980run();
                new C1610980run();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$301(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1592530rR2>() { // from class: X.0rQi
            {
                new C1592530rR2();
                new C1592530rR2();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$308(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<PSHighlightCommentTopicConfig>() { // from class: X.0rUS
            {
                new PSHighlightCommentTopicConfig();
                new PSHighlightCommentTopicConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$309(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<PSHighlightCommonConfig>() { // from class: X.0rTj
            {
                new PSHighlightCommonConfig();
                new PSHighlightCommonConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (IPerfBalanceService) ServiceManager.getService(IPerfBalanceService.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$312(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<FrequentChatConfig>() { // from class: X.0r3I
            {
                new FrequentChatConfig();
                new FrequentChatConfig();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$315(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        int iLIZJ = CommonAudienceWidthAdjustStrategy.LIZJ;
        if (iLIZJ == 0) {
            iLIZJ = C1621630sBy.LIZJ(12.0f);
        }
        return Integer.valueOf(iLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$316(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Integer.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b9e) + PadGameAudienceHeightPublicScreenAdjustStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$317(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Integer.valueOf(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b95) + PadGameAudienceHeightPublicScreenAdjustStrategy.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$319(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Integer.valueOf(C1621630sBy.LIZJ(PublicScreenABHelper.LJII().LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1621310sBS>() { // from class: X.0sBT
            {
                new C1621310sBS();
                new C1621310sBS();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$320(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Integer.valueOf(C1621630sBy.LIZJ(PublicScreenABHelper.LJII().LIZJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$322(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new AsyncLayoutInflater(C1621630sBy.LJI());
    }

    public static /* bridge */ /* synthetic */ Object invoke$323(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$325(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$326(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$327(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor();
    }

    public static /* bridge */ /* synthetic */ Object invoke$334(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return PathInterpolatorCompat.create(0.0f, 0.3f, 0.58f, 1.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1605440rlr() { // from class: X.0rlu
            @Override // X.InterfaceC1605440rlr
            public final boolean LIZ(C1605450rls params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZJ == null && params.LIZ == 1) {
                    return true;
                }
                return false;
            }
        });
        arrayList.add(new InterfaceC1605440rlr() { // from class: X.0rlt
            @Override // X.InterfaceC1605440rlr
            public final boolean LIZ(C1605450rls params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZJ == null && params.LIZIZ == 0) {
                    return true;
                }
                return false;
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$345(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new PriorityQueue(2, new Comparator() { // from class: X.0rZK
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                C1597680rZL c1597680rZL = (C1597680rZL) obj;
                C1597680rZL c1597680rZL2 = (C1597680rZL) obj2;
                int priority = c1597680rZL.LIZ.getType().getPriority() - c1597680rZL2.LIZ.getType().getPriority();
                if (priority > 0) {
                    return -1;
                }
                if (priority == 0) {
                    return (int) (c1597680rZL.LIZIZ - c1597680rZL2.LIZIZ);
                }
                return 1;
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$346(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ALogger.d("LikeEggImagePickerDialog", "request permission denied, launch fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$347(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ALogger.i("LikeEggView", "enter animation end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$348(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ALogger.d("LikeEggHelper", "permission denied, save fail");
        ToastUtil.centerToast("图片保存失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$349(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590190rNG>() { // from class: X.0rNU
            {
                new C1590190rNG();
                new C1590190rNG();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$350(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1590180rNF>() { // from class: X.0rNV
            {
                new C1590180rNF();
                new C1590180rNF();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$351(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        final LiveRichContentConfig liveRichContentConfig = new LiveRichContentConfig();
        return new InterfaceC1589240rLj(liveRichContentConfig) { // from class: X.0rW5
            public final SpanRendClient LIZ;
            public final InterfaceC1595700rW9 LIZIZ;

            @Override // X.InterfaceC1589240rLj
            public final SpanRendClient LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1589240rLj
            public final InterfaceC1595700rW9 config() {
                return this.LIZIZ;
            }

            {
                Intrinsics.checkNotNullParameter(liveRichContentConfig, "config");
                this.LIZIZ = liveRichContentConfig;
                C1595670rW6 c1595670rW6 = new C1595670rW6(liveRichContentConfig.LIZ);
                this.LIZ = new SpanRendClient(liveRichContentConfig, new C1595690rW8(liveRichContentConfig, c1595670rW6), c1595670rW6);
                InterfaceC1595950rWY interfaceC1595950rWY = c1595670rW6.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEngineInit, engine is ");
                sb.append(hashCode());
                sb.append(" content renders is [");
                Map<Class<? extends InterfaceC1589480rM7>, InterfaceC1593020rRp<? extends InterfaceC1589480rM7>> mapLIZJ = liveRichContentConfig.LIZJ();
                ArrayList arrayList = new ArrayList(mapLIZJ.size());
                for (Map.Entry<Class<? extends InterfaceC1589480rM7>, InterfaceC1593020rRp<? extends InterfaceC1589480rM7>> entry : mapLIZJ.entrySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(entry.getKey().getSimpleName());
                    sb2.append(':');
                    sb2.append(entry.getValue().getClass().getSimpleName());
                    arrayList.add(StringBuilderCache.release(sb2));
                }
                String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
                Intrinsics.checkNotNullExpressionValue(strJoin, "TextUtils.join(\",\", getC…s.simpleName}\"\n        })");
                sb.append(strJoin);
                sb.append("],");
                sb.append(" resource loaders is [");
                Map<Class<? extends C039O>, InterfaceC1595940rWX<? extends C039O>> mapLIZIZ = this.LIZIZ.LIZIZ();
                ArrayList arrayList2 = new ArrayList(mapLIZIZ.size());
                for (Map.Entry<Class<? extends C039O>, InterfaceC1595940rWX<? extends C039O>> entry2 : mapLIZIZ.entrySet()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(entry2.getKey().getSimpleName());
                    sb3.append(':');
                    sb3.append(entry2.getValue().getClass().getSimpleName());
                    arrayList2.add(StringBuilderCache.release(sb3));
                }
                String strJoin2 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2);
                Intrinsics.checkNotNullExpressionValue(strJoin2, "TextUtils.join(\",\", getR…s.simpleName}\"\n        })");
                sb.append(strJoin2);
                sb.append("],");
                sb.append(" span processors is [");
                List<InterfaceC1593040rRr> listLIZ = this.LIZIZ.LIZ();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().getClass().getSimpleName());
                }
                String strJoin3 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList3);
                Intrinsics.checkNotNullExpressionValue(strJoin3, "TextUtils.join(\",\", getS…ass.simpleName\n        })");
                sb.append(strJoin3);
                sb.append(']');
                interfaceC1595950rWY.LIZ(StringBuilderCache.release(sb));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$353(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1603060ri1>() { // from class: X.0ri3
            {
                new C1603060ri1();
                new C1603060ri1();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$354(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new SettingKey<C1603050ri0>() { // from class: X.0ri2
            {
                new C1603050ri0();
                new C1603050ri0();
            }
        }.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$372(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(!C1589730rMW.LIZIZ().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$373(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(!C1589730rMW.LIZIZ().LJFF());
    }

    public static /* bridge */ /* synthetic */ Object invoke$374(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(!C1589730rMW.LIZIZ().LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$375(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(!C1589730rMW.LIZIZ().LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$389(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return new C1602310rgo(false, 3, 1.0f, 1.0f, 80.0f);
    }

    public static /* bridge */ /* synthetic */ Object invoke$419(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((InterfaceC1636390sZm) C1486800ogV.LIZ(InterfaceC1636390sZm.class)).mo306getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$421(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$423(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RevRoomServiceImpl.e.getClass();
        return RevRoomServiceImpl.h.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$424(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        RevRoomServiceImpl.e.getClass();
        return RevRoomServiceImpl.g.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$425(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1622970sE8.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$430(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return (IBadger) com.bytedance.news.common.service.manager.ServiceManager.getService(IBadger.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC1614020rzh() { // from class: X.0rze
            @Override // X.InterfaceC1614020rzh
            public final boolean LIZ(C1614000rzf params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZJ == null && params.LIZ == 1) {
                    return true;
                }
                return false;
            }
        });
        arrayList.add(new InterfaceC1614020rzh() { // from class: X.0rzd
            @Override // X.InterfaceC1614020rzh
            public final boolean LIZ(C1614000rzf params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.LIZJ == null && params.LIZIZ == 0) {
                    return true;
                }
                return false;
            }
        });
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).getAssetsManager();
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        new AbstractC1614710s0o() { // from class: X.0s0c
            public final String LIZ = "start";

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1614590s0c) && Intrinsics.areEqual(this.LIZ, ((C1614590s0c) obj).LIZ);
            }

            public final int hashCode() {
                String str = this.LIZ;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InitViewState(source=");
                sb.append(this.LIZ);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        };
        return new C1614930s1A();
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return C1622970sE8.LIZ.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(ImagePipelineFactory.getInstance().getCustomImageBufferedDiskCacheMap().containsKey("live_gift_fresco_cache"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1644110smE.LIZLLL.getValue(null, C1644110smE.LIZ[2])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646450sq0.LJJLIIIJL.getValue(null, C1646450sq0.LIZ[63])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646450sq0.LJJLIIIJLJLI.getValue(null, C1646450sq0.LIZ[64])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService().Fc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftListRepo giftListRepo = GiftListRepo.LIZ;
        giftListRepo.getClass();
        return Boolean.valueOf(((Boolean) GiftListRepo.LJFF.getValue(giftListRepo, GiftListRepo.LIZIZ[0])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftListRepo giftListRepo = GiftListRepo.LIZ;
        giftListRepo.getClass();
        return Boolean.valueOf(((Boolean) GiftListRepo.LJII.getValue(giftListRepo, GiftListRepo.LIZIZ[1])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1620970sAu[]{new InterfaceC1620970sAu() { // from class: X.0sB9
            public static final C1621160sBD LIZIZ = C1621160sBD.LIZ;

            @Override // X.InterfaceC1620970sAu
            public final AbstractC1621150sBC getType() {
                return LIZIZ;
            }

            @Override // X.InterfaceC1620970sAu
            public final C1620930sAq LIZ(int i) {
                if (i != 11 && i != 12) {
                    return null;
                }
                return new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P0);
            }
        }, new InterfaceC1620970sAu() { // from class: X.0sB4
            public static final C1621170sBE LIZIZ = C1621170sBE.LIZ;

            @Override // X.InterfaceC1620970sAu
            public final AbstractC1621150sBC getType() {
                return LIZIZ;
            }

            @Override // X.InterfaceC1620970sAu
            public final C1620930sAq LIZ(int i) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P2);
                    }
                    return new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P1);
                }
                return new C1620930sAq(LivePerfBizType.Degrade, LivePerfBizLevel.P0);
            }
        }, new InterfaceC1620970sAu() { // from class: X.0sB5
            public static final C1621170sBE LIZIZ = C1621170sBE.LIZ;

            @Override // X.InterfaceC1620970sAu
            public final AbstractC1621150sBC getType() {
                return LIZIZ;
            }

            @Override // X.InterfaceC1620970sAu
            public final C1620930sAq LIZ(int i) {
                if (i == 0) {
                    return new C1620930sAq(LivePerfBizType.Normal, LivePerfBizLevel.Default);
                }
                return null;
            }
        }, new InterfaceC1620970sAu() { // from class: X.0sBB
            public static final C1621170sBE LIZIZ = C1621170sBE.LIZ;

            @Override // X.InterfaceC1620970sAu
            public final C1620930sAq LIZ(int i) {
                return null;
            }

            @Override // X.InterfaceC1620970sAu
            public final AbstractC1621150sBC getType() {
                return LIZIZ;
            }
        }});
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646460sq1.LJIILLIIL.getValue(null, C1646460sq1.LIZ[14])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646450sq0.LJJIIZI.getValue(null, C1646450sq0.LIZ[30])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646450sq0.LJJIIZ.getValue(null, C1646450sq0.LIZ[29])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646450sq0.LJJIJIIJIL.getValue(null, C1646450sq0.LIZ[33])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1640800sgt.LJIJJ.getValue(null, C1640800sgt.LIZ[19])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1646420spx.LJIJJLI.getValue(null, C1646420spx.LIZ[20])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(((Boolean) C1641900sif.LIZIZ.getValue(null, C1641900sif.LIZ[0])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        giftImageLoader.getClass();
        return Boolean.valueOf(((Boolean) GiftImageLoader.LJ.getValue(giftImageLoader, GiftImageLoader.LIZIZ[2])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        giftImageLoader.getClass();
        return Integer.valueOf(((Number) GiftImageLoader.LIZJ.getValue(giftImageLoader, GiftImageLoader.LIZIZ[0])).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        giftImageLoader.getClass();
        return Boolean.valueOf(((Boolean) GiftImageLoader.LJFF.getValue(giftImageLoader, GiftImageLoader.LIZIZ[3])).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftImageLoader giftImageLoader = GiftImageLoader.LIZ;
        giftImageLoader.getClass();
        return Integer.valueOf(((Number) GiftImageLoader.LIZLLL.getValue(giftImageLoader, GiftImageLoader.LIZIZ[1])).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        boolean zQR0;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            zQR0 = interfaceC1640640sgd.QR0();
        } else {
            zQR0 = false;
        }
        return Boolean.valueOf(zQR0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(PerformerBox.TYPE, C1621170sBE.LIZ), TuplesKt.to("battery", C1621160sBD.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$288(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Float.valueOf(C1592480rQx.LIZ.getValue().LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$289(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(C1592480rQx.LIZ.getValue().LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$300(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Integer.valueOf(C1621630sBy.LIZJ(C1592340rQj.LIZ.getValue().LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$318(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        int i;
        if (C1593840rT9.LIZ.getValue().booleanValue()) {
            i = PublicScreenStyleHelper.LIZ;
        } else {
            i = -10086;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$356(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        InterfaceC1591810rPs roomDataContext = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
        }
        return new C1587810rJQ(roomDataContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$357(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        InterfaceC1591810rPs roomDataContext = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
        }
        return new C1587900rJZ(roomDataContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$358(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e10, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$359(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e25, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$360(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e13, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$361(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e12, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$362(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e15, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$363(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e14, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$364(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e16, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$365(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e81, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$366(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e17, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$367(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e5c, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$368(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e81, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$369(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e19, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$370(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e11, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$371(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d3e5c, (ViewGroup) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        int iIntValue;
        Integer numLJ = C06XN.LIZ.getValue().LJ();
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 12;
        }
        return Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(iIntValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ALogger.i("NewToolbarLog", "CheckManager clear");
        ToolbarComponentCheckManager.LIZLLL.clear();
        ToolbarComponentCheckManager.LIZJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        ALogger.i("NewToolbarLog", "CheckManager clear check list");
        ToolbarComponentCheckManager.LIZLLL.clear();
        ToolbarComponentCheckManager.LJ.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        return Boolean.valueOf(ImagePipelineFactory.getInstance().getCustomImageBufferedDiskCacheMap().containsKey("live_multi_player_scene_fresco_cache"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        GiftPanelPreloadView.Companion.getClass();
        Iterator<T> it = GiftPanelPreloadView.allViews$delegate.getValue().iterator();
        int count = 0;
        while (it.hasNext()) {
            count += ((GiftPanelPreloadView) it.next()).getCount();
        }
        return Integer.valueOf(count);
    }

    public static /* bridge */ /* synthetic */ Object invoke$331(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Keyframe keyframeOfInt = Keyframe.ofInt(1.0f, 0);
        keyframeOfInt.setInterpolator(LikeAnimUtil.LIZIZ());
        return PropertyValuesHolder.ofKeyframe("iconAlpha", Keyframe.ofInt(0.0f, 39), Keyframe.ofInt(0.75f, 39), keyframeOfInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$333(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Keyframe keyframeOfInt = Keyframe.ofInt(1.0f, 0);
        keyframeOfInt.setInterpolator(LikeAnimUtil.LIZIZ());
        return PropertyValuesHolder.ofKeyframe("iconAlpha", Keyframe.ofInt(0.0f, 75), Keyframe.ofInt(0.75f, 75), keyframeOfInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$335(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.1f, 1.15f);
        keyframeOfFloat.setInterpolator(LikeAnimUtil.LIZ());
        return PropertyValuesHolder.ofKeyframe("self1", Keyframe.ofFloat(0.0f, 0.0f), keyframeOfFloat, Keyframe.ofFloat(1.0f, 1.15f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$336(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.15f, 1.0f);
        keyframeOfFloat.setInterpolator(LikeAnimUtil.LIZ());
        return PropertyValuesHolder.ofKeyframe("self2", Keyframe.ofFloat(0.0f, 1.15f), Keyframe.ofFloat(0.1f, 1.15f), keyframeOfFloat, Keyframe.ofFloat(1.0f, 1.0f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$337(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Keyframe keyframeOfInt = Keyframe.ofInt(1.0f, 0);
        keyframeOfInt.setInterpolator(LikeAnimUtil.LIZ());
        return PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofInt(0.0f, 255), Keyframe.ofInt(0.61538464f, 255), keyframeOfInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$390(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        C1602350rgs value = C1602360rgt.LIZ.getValue();
        Intrinsics.checkNotNull(value);
        int iLIZLLL = value.LIZLLL();
        int i = 1;
        if (iLIZLLL != 0) {
            if (iLIZLLL != 1) {
                i = 3;
                if (iLIZLLL != 2 && iLIZLLL == 3) {
                    i = 4;
                }
            } else {
                i = 2;
            }
        }
        return new C1602310rgo(false, i, C1602340rgr.LIZJ(value), C1602340rgr.LIZIZ(value), C1602340rgr.LIZ(value));
    }

    public static /* bridge */ /* synthetic */ Object invoke$338(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.23076923f, 1.5f);
        keyframeOfFloat.setInterpolator(LikeAnimUtil.LIZ());
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.46153846f, 1.35f);
        keyframeOfFloat2.setInterpolator(LikeAnimUtil.LIZ());
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.61538464f, 1.35f);
        keyframeOfFloat3.setInterpolator(LikeAnimUtil.LIZ());
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(1.0f, 2.3f);
        keyframeOfFloat4.setInterpolator(LikeAnimUtil.LIZ());
        return PropertyValuesHolder.ofKeyframe("scale", Keyframe.ofFloat(0.0f, 0.0f), keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS330S0000000_32 aFLambdaS330S0000000_32) {
        List listMutableListOf;
        if (C1646760sqV.LIZ()) {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(GiftPanelPreloadView.GiftOnlineReceiverView, GiftPanelPreloadView.GiftOnlineReceiverViewOld, GiftPanelPreloadView.GroupLiveView, GiftPanelPreloadView.GiftComboView, GiftPanelPreloadView.ComboViewOpt, GiftPanelPreloadView.GiftVerticalListView, GiftPanelPreloadView.GiftTabView, GiftPanelPreloadView.GiftRechargeView, GiftPanelPreloadView.GiftGroupTopView, GiftPanelPreloadView.GiftMinorsNoticeView, GiftPanelPreloadView.VerticalPageItem, GiftPanelPreloadView.TabViewHolder, GiftPanelPreloadView.GridViewHolderItem, GiftPanelPreloadView.TopicViewPageItem);
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(GiftPanelPreloadView.GiftOnlineReceiverView, GiftPanelPreloadView.GiftOnlineReceiverViewOld, GiftPanelPreloadView.GroupLiveView, GiftPanelPreloadView.GiftComboView, GiftPanelPreloadView.ComboViewOpt, GiftPanelPreloadView.GiftVerticalListView, GiftPanelPreloadView.GiftTabView, GiftPanelPreloadView.GiftRechargeView, GiftPanelPreloadView.GiftTopView, GiftPanelPreloadView.GiftActivityTopView, GiftPanelPreloadView.GiftCustomBarTopView, GiftPanelPreloadView.GiftDetailTopView, GiftPanelPreloadView.GiftDIYTopView, GiftPanelPreloadView.GiftGroupTopView, GiftPanelPreloadView.GiftLynxGrowthTouchView, GiftPanelPreloadView.GiftMarketingTopView, GiftPanelPreloadView.GiftMinorsNoticeView, GiftPanelPreloadView.GiftSeriesTopView, GiftPanelPreloadView.GiftBuffCardTopView, GiftPanelPreloadView.GiftLynxCarnivalTopView, GiftPanelPreloadView.GiftDefaultTopView, GiftPanelPreloadView.VerticalPageItem, GiftPanelPreloadView.TabViewHolder, GiftPanelPreloadView.GridViewHolderItem, GiftPanelPreloadView.TopicViewPageItem);
        }
        if (C1646760sqV.LIZLLL()) {
            listMutableListOf.remove(GiftPanelPreloadView.GiftRechargeView);
            listMutableListOf.remove(GiftPanelPreloadView.GiftMinorsNoticeView);
        }
        if (C1646760sqV.LJI()) {
            listMutableListOf.remove(GiftPanelPreloadView.TopicViewPageItem);
        }
        if (C1646760sqV.LIZIZ()) {
            listMutableListOf.add(listMutableListOf.indexOf(GiftPanelPreloadView.TabViewHolder) + 1, GiftPanelPreloadView.GiftSearchView);
            listMutableListOf.add(GiftPanelPreloadView.GiftGuideViewHolderItem);
        }
        if (C1646420spx.LJIIIIZZ().LIZIZ()) {
            listMutableListOf.add(GiftPanelPreloadView.GiftMostlyUsedHeaderViewHolderItem);
        }
        return listMutableListOf;
    }
}
