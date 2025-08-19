package kotlin.jvm.internal;

import X.AbstractC912750Zkc;
import X.AbstractC915910Zpi;
import X.AbstractC933230aHe;
import X.C08EE;
import X.C09E0;
import X.C0ZPF;
import X.C0ZTD;
import X.C0ZX9;
import X.C1119570f8C;
import X.C1290240jZT;
import X.C12M5;
import X.C1428350nAE;
import X.C1443580nYn;
import X.C1485580oeX;
import X.C1620950sAs;
import X.C18485075s;
import X.C1906107Rw;
import X.C1EWD;
import X.C1EWF;
import X.C21083087q;
import X.C21248617yr;
import X.C274780Aj3;
import X.C288390BBy;
import X.C289910BHu;
import X.C651402Zh;
import X.C780460Ucj;
import X.C858630XfW;
import X.C903390ZPi;
import X.C905050ZVs;
import X.C912690ZkW;
import X.C912740Zkb;
import X.C917180Zrl;
import X.C917670ZsY;
import X.C919960ZwF;
import X.C922990a18;
import X.C923480a1v;
import X.C932530aGW;
import X.C932770aGu;
import X.C933920aIl;
import X.C936980aNh;
import X.C937060aNp;
import X.C937920aPD;
import X.C941030aUE;
import X.C942450aWW;
import X.C943640aYR;
import X.C944660aa5;
import X.C944710aaA;
import X.C948570agO;
import X.C948680agZ;
import X.C948690aga;
import X.C948750agg;
import X.C948770agi;
import X.C948920agx;
import X.C949870aiU;
import X.C950080aip;
import X.C950170aiy;
import X.C950190aj0;
import X.C955810as4;
import X.InterfaceC908870ZeM;
import X.InterfaceC912590ZkM;
import X.InterfaceC937080aNr;
import X.InterfaceC953800aop;
import X.InterfaceC955170ar2;
import X.InterfaceC955770as0;
import Y.ACallableS114S0200000_19;
import Y.AConsumerS109S0100000_22;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.ComponentsPaidLivePaidLiveInfoKt;
import com.bytedance.android.dynamic.VIDEO_TYPE;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.UploadImageFeatureException;
import com.bytedance.android.live.ai.impl.services.scheduling.AnchorAiService;
import com.bytedance.android.live.ai.impl.services.scheduling.ServiceConfigurationProvider;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LIVE_FEATURE_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.impl.logInterceptor.PreviewFeedFeatureInterceptor;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.network.impl.handler.RoomParamHandler;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.service.preinflate.ViewPools;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import com.bytedance.android.livesdk.chatroom.previewcard.PreviewCardConditionMonitor;
import com.bytedance.android.livesdk.chatroom.previewtabrecom.PreviewExitGuideCondition;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.utils.LiveBgPlayUtil;
import com.bytedance.android.livesdk.config.LIVE_REAL_TIME_CHORUS_PREVIEW_BG_URL;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.player.effect.LivePlayerEffectModelProvider;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.android.livesdkapi.depend.model.live.ECPreviewExtendAreaExtra;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.gamestickerv2.config.SizeMode;
import com.bytedance.android.livesdkapi.service.ILiveCellularService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.impl.feed.LiveHostDislikeUtils;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.rts.foundation.Promise;
import com.bytedance.rts.foundation.RTSStringKt;
import com.bytedance.salamander.anniex.AnniexRedirectAnnieXRedirectImplProcessorKt;
import com.bytedance.salamander.endlive.ShowRecommendHeight;
import com.bytedance.salamander.endlive.TitleStatus;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.TypeParams;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterFrequencyControlManager;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.api.LiveDislikeApi;
import com.ss.android.ugc.aweme.feed.viewholder.DetailAdLiveViewHolder;
import com.ss.android.ugc.aweme.feed.viewholder.FeedVoipShareLiveViewHolder;
import com.ss.android.ugc.aweme.feed.widget.PreviewReplaceViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.LiveMiddleLayerInit;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.cache.LiveCacheManager;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService;
import com.ss.android.ugc.aweme.live.hostbusiness.SmoothEnterCache;
import com.ss.android.ugc.aweme.live.init.LiveHostInitExecutor;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class AFLambdaS380S0000000_22 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(258);
    public final int $t;

    public static AFLambdaS380S0000000_22 get$arr$(int i) {
        AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = (AFLambdaS380S0000000_22) arr$.get(i);
        if (aFLambdaS380S0000000_22 != null) {
            return aFLambdaS380S0000000_22;
        }
        arr$.compareAndSet(i, null, new AFLambdaS380S0000000_22(i));
        return (AFLambdaS380S0000000_22) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS380S0000000_22(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object res) {
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        SmoothEnterCache.LIZIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.e("LiveLightFeedbackWidget", "show feedback page fail on anim start", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.d("FeedbackSubmitError", "GlobalQuestion");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.d("FeedbackSubmitError", "LargePreviewQuestion");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.d("FeedbackSubmitError", "RoomQuestion");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C948750agg item = (C948750agg) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        String strLJ = item.LJ();
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.d("FeedbackSubmitError", "SmallPreviewQuestion");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        MergeDataContext it = (MergeDataContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setDiggWidget(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C948750agg item = (C948750agg) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        String strLJ = item.LJ();
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getAllocationByteCount());
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List list = (List) obj;
        if (list != null) {
            LivePlayerEffectModelProvider.LIZ("coldLaunch", list);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        IFollowPair it = (IFollowPair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getFollowStatus());
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        KVData it = (KVData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        TapEvent e = (TapEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        TitleStatus titleStatus = (TitleStatus) obj;
        Intrinsics.checkNotNullParameter(titleStatus, "titleStatus");
        return TitleStatus.Animation;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        TitleStatus titleStatus = (TitleStatus) obj;
        Intrinsics.checkNotNullParameter(titleStatus, "titleStatus");
        return TitleStatus.CountDownTitle;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ShowRecommendHeight showRecommendHeight = (ShowRecommendHeight) obj;
        Intrinsics.checkNotNullParameter(showRecommendHeight, "showRecommendHeight");
        return ShowRecommendHeight.TwoLine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ShowRecommendHeight showRecommendHeight = (ShowRecommendHeight) obj;
        Intrinsics.checkNotNullParameter(showRecommendHeight, "showRecommendHeight");
        return ShowRecommendHeight.OneLine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C949870aiU res = (C949870aiU) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ShowRecommendHeight showRecommendHeight = (ShowRecommendHeight) obj;
        Intrinsics.checkNotNullParameter(showRecommendHeight, "showRecommendHeight");
        return ShowRecommendHeight.None;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AutoEnterFrequencyControlManager.LIZJ("stay live long");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ToastUtil.centerToast("分享失败");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C917180Zrl.LIZ("fetch newRoom error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "dislikeLiveRoomWithMultiReason succeed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "dislikeLiveRoomWithMultiReason failed");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PreviewReplaceViewModel(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWD.LIZJ(3, "LivePreviewRoomBack_", "subscribe   error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWD.LIZJ(3, "LivePreviewRoomBack_", "subscribe   error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        PreviewExtendArea it = (PreviewExtendArea) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        InterfaceC908870ZeM it = (InterfaceC908870ZeM) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWF.LIZ("LiveHistoryComponent", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        LiveCacheManager.INSTANCE.toggleHotUpdateDataList("request_type_interval");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C858630XfW.LIZIZ("取消预约成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C858630XfW.LIZIZ("取消预约失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C858630XfW.LIZIZ("预约失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C941030aUE();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC912750Zkc it = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWF.LIZ(CheckLiveStateService.E, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable ignore = (Throwable) obj;
        Intrinsics.checkNotNullParameter(ignore, "ignore");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ToastUtil.centerToast(msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1EWF.LIZ("LiveStateManagerV2", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        DataCenter it = (DataCenter) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.LJIILIIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onCreate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onStart();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onResume();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onStop();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC933230aHe eachComponent = (AbstractC933230aHe) obj;
        Intrinsics.checkNotNullParameter(eachComponent, "$this$eachComponent");
        eachComponent.onDestroy();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.e("ttlive_anchor", "", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.stacktrace(6, "LiveCommerceEffectService", ((Throwable) obj).getStackTrace());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        SafetyGuard.ensureNotReachHere((Throwable) obj, "start exp word fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.e("PreviewBeautyFeedbackManager", "getLiveRoomFeedbackCard error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.i("strategy_tag", "factors scan finish");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        HonorWallElement it = (HonorWallElement) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ProfileTagContent it = (ProfileTagContent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.tagType);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        NewProfileUser it = (NewProfileUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.i("WhiteCertSubDialogFragment", "user cancel login");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (C0ZPF) it.getSecond();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C1906107Rw it = (C1906107Rw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C941030aUE<Boolean>() { // from class: X.0aqP
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Map ch = (Map) obj;
        Intrinsics.checkNotNullParameter(ch, "ch");
        return new C950190aj0(ch);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Map item = (Map) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        return new C950170aiy(item);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        LiveRoomDurationRetrieveLogger.LJI("storeJsonObject success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        LiveRoomDurationRetrieveLogger.LJFF("storeJsonObject end error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11adf9);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11adf9);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ToastUtil.centerToast("操作失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        SizeMode.Companion.getClass();
        return C903390ZPi.LIZ((String) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ToastUtil.centerToast(msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        LiveSplitEnterRoomUtils liveSplitEnterRoomUtils = LiveSplitEnterRoomUtils.LIZ;
        LiveSplitEnterRoomUtils.LJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        LiveInRoomVideoChangeEvent it = (LiveInRoomVideoChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isOn());
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        SafetyGuard.ensureNotReachHere((Throwable) obj, (String) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.e("LiveLightFeedbackWidget", "hide feedback page fail on anim end", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ALogger.e("LiveLightFeedbackWidget", "show room feedback fail", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUserLiveStatus error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("VideoFloatWindowView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUserLiveStatus error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("VideoFloatWindowView", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send sei fail cause:");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("LiveInteractiveHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send sei fail cause:");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("LiveInteractiveHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALogger.e("LikeEggHelper", "download qrCode error", it);
        return C1443580nYn.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C944710aaA c944710aaA = (C944710aaA) obj;
        IGameCpLiveService gameCpLiveService = ((IMiddlewareHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).getGameCpLiveService();
        if (gameCpLiveService != null) {
            gameCpLiveService.onWebDialogShow(c944710aaA.LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String str = (String) obj;
        if (!Intrinsics.areEqual(str, "effect_enable_after_pk")) {
            Intrinsics.areEqual(str, "effect_disable_for_pk");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(AnniexRedirectAnnieXRedirectImplProcessorKt.LIZ(it, "entry", "default_schema"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String enterFromMerge = (String) obj;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        return Boolean.valueOf(C948920agx.LJFF(C948920agx.LJIIJJI("tv_broadcast_feed_card", "tv_broadcast_task"), enterFromMerge));
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        IBuilder iBuilder = (IBuilder) obj;
        if (iBuilder != null) {
            LiveOuterService.LLLLLLIL().LLL().getClass();
            iBuilder.addConverterFactory(new C1290240jZT(C1119570f8C.LIZ));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = 1;
        if (C942450aWW.LIZ.LIZLLL() != 1) {
            i = 0;
        }
        it.appendParam("is_dislike_category", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = 1;
        if (C942450aWW.LIZ.LIZLLL() != 1) {
            i = 0;
        }
        it.appendParam("is_dislike_category", i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String aid;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return " ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerMediaError (");
        sb.append((String) obj);
        sb.append(')');
        C0ZTD.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DetailAdLiveViewHolder(it.LIZ, it.LIZJ, it.LJIIIIZZ, it.LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        VideoViewHolderProducerParams it = (VideoViewHolderProducerParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new FeedVoipShareLiveViewHolder(it.LIZ, it.LIZJ, it.LJIIIIZZ, it.LJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String aid;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            return aid;
        }
        return " ";
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = false;
        if (previewExtendArea != null && previewExtendArea.getExtendType() == 16) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof UploadImageFeatureException) {
            return Observable.error(throwable);
        }
        return Observable.error(new Exception("report image feature failed", throwable));
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC915910Zpi it = (AbstractC915910Zpi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.getType() != 1 && it.getType() != 2) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("is_follow_outer", ProfileManager.VERSION);
        it.appendParam("show_from", "title_toast");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C937060aNp build = (C937060aNp) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        LiveMiddleLayerInit.LIZ.getClass();
        build.LIZ = (InterfaceC937080aNr) LiveMiddleLayerInit.LIZJ.getValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        C1EWF.LIZIZ(4, "LiveStateManagerV2", message);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "str");
        return Boolean.valueOf(LiveHostInitExecutor.INSTANCE.initCompleteLive(new C917670ZsY(str)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        LiveSubscriberJsEvent it = (LiveSubscriberJsEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(TextUtils.equals(it.LIZ, "ticket_buy_success"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        LiveSubscriberJsEvent it = (LiveSubscriberJsEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(TextUtils.equals(it.LIZ, "paidLiveTransferBtnToGrabed"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        StackTraceElement[] stackTrace;
        Throwable th = (Throwable) obj;
        if (th != null) {
            stackTrace = th.getStackTrace();
        } else {
            stackTrace = null;
        }
        ALogger.e("ttlive_anchor", String.valueOf(stackTrace));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C932770aGu c932770aGu = LiveTabRevisitLoadStrategyManager.LJ;
        if (c932770aGu.LIZLLL == null) {
            c932770aGu.LIZLLL = Boolean.FALSE;
            C932530aGW.LIZIZ("LiveTabRevisitLoadStrategyManager", "首帧未回调，补偿首帧状态");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        View rootView = (View) obj;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LiveImageUtils.loadImage((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dk6), LIVE_REAL_TIME_CHORUS_PREVIEW_BG_URL.INSTANCE.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        SendCommentResult it = (SendCommentResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it.getSubject() instanceof SendTextEvent) && it.getSuccess()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check diff exception: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C937920aPD.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        final C1485580oeX c1485580oeX = (C1485580oeX) obj;
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZtT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                IBaseUser.Status status;
                IBaseUser.Status status2;
                IBaseUser.Status status3;
                int i;
                Long lValueOf;
                FeatureManager featureManager = FeatureManager.LIZ;
                C1485580oeX c1485580oeX2 = c1485580oeX;
                Long lValueOf2 = null;
                if (c1485580oeX2 != null) {
                    status = c1485580oeX2.LIZ;
                } else {
                    status = null;
                }
                if (status == IBaseUser.Status.Login) {
                    i = 0;
                } else {
                    if (c1485580oeX2 != null) {
                        status2 = c1485580oeX2.LIZ;
                    } else {
                        status2 = null;
                    }
                    if (status2 == IBaseUser.Status.Logout) {
                        i = 1;
                    } else {
                        if (c1485580oeX2 != null) {
                            status3 = c1485580oeX2.LIZ;
                        } else {
                            status3 = null;
                        }
                        if (status3 == IBaseUser.Status.Update) {
                            i = 2;
                        } else {
                            i = -1;
                        }
                    }
                }
                featureManager.LJIILL("user_login_status", Integer.valueOf(i), FeatureType.MONITOR);
                IBaseUser iBaseUser = c1485580oeX.LIZIZ;
                featureManager.getClass();
                if (iBaseUser != null) {
                    JSONObject jSONObjectPutOpt = new JSONObject().putOpt("user_gender", Integer.valueOf(iBaseUser.getGender())).putOpt("user_city", iBaseUser.getCity()).putOpt("user_location_city", iBaseUser.getLocationCity());
                    IFollowInfo followInfo = iBaseUser.getFollowInfo();
                    if (followInfo != null) {
                        lValueOf = Long.valueOf(followInfo.getFollowerCount());
                    } else {
                        lValueOf = null;
                    }
                    JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("user_fans_count", lValueOf);
                    IFollowInfo followInfo2 = iBaseUser.getFollowInfo();
                    if (followInfo2 != null) {
                        lValueOf2 = Long.valueOf(followInfo2.getFollowingCount());
                    }
                    JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("user_follow_count", lValueOf2).putOpt("user_age_range", Integer.valueOf(iBaseUser.getAgeRange())).putOpt("user_level", Integer.valueOf(iBaseUser.getLevel())).putOpt("user_pay_scores", Long.valueOf(iBaseUser.getPayScores())).putOpt("user_secret", Integer.valueOf(iBaseUser.getSecret()));
                    Intrinsics.checkNotNull(jSONObjectPutOpt3);
                    featureManager.LJIILJJIL("user_features", jSONObjectPutOpt3);
                    FeatureManager.LJIIZILJ.LIZIZ("user_features", jSONObjectPutOpt3);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        SendCommentResult it = (SendCommentResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it.getSubject() instanceof SendTextEvent) && it.getSuccess()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        C955810as4 it = (C955810as4) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == EnterExitStateType.ENTER_END) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        C1485580oeX userEvent = (C1485580oeX) obj;
        Intrinsics.checkNotNullParameter(userEvent, "userEvent");
        if (userEvent.LIZ == IBaseUser.Status.Login) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C948770agi item = (C948770agi) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z = true;
        if (ComponentsPaidLivePaidLiveInfoKt.LIZJ.invoke(item).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        FragmentActivity it = (FragmentActivity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<FragmentActivity, InterfaceC955770as0> map = ViewPools.LIZ;
        if (map.containsKey(it)) {
            map.remove(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Room room = (Room) obj;
        boolean z = false;
        if (room != null && room.hasGamePromote == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C18485075s it = (C18485075s) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new LiveSubscriberJsEvent(it.LIZ, it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).sendBackRoomCardEvent(true, PreviewCardConditionMonitor.f, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        TTVideoEngine it = (TTVideoEngine) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setLoadControl(new C943640aYR());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            AudienceVideoResolutionManager.LIZ.getClass();
            AudienceVideoResolutionManager.LJIIL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Room room;
        C12M5 c12m5 = (C12M5) obj;
        LiveSplitEnterRoomUtils liveSplitEnterRoomUtils = LiveSplitEnterRoomUtils.LIZ;
        LiveSplitEnterRoomUtils.LJ();
        if (c12m5 != null && (room = (Room) c12m5.LIZJ) != null) {
            ((LiveRoomCacheManager) C919960ZwF.LIZ()).LJ(room);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.hasGamePromote == 1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C905050ZVs c905050ZVs = new C905050ZVs();
        c905050ZVs.s.LIZLLL(new C0ZX9());
        return c905050ZVs;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        C948750agg replayItem = (C948750agg) obj;
        Intrinsics.checkNotNullParameter(replayItem, "replayItem");
        Long lLJII = replayItem.LJII();
        long value = VIDEO_TYPE.REPLAY.getValue();
        if (lLJII != null && lLJII.longValue() == value) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String str = (String) obj;
        if (str != null) {
            TokenCert tokenCert = LikeEggHelper.LIZ;
            IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
            iImageModel.setUri(str);
            iImageModel.setUrls(CollectionsKt__CollectionsJVMKt.listOf(str));
            LikeEggHelper.LJFF = iImageModel;
            LiveImageUtils.LJJII(iImageModel);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$123(kotlin.jvm.internal.AFLambdaS380S0000000_22 r0, java.lang.Object r1) {
        /*
            java.lang.Long r1 = (java.lang.Long) r1
            boolean r0 = X.C907760ZcZ.LIZJ
            if (r0 != 0) goto L2c
            com.bytedance.android.live.platformplayer.LivePlatformPlayerManager r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.INSTANCE
            if (r0 == 0) goto L2a
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
            if (r0 == 0) goto L2a
            java.lang.String r1 = r0.getCurrentResolution()
        L14:
            java.lang.String r0 = X.C907760ZcZ.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2c
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r1 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
            if (r1 == 0) goto L27
            java.lang.String r0 = X.C907760ZcZ.LIZLLL
            r1.switchResolution(r0)
        L27:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2a:
            r1 = 0
            goto L14
        L2c:
            io.reactivex.disposables.Disposable r0 = X.C907760ZcZ.LIZIZ
            if (r0 == 0) goto L27
            r0.dispose()
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$123(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C936980aNh.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.e("LivePopupWindowManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        LiveDislikeApi liveDislikeApi = LiveHostDislikeUtils.LIZ;
        duxButton.setText(LiveHostDislikeUtils.LIZJ.LIZIZ());
        duxButton.setTypeface(Typeface.defaultFromStyle(1));
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFE2C55"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        C948750agg replayItem = (C948750agg) obj;
        Intrinsics.checkNotNullParameter(replayItem, "replayItem");
        Long lLJII = replayItem.LJII();
        long value = VIDEO_TYPE.VS_VIDEO.getValue();
        if (lLJII != null && lLJII.longValue() == value) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!AnniexRedirectAnnieXRedirectImplProcessorKt.LIZ(it, "entry", "default_schema", "url"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!AnniexRedirectAnnieXRedirectImplProcessorKt.LIZ(it, "entry", "default_schema", "scheme_query", "url_query", "url", "fallback_url"));
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        TypeWords typeWords;
        List<Word> listLIZLLL;
        SuggestWordResponse response = (SuggestWordResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<TypeWords> listLIZ = response.LIZ();
        if (listLIZ != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null && (listLIZLLL = typeWords.LIZLLL()) != null) {
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                ((Word) it.next()).setImprId(response.LIZJ());
            }
            return listLIZLLL;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "str");
        if (str.length() != 0) {
            if (RTSStringKt.startsWith(null, str, "[") && RTSStringKt.endsWith(null, str, "]")) {
                return RTSStringKt.slice(1, str.length() - 1, str);
            }
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String aid;
        String str;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = it.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('@');
        if (it.getSource() == 1) {
            str = "历史";
        } else {
            str = "推荐";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Room roomLIZ;
        PaidLiveData paidLiveData;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.LIZ;
        if (!(aweme instanceof Aweme)) {
            aweme = null;
        }
        boolean z = false;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (paidLiveData = roomLIZ.paidLiveData) != null && paidLiveData.paidType == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        Integer version;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || (version = previewExtendArea.getVersion()) == null || version.intValue() != 1 || previewExtendArea.getIcontype() != PreviewExtendArea.IconType.Icon.getValue() || previewExtendArea.getExtendType() != 15) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        Integer version;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || (version = previewExtendArea.getVersion()) == null || version.intValue() != 1 || previewExtendArea.getIcontype() != PreviewExtendArea.IconType.Icon.getValue() || previewExtendArea.getExtendType() != 102 || previewExtendArea.useWithTitleConfig()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        Integer version;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || (version = previewExtendArea.getVersion()) == null || version.intValue() != 1 || previewExtendArea.getExtendType() != 16 || !C922990a18.LIZ(previewExtendArea)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        String extendPreText;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || (extendPreText = previewExtendArea.getExtendPreText()) == null || !StringUtilsKt.isNonNullOrEmpty(extendPreText)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        Integer version;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || (version = previewExtendArea.getVersion()) == null || version.intValue() != 1 || previewExtendArea.getIcontype() != PreviewExtendArea.IconType.Icon.getValue() || previewExtendArea.useWithTitleConfig()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        Integer version;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || (version = previewExtendArea.getVersion()) == null || version.intValue() != 1 || previewExtendArea.getIcontype() != PreviewExtendArea.IconType.Icon.getValue() || !previewExtendArea.useWithTitleConfig()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof C912740Zkb) && (result instanceof C912690ZkW)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to initialize some services: ");
            sb.append(((C912690ZkW) result).LIZ);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof C912740Zkb) && (result instanceof C912690ZkW)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to activate services on broadcast start: ");
            sb.append(((C912690ZkW) result).LIZ);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof C912740Zkb) && (result instanceof C912690ZkW)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to deactivate services: ");
            sb.append(((C912690ZkW) result).LIZ);
            StringBuilderCache.release(sb);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        AbstractC912750Zkc result = (AbstractC912750Zkc) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof C912740Zkb) && (result instanceof C912690ZkW)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to destroy some services: ");
            sb.append(((C912690ZkW) result).LIZ);
            StringBuilderCache.release(sb);
        }
        ServiceConfigurationProvider serviceConfigurationProvider = AnchorAiService.c;
        Disposable disposable = serviceConfigurationProvider.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        serviceConfigurationProvider.LIZ = null;
        AnchorAiService.b.LJFF();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$218(kotlin.jvm.internal.AFLambdaS380S0000000_22 r1, java.lang.Object r2) {
        /*
            com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent r2 = (com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r1 = r2.LIZ
            java.lang.String r0 = "ticket_buy_success"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L2d
            java.util.Map r1 = r2.getParams()
            if (r1 == 0) goto L2b
            java.lang.String r0 = "ticket_id"
            java.lang.Object r0 = r1.get(r0)
        L1d:
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            r0 = 1
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2b:
            r0 = 0
            goto L1d
        L2d:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$218(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Object obj2;
        LiveSubscriberJsEvent it = (LiveSubscriberJsEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, Object> params = it.getParams();
        if (params != null) {
            obj2 = params.get("ticket_id");
        } else {
            obj2 = null;
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        return Long.valueOf(Long.parseLong((String) obj2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        InterfaceC912590ZkM featureManager;
        Boolean bool = (Boolean) obj;
        Lazy lazy = ServiceCache.LIZ;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJII(bool, "app_is_background");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) throws JSONException {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("business", "语音测试弹窗");
        jSONObject.put("page_url", "testPageUrl");
        jSONObject.put("page_name", "testPageName");
        jSONObject.put("module_name", "testModuleName");
        EventCenter.enqueueEvent(new Event("search_ai_audio_sdk_interrupted", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String strLIZ = C21083087q.LIZ(((Number) obj).longValue() / 10, 1);
        ArrayList arrayListSplit = RTSStringKt.split(0, strLIZ, ".");
        if (C948920agx.LJ(arrayListSplit) >= 2) {
            String str = (String) arrayListSplit.get(1);
            if (str == null) {
                str = "";
            }
            if (C950080aip.LIZ(str) == 0 && (strLIZ = (String) arrayListSplit.get(0)) == null) {
                return "";
            }
        }
        return strLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Unit unit;
        try {
            RoomParamHandler.LIZ.getClass();
            C651402Zh c651402Zh = RoomParamHandler.LIZIZ;
            if (c651402Zh != null) {
                synchronized (c651402Zh) {
                    c651402Zh.LIZJ(-1);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.n.im.ha.RoomParamHandler$registerLoginEventOnce$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        long jLongValue;
        C948770agi c948770agi = (C948770agi) obj;
        if (c948770agi == null) {
            return Boolean.FALSE;
        }
        double dCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = c948770agi.LIZIZ();
        long jLongValue2 = 0;
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        double d = jLongValue;
        double d2 = 1000;
        if (d * d2 > dCurrentTimeMillis) {
            Long lLIZLLL = c948770agi.LIZLLL();
            if (lLIZLLL != null) {
                jLongValue2 = lLIZLLL.longValue();
            }
            if (jLongValue2 * d2 < dCurrentTimeMillis) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        InterfaceC953800aop it = (InterfaceC953800aop) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ComponentType componentType = it.getComponentType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(componentType.getKey());
        sb.append('(');
        sb.append(componentType.getDescription());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        InterfaceC955170ar2 it = (InterfaceC955170ar2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ComponentType componentType = it.getComponentType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(componentType.getKey());
        sb.append('(');
        sb.append(componentType.getDescription());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if ((t2 instanceof ApiException) && ((ApiException) t2).getErrorCode() == 43913) {
            return Observable.just(C1443580nYn.LIZ);
        }
        return Observable.error(t2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download avatar error: ");
        sb.append(it.getMessage());
        ALogger.e("GroupPhotoDialogLauncher", StringBuilderCache.release(sb));
        return C1443580nYn.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download photo error: ");
        sb.append(it.getMessage());
        ALogger.e("GroupPhotoDialogLauncher", StringBuilderCache.release(sb));
        return C1443580nYn.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download qrCode error: ");
        sb.append(it.getMessage());
        ALogger.e("GroupPhotoDialogLauncher", StringBuilderCache.release(sb));
        return C1443580nYn.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[strategy_tag]: StrategyConfig initConfig error: ");
        sb.append(e);
        Bridge.LIZ(StringBuilderCache.release(sb));
        return new Promise(new ALambdaS959S0100000_22(Boolean.TRUE, 16));
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Lazy lazy = LiveRoomDurationRetrieveLogger.LIZLLL;
        ((ReplaySubject) lazy.getValue()).onNext(Boolean.TRUE);
        ((ReplaySubject) lazy.getValue()).onComplete();
        LiveRoomDurationRetrieveLogger.LJI("logRetrieveLogger end");
        LiveRoomDurationRetrieveLogger.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable th = (Throwable) obj;
        LiveRoomDurationRetrieveLogger.LIZIZ().erase("live_room_duration_retrieve_logger_key");
        Lazy lazy = LiveRoomDurationRetrieveLogger.LIZLLL;
        ((ReplaySubject) lazy.getValue()).onError(th);
        ((ReplaySubject) lazy.getValue()).onComplete();
        Intrinsics.checkNotNull(th);
        LiveRoomDurationRetrieveLogger.LJFF("logRetrieveLogger end error", th);
        LiveRoomDurationRetrieveLogger.LJ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        C948750agg replayItem = (C948750agg) obj;
        Intrinsics.checkNotNullParameter(replayItem, "replayItem");
        Long lLJII = replayItem.LJII();
        long value = VIDEO_TYPE.ECOM_EXPLAIN_REPLAY.getValue();
        if (lLJII != null && lLJII.longValue() == value) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        PreviewCardConditionRecord previewCardConditionRecord;
        PreviewCardConditionRecord previewCardConditionRecord2;
        PreviewCardConditionRecord previewCardConditionRecord3 = PreviewExitGuideCondition.d;
        if (previewCardConditionRecord3 != null && !previewCardConditionRecord3.getExitGuideOccupyStatus() && (previewCardConditionRecord = PreviewExitGuideCondition.d) != null && !previewCardConditionRecord.getDrawerStatus() && (previewCardConditionRecord2 = PreviewExitGuideCondition.d) != null && !previewCardConditionRecord2.getSlideStatus()) {
            PreviewCardConditionRecord previewCardConditionRecord4 = PreviewExitGuideCondition.d;
            if (previewCardConditionRecord4 != null) {
                previewCardConditionRecord4.setExitGuideOccupyStatus(true);
            }
            ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).sendExitGuideButtonEvent(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        PreviewCardConditionRecord previewCardConditionRecord = PreviewExitGuideCondition.d;
        if (previewCardConditionRecord != null) {
            previewCardConditionRecord.LJI = true;
            if (previewCardConditionRecord != null && previewCardConditionRecord.getExitGuideOccupyStatus()) {
                ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).sendExitGuideButtonEvent(false);
                PreviewCardConditionRecord previewCardConditionRecord2 = PreviewExitGuideCondition.d;
                if (previewCardConditionRecord2 != null) {
                    previewCardConditionRecord2.setExitGuideOccupyStatus(false);
                }
            }
        }
        ALogger.d("PreviewExitGuideCondition", "onDrawerOpen");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            ILiveCellularService iLiveCellularService = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
            if (iLiveCellularService != null) {
                iLiveCellularService.LJIILJJIL(2);
            }
        } else {
            ILiveCellularService iLiveCellularService2 = (ILiveCellularService) ServiceManager.getService(ILiveCellularService.class);
            if (iLiveCellularService2 != null) {
                iLiveCellularService2.LJIILJJIL(1);
            }
        }
        Keva keva = C1620950sAs.LIZ;
        Intrinsics.checkNotNull(bool);
        C1620950sAs.LIZ.storeBoolean("wifi_switch_4g", bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        boolean z;
        C948750agg replayItem = (C948750agg) obj;
        Intrinsics.checkNotNullParameter(replayItem, "replayItem");
        Long lLJII = replayItem.LJII();
        long value = VIDEO_TYPE.MOMENT.getValue();
        if (lLJII != null && lLJII.longValue() == value) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        JsonElement jsonElement;
        C780460Ucj c780460Ucj = (C780460Ucj) obj;
        if (c780460Ucj.LIZIZ == 0 && !TextUtils.isEmpty(c780460Ucj.LIZJ)) {
            JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), c780460Ucj.LIZJ).getAsJsonObject().get("rst").getAsJsonObject();
            if (asJsonObject.has("function_name") && Intrinsics.areEqual(asJsonObject.get("function_name").getAsString(), "prepareData") && (jsonElement = asJsonObject.get("result_json")) != null) {
                RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                String asString = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                recentFeedRecorderService.LJJ(asString);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$155(kotlin.jvm.internal.AFLambdaS380S0000000_22 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r6 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZ
            int r1 = r0.getAwemeType()
            r0 = 101(0x65, float:1.42E-43)
            r5 = 0
            if (r1 != r0) goto L71
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.LIZ
            java.lang.String r0 = r6.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZ(r1, r0)
            if (r0 == 0) goto L71
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r0)
            if (r0 == 0) goto L40
            long r3 = r0.getLiveRoomMode()
            r1 = 5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L40
            X.0Zkt<java.lang.Integer> r0 = X.C912920Zkt.LIZJ
            X.0Zkt<java.lang.Integer> r0 = X.C912920Zkt.LJ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L71
        L40:
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.adapter.TypeParams, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZ
            java.lang.Object r0 = r0.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L71
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.adapter.TypeParams, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZIZ
            java.lang.Object r0 = r0.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L71
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.Boolean> r2 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LJI
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.LIZ
            java.lang.String r0 = r6.getEventType()
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L71
            r5 = 1
        L71:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$155(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Aweme aweme;
        Room roomLIZ;
        PaidLiveData paidLiveData;
        User owner;
        TypeParams it = (TypeParams) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = false;
        if (it.LIZ.getAwemeType() == 101 && LiveFeedTypeConfigKt.LIZ(it.LIZ, it.getEventType()) && (aweme = it.LIZ) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (((paidLiveData = roomLIZ.paidLiveData) == null || paidLiveData.paidType != 1) && !roomLIZ.isPaidSubscribeRoom() && !roomLIZ.isOfficialChannelRoom && roomLIZ.getLiveRoomMode() != 5 && (((owner = roomLIZ.getOwner()) == null || owner.getSecret() != 1) && !LiveFeedTypeConfigKt.LJI.invoke(it.LIZ, it.getEventType()).booleanValue()))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$160(kotlin.jvm.internal.AFLambdaS380S0000000_22 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.feed.adapter.TypeParams r6 = (com.ss.android.ugc.aweme.feed.adapter.TypeParams) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZ
            int r1 = r0.getAwemeType()
            r0 = 101(0x65, float:1.42E-43)
            r5 = 0
            if (r1 != r0) goto L6f
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.LIZ
            java.lang.String r0 = r6.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZ(r1, r0)
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r0)
            if (r0 == 0) goto L40
            long r3 = r0.getLiveRoomMode()
            r1 = 5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L40
            X.0Zkt<java.lang.Integer> r0 = X.C912920Zkt.LIZJ
            X.0Zkt<java.lang.Integer> r0 = X.C912920Zkt.LJ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L6f
        L40:
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.adapter.TypeParams, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZ
            java.lang.Object r0 = r0.invoke(r6)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L6f
            kotlin.jvm.functions.Function2<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.Boolean> r2 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LJI
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.LIZ
            java.lang.String r0 = r6.getEventType()
            java.lang.Object r0 = r2.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.LIZ
            java.lang.String r0 = r6.getEventType()
            boolean r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZIZ(r1, r0)
            if (r0 != 0) goto L6f
            r5 = 1
        L6f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$160(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PreviewExtendArea.IconType.BigIcon.getValue()), Integer.valueOf(PreviewExtendArea.IconType.ProductCover.getValue())}).contains(Integer.valueOf(previewExtendArea.getIcontype())) || previewExtendArea.useWithTitleConfig()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        List<Part> midPart;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        boolean z = true;
        if (previewExtendArea == null || (midPart = previewExtendArea.getMidPart()) == null || midPart.isEmpty() || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PreviewExtendArea.IconType.BigIcon.getValue()), Integer.valueOf(PreviewExtendArea.IconType.ProductCover.getValue())}).contains(Integer.valueOf(previewExtendArea.getIcontype())) || !previewExtendArea.useWithTitleConfig()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        ArrayList arrayList;
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        FeedItemList feedItemList = new FeedItemList();
        Collection<FeedItem> collection = response.LIZIZ;
        if (collection != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            for (FeedItem feedItem : collection) {
                C933920aIl c933920aIl = C933920aIl.LIZ;
                Intrinsics.checkNotNull(feedItem);
                FeedExtra feedExtra = (FeedExtra) response.LIZJ;
                c933920aIl.getClass();
                arrayList.add(C933920aIl.LIZJ(feedItem, feedExtra));
            }
        } else {
            arrayList = null;
        }
        feedItemList.setItems(arrayList);
        Extra extra = new Extra();
        extra.LIZLLL(((FeedExtra) response.LIZJ).c);
        feedItemList.setExtra(extra);
        return feedItemList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPrivilegeBarrageSetting failed, errorCode is ");
        Intrinsics.checkNotNull(th);
        sb.append(C1428350nAE.LIZ(th));
        sb.append(", errorMsg is ");
        sb.append(ErrorUtilsKt.errorMsg(th));
        sb.append('.');
        ALogger.e("PreInitFragmentContext", StringBuilderCache.release(sb));
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_BARRAGE_SETTING, null, null, null);
        c944660aa5LIZJ.LJIILIIL(C1428350nAE.LIZ(th));
        c944660aa5LIZJ.LJIIIIZZ(ErrorUtilsKt.errorMsg(th), "err_msg");
        c944660aa5LIZJ.LIZ().LIZ();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_SETTING;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - PreviewFeedFeatureInterceptor.e) / 1000;
        List<Integer> previewStayDurationReportList = PreviewFeedFeatureInterceptor.d.getPreviewStayDurationReportList();
        if (previewStayDurationReportList != null) {
            boolean z = C08EE.LIZ;
            C08EE.LIZ(PreviewFeedFeatureInterceptor.b.a, new ALambdaS44S0000100_4(jCurrentTimeMillis, 0));
            if (previewStayDurationReportList.contains(Integer.valueOf((int) jCurrentTimeMillis))) {
                FeatureManager.LIZ.LJII(Long.valueOf(jCurrentTimeMillis), "preview_stay_duration");
            }
        } else if (jCurrentTimeMillis > 0 && jCurrentTimeMillis % r1.getPreviewStayDurationUpdateInterval() == 0) {
            FeatureManager.LIZ.LJII(Long.valueOf(jCurrentTimeMillis), "preview_stay_duration");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - UserFeatureInRoomFilter.f) / 1000;
        List<Integer> roomStayDurationReportList = LIVE_FEATURE_CONFIG.INSTANCE.getValue().getRoomStayDurationReportList();
        if (roomStayDurationReportList != null) {
            boolean z = C08EE.LIZ;
            C08EE.LIZ(UserFeatureInRoomFilter.b.a, new ALambdaS44S0000100_4(jCurrentTimeMillis, 1));
            if (roomStayDurationReportList.contains(Integer.valueOf((int) jCurrentTimeMillis))) {
                FeatureManager.LIZ.LJII(Long.valueOf(jCurrentTimeMillis), "live_watch_duration");
            }
        } else if (jCurrentTimeMillis > 0 && jCurrentTimeMillis % r1.getValue().getRoomStayDurationUpdateInterval() == 0) {
            FeatureManager.LIZ.LJII(Long.valueOf(jCurrentTimeMillis), "live_watch_duration");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        RoomLinkInfo interactInfo = (RoomLinkInfo) obj;
        Intrinsics.checkNotNullParameter(interactInfo, "interactInfo");
        HashMap map = new HashMap();
        LinkMicBattleSetting linkMicBattleSetting = interactInfo.battleSetting;
        if (linkMicBattleSetting != null && linkMicBattleSetting.duration != 0) {
            map.put("channel_id", String.valueOf(interactInfo.channelId));
            map.put("pk_id", String.valueOf(interactInfo.battleSetting.battleId));
            map.put("connection_type", "pk");
            map.put("theme", interactInfo.battleSetting.theme);
            map.put("pk_time", String.valueOf(interactInfo.battleSetting.duration));
            return map;
        }
        map.put("channel_id", String.valueOf(interactInfo.channelId));
        map.put("connection_type", "anchor");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$83(kotlin.jvm.internal.AFLambdaS380S0000000_22 r2, java.lang.Object r3) {
        /*
            java.lang.Long r3 = (java.lang.Long) r3
            boolean r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJ
            if (r0 != 0) goto L48
            com.bytedance.android.live.platformplayer.LivePlatformPlayerManager r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.INSTANCE
            r3 = 0
            if (r0 == 0) goto L46
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
            if (r0 == 0) goto L46
            java.lang.String r2 = r0.getCurrentResolution()
        L15:
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager r1 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZ
            r1.getClass()
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZLLL
            if (r0 == 0) goto L20
            java.lang.String r3 = r0.sdkKey
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r0 != 0) goto L48
            com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent r3 = new com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent
            r1.getClass()
            com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData$Quality r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZLLL
            if (r0 == 0) goto L33
            java.lang.String r2 = r0.sdkKey
            if (r2 != 0) goto L35
        L33:
            java.lang.String r2 = "origin"
        L35:
            java.lang.String r1 = "foreground_delay"
            boolean r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJ
            r3.<init>(r2, r1, r0)
            com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            r0.LIZ(r3)
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L46:
            r2 = r3
            goto L15
        L48:
            com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LIZ
            r0.getClass()
            io.reactivex.disposables.Disposable r0 = com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager.LJIIJ
            if (r0 == 0) goto L43
            r0.dispose()
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$83(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        Lazy lazy = LiveBgPlayUtil.LIZ;
        Intrinsics.checkNotNull(bool);
        boolean zBooleanValue = bool.booleanValue();
        LiveBgPlayUtil.LIZIZ = zBooleanValue;
        Object value = LiveBgPlayUtil.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeBoolean("key_keep_playing_switch_config", zBooleanValue);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[1];
        if (bool.booleanValue()) {
            str = "turn_on";
        } else {
            str = "turn_off";
        }
        pairArr[0] = TuplesKt.to("click_type", str);
        middlewareLiveLoggerInst.sendLog("livesdk_background_video_setting_click", MapsKt__MapsKt.mutableMapOf(pairArr), IRoom.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$161(kotlin.jvm.internal.AFLambdaS380S0000000_22 r5, java.lang.Object r6) throws java.lang.Throwable {
        /*
            X.03et r6 = (X.C938403et) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r1 = r6.LIZLLL
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L79
            X.1Ilx r3 = X.C2397141Ilx.LIZIZ
            X.0ZwZ r2 = X.C920160ZwZ.LIZ
            java.lang.String r1 = r6.LIZLLL
            int r0 = r6.LJ
            r2.getClass()
            int r0 = X.C920160ZwZ.LIZIZ(r0, r1)
            android.view.View r2 = r3.LJJLIIIJL(r0)
        L24:
            if (r2 != 0) goto L75
        L26:
            X.0ZwZ r0 = X.C920160ZwZ.LIZ
            android.view.LayoutInflater r5 = r6.LIZJ
            java.lang.String r4 = r6.LIZLLL
            android.view.ViewGroup r2 = r6.LIZ
            int r1 = r6.LJ
            r0.getClass()
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.System.currentTimeMillis()
            int r3 = X.C920160ZwZ.LIZIZ(r1, r4)
            int r1 = X.C920160ZwZ.LIZIZ(r1, r4)
            r0 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r5, r1, r2, r0)
            r0 = 2131566045(0x7f0d1ddd, float:1.875762E38)
            if (r3 != r0) goto L70
            r2.setTag(r3, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "detail_feed eventType: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "LiveFeedAdapter"
            X.C1EWD.LIZJ(r1, r0, r3)
        L70:
            kotlin.Lazy<com.bytedance.livesdk.preview.LivePreviewVHMonitor> r0 = com.bytedance.livesdk.preview.LivePreviewVHMonitor.LIZJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
        L75:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L79:
            java.lang.String r1 = r6.LIZLLL
            java.lang.String r0 = "homepage_tablive"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 == 0) goto L26
            java.util.Set<java.lang.String> r0 = X.C933560aIB.LIZ
            X.0ZwZ r3 = X.C920160ZwZ.LIZ
            java.lang.String r1 = r6.LIZLLL
            int r0 = r6.LJ
            r3.getClass()
            int r3 = X.C920160ZwZ.LIZIZ(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.live.settings.LiveFeedMultiTabDreamOptConfig.LIZ()
            if (r0 == 0) goto L26
            r0 = 8192(0x2000, float:1.14794E-41)
            boolean r0 = com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting.LIZ(r0)
            if (r0 == 0) goto L26
            boolean r0 = X.C933560aIB.LJIIIZ
            if (r0 == 0) goto L26
            X.0aAZ r0 = X.C933560aIB.LJIIIIZZ
            if (r0 != 0) goto Lb2
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getMainActivity()
            if (r1 != 0) goto Ldf
            r0 = r2
        Lb0:
            X.C933560aIB.LJIIIIZZ = r0
        Lb2:
            X.0aAZ r1 = X.C933560aIB.LJIIIIZZ
            if (r1 == 0) goto Lc3
            boolean r0 = r1.hasView(r3)
            if (r0 != 0) goto Lda
            java.lang.String r1 = "LiveTabAsyncInflater"
            java.lang.String r0 = "getPreloadCommonView not hit cache"
            X.C932530aGW.LIZ(r1, r0)
        Lc3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getPreloadCommonView preloadCommonView:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveTabPreloadManager"
            X.C932530aGW.LJ(r0, r1)
            goto L24
        Lda:
            android.view.View r2 = r1.LIZ(r3)
            goto Lc3
        Ldf:
            X.0aAZ r0 = new X.0aAZ
            r0.<init>(r1)
            goto Lb0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$161(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Object objCreateFailure;
        boolean z;
        Integer version;
        long jLIZ;
        boolean z2;
        C923480a1v ecom;
        List<PreviewExtendArea> listLIZIZ;
        C923480a1v ecom2;
        List<Part> midPart;
        String extraBusiness;
        PreviewExtendArea previewExtendArea = (PreviewExtendArea) obj;
        Object obj2 = null;
        try {
            Gson gsonLIZ = C09E0.LIZ();
            if (previewExtendArea != null) {
                extraBusiness = previewExtendArea.getExtraBusiness();
            } else {
                extraBusiness = null;
            }
            objCreateFailure = (ECPreviewExtendAreaExtra) gsonLIZ.fromJson(extraBusiness, ECPreviewExtendAreaExtra.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.ExtendAreaWidget$getShoppingIconPlatformConfig$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        ECPreviewExtendAreaExtra eCPreviewExtendAreaExtra = (ECPreviewExtendAreaExtra) obj2;
        boolean z3 = false;
        if (previewExtendArea != null && (midPart = previewExtendArea.getMidPart()) != null && !midPart.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (version = previewExtendArea.getVersion()) != null && version.intValue() == 1 && previewExtendArea.getIcontype() == PreviewExtendArea.IconType.Icon.getValue() && !previewExtendArea.useWithTitleConfig()) {
            if (eCPreviewExtendAreaExtra != null && (ecom2 = eCPreviewExtendAreaExtra.getEcom()) != null) {
                jLIZ = ecom2.LIZ();
            } else {
                jLIZ = 0;
            }
            if (jLIZ > 0) {
                if (eCPreviewExtendAreaExtra != null && (ecom = eCPreviewExtendAreaExtra.getEcom()) != null && (listLIZIZ = ecom.LIZIZ()) != null && (!listLIZIZ.isEmpty())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = true;
                }
            }
        }
        return Boolean.valueOf(z3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        C948770agi c948770agiLIZJ;
        C948770agi c948770agiLIZ;
        C948770agi c948770agiLJFF;
        C948680agZ c948680agZ = (C948680agZ) obj;
        ArrayList arrayList = new ArrayList();
        if (c948680agZ != null) {
            c948770agiLIZJ = c948680agZ.LIZJ();
            c948770agiLIZ = c948680agZ.LIZ();
            c948770agiLJFF = c948680agZ.LJFF();
        } else {
            c948770agiLIZJ = null;
            c948770agiLIZ = null;
            c948770agiLJFF = null;
        }
        if (c948770agiLIZJ != null) {
            arrayList.add(c948770agiLIZJ);
        }
        if (c948770agiLIZ != null) {
            arrayList.add(c948770agiLIZ);
        }
        if (c948770agiLJFF != null) {
            arrayList.add(c948770agiLJFF);
        }
        if (arrayList.size() == 1) {
            return new C948570agO((C948770agi) arrayList.get(0), null);
        }
        if (arrayList.size() > 1) {
            ArrayList arrayListLIZJ = C948920agx.LIZJ(arrayList, get$arr$(6));
            Intrinsics.checkNotNullParameter(arrayListLIZJ, "<this>");
            if (arrayListLIZJ.size() == 1) {
                return new C948570agO((C948770agi) arrayListLIZJ.get(0), null);
            }
            C948920agx.LJIILL(arrayList, AFLambdaS435S0000000_22.get$arr$(36));
            return new C948570agO((C948770agi) arrayList.get(0), (C948770agi) arrayList.get(arrayList.size() - 1));
        }
        return new C948570agO(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Keva kevaLIZIZ = LiveRoomDurationRetrieveLogger.LIZIZ();
        Collection collectionValues = LiveRoomDurationRetrieveLogger.LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList(collectionValues);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeJsonObject ");
        sb.append(mutableList);
        LiveRoomDurationRetrieveLogger.LJI(StringBuilderCache.release(sb));
        try {
            if (LiveRoomDurationRetrieveLogger.LIZ().LJ()) {
                Observable.fromCallable(new ACallableS114S0200000_19(kevaLIZIZ, mutableList, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) get$arr$(69), 43), new AConsumerS109S0100000_22((Function1) get$arr$(70), 43));
            } else if (mutableList == null) {
                kevaLIZIZ.erase("live_room_duration_retrieve_logger_key");
            } else {
                kevaLIZIZ.storeString("live_room_duration_retrieve_logger_key", GsonHelper.get().toJson(mutableList));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.de.LiveRoomDurationRetrieveLogger$storeRetrieveLogger$ignore$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot storeGsonObject ");
            sb2.append(List.class.getSimpleName());
            sb2.append(", key=");
            sb2.append("live_room_duration_retrieve_logger_key");
            LiveRoomDurationRetrieveLogger.LJFF(StringBuilderCache.release(sb2), e);
        }
        LiveRoomDurationRetrieveLogger.LJI("storeRetrieveLogger onNext cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        Throwable th = (Throwable) obj;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Keva kevaLIZIZ = LiveRoomDurationRetrieveLogger.LIZIZ();
        Collection collectionValues = LiveRoomDurationRetrieveLogger.LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList(collectionValues);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeJsonObject ");
        sb.append(mutableList);
        LiveRoomDurationRetrieveLogger.LJI(StringBuilderCache.release(sb));
        try {
            if (LiveRoomDurationRetrieveLogger.LIZ().LJ()) {
                Observable.fromCallable(new ACallableS114S0200000_19(kevaLIZIZ, mutableList, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) get$arr$(69), 43), new AConsumerS109S0100000_22((Function1) get$arr$(70), 43));
            } else if (mutableList == null) {
                kevaLIZIZ.erase("live_room_duration_retrieve_logger_key");
            } else {
                kevaLIZIZ.storeString("live_room_duration_retrieve_logger_key", GsonHelper.get().toJson(mutableList));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.de.LiveRoomDurationRetrieveLogger$storeRetrieveLogger$ignore$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot storeGsonObject ");
            sb2.append(List.class.getSimpleName());
            sb2.append(", key=");
            sb2.append("live_room_duration_retrieve_logger_key");
            LiveRoomDurationRetrieveLogger.LJFF(StringBuilderCache.release(sb2), e);
        }
        String str = "storeRetrieveLogger onError cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime);
        Intrinsics.checkNotNull(th);
        LiveRoomDurationRetrieveLogger.LJFF(str, th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$162(kotlin.jvm.internal.AFLambdaS380S0000000_22 r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS380S0000000_22.invoke$162(kotlin.jvm.internal.AFLambdaS380S0000000_22, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS380S0000000_22 aFLambdaS380S0000000_22, Object obj) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        String strValueOf4;
        C948690aga c948690aga = new C948690aga(((Number) obj).longValue() * 1000);
        C948690aga c948690aga2 = new C948690aga();
        if (c948690aga2.LIZIZ() == c948690aga.LIZIZ() && c948690aga2.LJ() == c948690aga.LJ() && c948690aga2.LIZ() == c948690aga.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            if (c948690aga.LIZJ() < 10) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(c948690aga.LIZJ());
                strValueOf3 = StringBuilderCache.release(sb2);
            } else {
                strValueOf3 = String.valueOf(c948690aga.LIZJ());
            }
            sb.append(strValueOf3);
            sb.append(':');
            if (c948690aga.LIZLLL() < 10) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('0');
                sb3.append(c948690aga.LIZLLL());
                strValueOf4 = StringBuilderCache.release(sb3);
            } else {
                strValueOf4 = String.valueOf(c948690aga.LIZLLL());
            }
            sb.append(strValueOf4);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("今天");
            sb4.append(strRelease);
            sb4.append("开播");
            return StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(c948690aga.LJ() + 1);
        sb5.append((char) 26376);
        sb5.append(c948690aga.LIZ());
        sb5.append((char) 26085);
        String strRelease2 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append((char) 21608);
        sb6.append(ComponentsPaidLivePaidLiveInfoKt.LIZ.get(c948690aga.LIZ.get(7) - 1));
        String strRelease3 = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        if (c948690aga.LIZJ() < 10) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append('0');
            sb8.append(c948690aga.LIZJ());
            strValueOf = StringBuilderCache.release(sb8);
        } else {
            strValueOf = String.valueOf(c948690aga.LIZJ());
        }
        sb7.append(strValueOf);
        sb7.append(':');
        if (c948690aga.LIZLLL() < 10) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append('0');
            sb9.append(c948690aga.LIZLLL());
            strValueOf2 = StringBuilderCache.release(sb9);
        } else {
            strValueOf2 = String.valueOf(c948690aga.LIZLLL());
        }
        sb7.append(strValueOf2);
        String strRelease4 = StringBuilderCache.release(sb7);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(strRelease2);
        sb10.append(' ');
        sb10.append(strRelease3);
        sb10.append(strRelease4);
        sb10.append("开播");
        return StringBuilderCache.release(sb10);
    }
}
