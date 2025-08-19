package kotlin.jvm.internal;

import X.AbstractViewOnClickListenerC1702500uIP;
import X.C12MO;
import X.C1702440uIJ;
import X.C1707680uQl;
import X.C1707820uQz;
import X.C1708070uRO;
import X.C1708150uRW;
import X.C1708290uRk;
import X.C1708630uSI;
import X.C1709030uSw;
import X.C1709250uTI;
import X.C1709360uTT;
import X.C1709410uTY;
import X.C1709450uTc;
import X.C1709900uUL;
import X.C1710510uVK;
import X.C1711300uWb;
import X.C1712950uZG;
import X.C1712980uZJ;
import X.C1713000uZL;
import X.C1713070uZS;
import X.C1713080uZT;
import X.C1713140uZZ;
import X.C1713150uZa;
import X.C1713180uZd;
import X.C1716390ueo;
import X.C1716810ufU;
import X.C1716840ufX;
import X.C1716850ufY;
import X.C1717040ufr;
import X.C1717130ug0;
import X.C1718730uia;
import X.C1718990uj0;
import X.C1719190ujK;
import X.C1720090ukm;
import X.C1720120ukp;
import X.C1720150uks;
import X.C1720340ulB;
import X.C1720360ulD;
import X.C1720390ulG;
import X.C1720410ulI;
import X.C1720840ulz;
import X.C1720990umE;
import X.C1721290umi;
import X.C1721370umq;
import X.C1721420umv;
import X.C1723450uqC;
import X.C1726830uve;
import X.C1728150uxm;
import X.C1729040uzD;
import X.C1730280v1D;
import X.C1734270v7e;
import X.C1735280v9H;
import X.C1735380v9R;
import X.C1735700v9x;
import X.C1738670vEk;
import X.C1739630vGI;
import X.C1739920vGl;
import X.C1740330vHQ;
import X.C1740800vIB;
import X.C1741630vJW;
import X.C1742340vKf;
import X.C1742460vKr;
import X.C1747070vSI;
import X.C1747100vSL;
import X.C1748700vUv;
import X.C1750190vXK;
import X.C1750240vXP;
import X.C1750410vXg;
import X.C1750500vXp;
import X.C1753130vc4;
import X.C1753140vc5;
import X.C1753210vcC;
import X.C1753230vcE;
import X.C1753320vcN;
import X.C1754050vdY;
import X.C1754140vdh;
import X.C1754210vdo;
import X.C1838840xqJ;
import X.C1841960xvL;
import X.C1843710xyA;
import X.C1854550yFe;
import X.C20433414qf;
import X.C20437814rN;
import X.C20437914rO;
import X.C400120Ffj;
import X.C409520Fut;
import X.C568800MCl;
import X.C774720UKl;
import X.C848150X8w;
import X.C961180b0j;
import X.C969840bEh;
import X.C969850bEi;
import X.InterfaceC1719220ujN;
import X.InterfaceC1728110uxi;
import X.InterfaceC1737640vD5;
import X.InterfaceC1742480vKt;
import X.InterfaceC1866910yZa;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xelement.text.emoji.DummyEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.LynxBaseEmoji;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.utils.VipListHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMAbReportBtnOptimizeExperiment;
import com.ss.android.ugc.aweme.im.abtest.IMThreadReportBtnOptimize;
import com.ss.android.ugc.aweme.im.abtest.PushEnterChatStrategy;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoClickType;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoEnterFrom;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoShowType;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.SingleRecallNoticeServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.DrawerStateEnum;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AIOfficialTagState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.LikePanelState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadStateV2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TagsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AiMsgLikeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.AudioEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji.GeneralReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.FansGroupEmojiReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.ReplyEmojiState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.AiMsgReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.AIChatLoadingService;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.loader.NitaPreloader;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleObserveUserUpdateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleRoomServiceCombineLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleSendUserActionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UpdateExtServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserLabelServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.format.abtest.EnableFormatGiftServiceSetting;
import com.ss.android.ugc.aweme.im.format.abtest.IMFormatChatRoomComposeExp;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatStreamOpenChatLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatGetRoomStateLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatGiftServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatLiveRoomEventLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatOpenTopicLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatReportLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatSwitchChatModeLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FollowStatusState;
import com.ss.android.ugc.aweme.im.format.tts.FormatDHSpeakServiceLogic;
import com.ss.android.ugc.aweme.im.group.api.exp.ImPublicGroupExperienceOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupIdLogEventSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.FormatChatInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.module.session.readstate.SwitchNotReqException;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.sdk.setting.ImCustomBlockSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarConfigsResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.ExpResult;
import com.ss.android.ugc.aweme.im.utils.ImDiggOperater;
import com.ss.android.ugc.aweme.im.utils.SenderExpResponse;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AFLambdaS392S0000000_34 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(274);
    public final int $t;

    public static AFLambdaS392S0000000_34 get$arr$(int i) {
        AFLambdaS392S0000000_34 aFLambdaS392S0000000_34 = (AFLambdaS392S0000000_34) arr$.get(i);
        if (aFLambdaS392S0000000_34 != null) {
            return aFLambdaS392S0000000_34;
        }
        arr$.compareAndSet(i, null, new AFLambdaS392S0000000_34(i));
        return (AFLambdaS392S0000000_34) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS392S0000000_34(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$188(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$258(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$264(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$265(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$266(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$267(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$268(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ResourcesListAggregationResponse resourcesListAggregationResponse = (ResourcesListAggregationResponse) obj;
        if (resourcesListAggregationResponse != null) {
            C1742340vKf.LIZ = resourcesListAggregationResponse;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1728150uxm it = (C1728150uxm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720150uks postState = (C1720150uks) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1720150uks.LIZ(postState, true, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720150uks postState = (C1720150uks) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1720150uks.LIZ(postState, false, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1721420umv setState = (C1721420umv) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1721420umv.LIZ(setState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1721420umv setState = (C1721420umv) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1721420umv.LIZ(setState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720090ukm postState = (C1720090ukm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return new C1720090ukm(2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720090ukm postState = (C1720090ukm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return new C1720090ukm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
        return EmojiApiUtil.LIZ.generateXEmoji(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720090ukm postState = (C1720090ukm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return new C1720090ukm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720090ukm postState = (C1720090ukm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return new C1720090ukm(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720090ukm postState = (C1720090ukm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return new C1720090ukm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720090ukm postState = (C1720090ukm) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return new C1720090ukm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        PushEnterChatStrategy.LIZ++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AIOfficialTagState setState = (AIOfficialTagState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.text);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        RecommendGroupInviteCardContent.MentionUser it = (RecommendGroupInviteCardContent.MentionUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String userId = it.getUserId();
        if (userId == null) {
            return "";
        }
        return userId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("AchieveFriendCellHolder", "/aweme/v1/im_communication/msg_reactions/msg_ext/set failed: ", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$189(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        RecommendGroupInviteCardContent.MentionUser it = (RecommendGroupInviteCardContent.MentionUser) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String userId = it.getUserId();
        if (userId == null) {
            return "";
        }
        return userId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$190(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709410uTY setState = (C1709410uTY) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709410uTY.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709410uTY setState = (C1709410uTY) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709410uTY.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709410uTY setState = (C1709410uTY) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709410uTY.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1708630uSI.LIZ(FollowStatusState.FOLLOWED, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ChatBot chatBot = (ChatBot) obj;
        Intrinsics.checkNotNullParameter(chatBot, "chatBot");
        return Boolean.valueOf(chatBot.isPetAIBot());
    }

    public static /* bridge */ /* synthetic */ Object invoke$220(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1708630uSI.LIZ(FollowStatusState.REQUSTING, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1708630uSI.LIZ(FollowStatusState.UNFOLLOWED, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1708630uSI.LIZ(FollowStatusState.UNKNOWN, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708070uRO setState = (C1708070uRO) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1708070uRO(FormatChatMode.INVALID);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753210vcC setState = (C1753210vcC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753210vcC.LIZIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713150uZa it = (C1713150uZa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C1721290umi.d;
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SpecialInfo it = (SpecialInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.LJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753210vcC setState = (C1753210vcC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753210vcC.LIZIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1738670vEk c1738670vEk = C1738670vEk.a;
        C1738670vEk.d = null;
        C1738670vEk.e = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$244(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1738670vEk c1738670vEk = C1738670vEk.a;
        C1738670vEk.d = null;
        C1738670vEk.e = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$245(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1717130ug0 it = (C1717130ug0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        PlatformAbility.LIZIZ.getLegacy().LJJIIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$255(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = -2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$256(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isStickTop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753320vcN setState = (C1753320vcN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753320vcN.LIZIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$262(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1843710xyA getAccountVerifyInfoFromUser = (C1843710xyA) obj;
        Intrinsics.checkNotNullParameter(getAccountVerifyInfoFromUser, "$this$getAccountVerifyInfoFromUser");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$269(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ChatBot chatBot = (ChatBot) obj;
        Intrinsics.checkNotNullParameter(chatBot, "chatBot");
        return Boolean.valueOf(chatBot.isPetAIBot());
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof IMMember) {
            return (IMMember) it;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ChatBot it = (ChatBot) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isPetAIBot());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof IMMember) {
            return (IMMember) it;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708290uRk setState = (C1708290uRk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1708290uRk(true, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708290uRk setState = (C1708290uRk) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1708290uRk(false, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ChatBot chatBot = (ChatBot) obj;
        Intrinsics.checkNotNullParameter(chatBot, "chatBot");
        return Boolean.valueOf(chatBot.isPetAIBot());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        return C1702440uIJ.LIZ.LIZ(((Number) obj).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1716840ufX setState = (C1716840ufX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1716840ufX.LIZ(setState, null, null, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, false, null, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        EmojisResponse resp = (EmojisResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        return new C1735380v9R(resp, C1735700v9x.LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712950uZG setState = (C1712950uZG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1712950uZG(false, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712950uZG setState = (C1712950uZG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1712950uZG(true, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1734270v7e setState = (C1734270v7e) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1734270v7e.LIZ(setState, false, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, false, null, 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1712980uZJ setState = (C1712980uZJ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1712980uZJ.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713000uZL setState = (C1713000uZL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1713000uZL(false, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713000uZL setState = (C1713000uZL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1713000uZL(true, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ChatBot chatBot = (ChatBot) obj;
        Intrinsics.checkNotNullParameter(chatBot, "chatBot");
        return Boolean.valueOf(chatBot.isPetAIBot());
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        OnlineSmallEmoji it = (OnlineSmallEmoji) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.showInPanel());
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ChatBot it = (ChatBot) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isPetAIBot());
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709900uUL setState = (C1709900uUL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709900uUL.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709900uUL setState = (C1709900uUL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709900uUL.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709900uUL setState = (C1709900uUL) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709900uUL.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750500vXp setState = (C1750500vXp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1750500vXp.LIZIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750500vXp setState = (C1750500vXp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1750500vXp.LIZIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750500vXp setState = (C1750500vXp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1750500vXp.LIZIZ(setState, false, "该群存在被举报或有风险的行为，短期内已被暂停使用，请谨慎识别群内消息并规范使用", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750500vXp setState = (C1750500vXp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1750500vXp.LIZIZ(setState, false, "该群存在被举报或有风险的行为，已被永久停止使用，请谨慎识别群内消息并规范使用", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMessageForLocalOnly onError: ");
        sb.append((IMError) obj);
        c20437914rO.LIZIZ("MsgSender_Task", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750410vXg setState = (C1750410vXg) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1750410vXg(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1728150uxm setState = (C1728150uxm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1728150uxm.LIZ(setState, null, false, null, false, false, true, 31);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1717040ufr setState = (C1717040ufr) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1717040ufr(false, null, setState.c, setState.d, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1716850ufY setState = (C1716850ufY) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C1716850ufY(false, null, setState.c, setState.d, setState.e, setState.f, setState.g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720840ulz setState = (C1720840ulz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720840ulz.LIZIZ(setState, false, null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720840ulz setState = (C1720840ulz) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720840ulz.LIZIZ(setState, true, null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1726830uve setState = (C1726830uve) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1726830uve(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1719190ujK setState = (C1719190ujK) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1719190ujK(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1719190ujK setState = (C1719190ujK) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1719190ujK(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709250uTI setState = (C1709250uTI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = setState.c;
        setState.getClass();
        return new C1709250uTI(false, z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1711300uWb postState = (C1711300uWb) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1711300uWb(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1711300uWb postState = (C1711300uWb) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1711300uWb(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        boolean z;
        C1721370umq it = (C1721370umq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.b != null && it.a != null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720990umE setState = (C1720990umE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1720990umE(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720990umE setState = (C1720990umE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1720990umE(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753140vc5 setState = (C1753140vc5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1753130vc4 c1753130vc4 = new C1753130vc4(null);
        setState.getClass();
        return new C1753140vc5(false, c1753130vc4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753140vc5 setState = (C1753140vc5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1753130vc4 c1753130vc4 = new C1753130vc4(null);
        setState.getClass();
        return new C1753140vc5(false, c1753130vc4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 1, true, null, 0, null, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, null, 0, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, true, 0, false, null, 0, null, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, -1, false, null, 0, null, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, 0, false, null, 0, null, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, -1, false, null, 0, null, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, -1, false, null, 0, null, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753230vcE setState = (C1753230vcE) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1753230vcE.LIZIZ(setState, false, DrawerStateEnum.DrawerClose.getState(), false, null, 0, null, 57);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, false, null, false, false, false, false, 110);
        c1720120ukpLIZ.i = "forceClose";
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        LikePanelState setState = (LikePanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(null, false, setState.isSender, setState.likeClickInteractor, setState.likeAndReadJumpInteractor, setState.likePanelShowExpandInteractor, setState.hadesRoom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        LikePanelState setState = (LikePanelState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.data, true, setState.isSender, setState.likeClickInteractor, setState.likeAndReadJumpInteractor, setState.likePanelShowExpandInteractor, setState.hadesRoom);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.endText, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, null, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, null, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, "", setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, "", setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, null, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, setState.userAvatars, 3, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, false, null, false, false, false, false, 110);
        c1720120ukpLIZ.i = "forceCloseBigCard";
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.endText, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.endText, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadState setState = (ReadState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.endText, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, null, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, null, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, "", setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, "", setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, null, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.show, setState.endText, setState.userAvatars, 3, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReadStateV2 setState = (ReadStateV2) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.endText, setState.userAvatars, setState.resetMaxAvatar, setState.listLogicApi, setState.clickListener, setState.cacheUserList, setState.msgId);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, true, null, false, false, false, false, 110);
        c1720120ukpLIZ.i = "performHide";
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        TagsState setState = (TagsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.roleTagText, setState.identifyGroup, setState.activeStatusText, setState.fansValueTag, setState.clubState, setState.canClickActiveWithCid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AiMsgLikeState setState = (AiMsgLikeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.msg, setState.isWallpaperFinalSet, setState.showPublish);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720120ukp.LIZ(setState, false, null, false, false, false, false, 111);
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        GeneralReplyEmojiState setState = (GeneralReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.isWallpaperSet, setState.emojiList, setState.click, setState.config);
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        FansGroupEmojiReplyState setState = (FansGroupEmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new FansGroupEmojiReplyState(false, 0, CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        FansGroupEmojiReplyState setState = (FansGroupEmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.bgRes, setState.emojiList, setState.click);
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        FansGroupEmojiReplyState setState = (FansGroupEmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, setState.bgRes, setState.emojiList, setState.click);
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        FansGroupEmojiReplyState setState = (FansGroupEmojiReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.bgRes, setState.emojiList, setState.click);
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ReplyEmojiState(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ReplyEmojiState(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ReplyEmojiState(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ReplyEmojiState(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ReplyEmojiState(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720120ukp.LIZ(setState, false, null, false, false, true, false, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ReplyEmojiState(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ReplyEmojiState setState = (ReplyEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.isWallpaperSet, setState.emojiList, setState.emojiNames, setState.click);
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AiMsgReplyState setState = (AiMsgReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, setState.msg, setState.isWallpaperFinalSet);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AiMsgReplyState setState = (AiMsgReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.msg, setState.isWallpaperFinalSet);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C1720120ukp c1720120ukpLIZ = C1720120ukp.LIZ(setState, true, null, false, true, false, false, 110);
        c1720120ukpLIZ.i = "showBigCard";
        return c1720120ukpLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        InterfaceC1719220ujN attach = (InterfaceC1719220ujN) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        attach.LIZ(ConversationInfoServiceLogic.class);
        attach.LIZ(ChatRoomStateServiceLogic.class);
        attach.LIZJ(UpdateExtServiceLogic.class, RipsServiceLogic.ServiceType.Business);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        InterfaceC1866910yZa scopedData = (InterfaceC1866910yZa) obj;
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        scopedData.LIZLLL(Boolean.class, Boolean.TRUE, "halfMode");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        InterfaceC1719220ujN attach = (InterfaceC1719220ujN) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        attach.LIZ(SingleEnterChatRequestServiceLogic.class);
        attach.LIZ(SingleChatBusinessServiceLogic.class);
        attach.LIZ(SingleUserInfoServiceLogic.class);
        attach.LIZ(SingleUserLabelServiceLogic.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConversationTemp onError: ");
        sb.append((IMError) obj);
        c20437914rO.LIZIZ("MsgSender_Task", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720120ukp.LIZ(setState, false, null, false, false, true, false, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Boolean boolLJZI = ((InfoOtherResponse) obj).LJZI();
        if (boolLJZI != null) {
            boolean zBooleanValue = boolLJZI.booleanValue();
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setIsBubbleUserDiff(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Map<Integer, Long> map = (Map) obj;
        C1754210vdo c1754210vdo = MessageListPerfMonitor.LIZIZ.get(MessageListPerfMonitor.LJIILJJIL(MessageListPerfMonitor.LIZ));
        if (c1754210vdo != null) {
            c1754210vdo.LJJIFFI = map;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C969840bEh postState = (C969840bEh) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C969840bEh(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C969840bEh postState = (C969840bEh) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C969840bEh(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$209(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C969840bEh postState = (C969840bEh) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C969840bEh(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720120ukp setState = (C1720120ukp) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720120ukp.LIZ(setState, false, null, false, false, true, false, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        InterfaceC1866910yZa scopedData = (InterfaceC1866910yZa) obj;
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        scopedData.LIZLLL(Boolean.class, Boolean.FALSE, "isSilent");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FollowStatusState followStatusState = FollowStatusState.REQUSTING;
        setState.getClass();
        return C1708630uSI.LIZ(followStatusState, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FollowStatusState followStatusState = FollowStatusState.FOLLOWED;
        setState.getClass();
        return C1708630uSI.LIZ(followStatusState, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FollowStatusState followStatusState = FollowStatusState.UNFOLLOWED;
        setState.getClass();
        return C1708630uSI.LIZ(followStatusState, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FollowStatusState followStatusState = FollowStatusState.FOLLOWED;
        setState.getClass();
        return C1708630uSI.LIZ(followStatusState, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1708630uSI setState = (C1708630uSI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        FollowStatusState followStatusState = FollowStatusState.REQUSTING;
        setState.getClass();
        return C1708630uSI.LIZ(followStatusState, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C969850bEi setState = (C969850bEi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969850bEi(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C969850bEi setState = (C969850bEi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969850bEi(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C969850bEi setState = (C969850bEi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969850bEi(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$232(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        long jLongValue;
        C12MO it = (C12MO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Long lLIZ = ((C1708150uRW) it.LIZ).LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = -1;
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$233(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C400120Ffj c400120Ffj = (C400120Ffj) obj;
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        Intrinsics.checkNotNull(c400120Ffj);
        iMKevaConfigLIZ.setIMPushBusinessModel(c400120Ffj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SpecialKeywordConf it = (SpecialKeywordConf) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<SpecialInfo> listLIZJ = it.LIZJ();
        if (listLIZJ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZJ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SessionInfo it = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((C1709450uTc) IMThreadReportBtnOptimize.LIZIZ.getValue()).LIZJ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753320vcN setState = (C1753320vcN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1753320vcN(null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkShowChatCallEntrance result: ");
        sb.append(zBooleanValue);
        IMLog.i("RtcChatCallHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$254(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteSingleUserCard:");
        sb.append((String) obj);
        IMLog.i("SubscriptionMessageFG", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$257(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ViewGroup.MarginLayoutParams updateLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
        updateLayoutParams.width = UExKt.LIZIZ(56);
        updateLayoutParams.height = UExKt.LIZIZ(56);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1753320vcN setState = (C1753320vcN) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1753320vcN(null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$270(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = ImDiggOperater.LIZ;
        if (ImDiggOperater.LIZ) {
            it.removeOtherParam("key_im_digg_info");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713080uZT setState = (C1713080uZT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1713080uZT(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750240vXP setState = (C1750240vXP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1750240vXP.LIZIZ(setState, false, null, null, null, null, null, false, 126);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750240vXP setState = (C1750240vXP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1750240vXP.LIZIZ(setState, true, null, null, null, null, null, false, 126);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1716810ufU setState = (C1716810ufU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1716810ufU(null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1716810ufU setState = (C1716810ufU) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1716810ufU(null, null, null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713180uZd setState = (C1713180uZd) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1713180uZd.LIZ(setState, null, null, null, null, null, 17);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713140uZZ setState = (C1713140uZZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1713140uZZ.LIZ(setState, null, null, null, false, 9);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709360uTT setState = (C1709360uTT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709360uTT.LIZIZ(setState, false, null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1709360uTT setState = (C1709360uTT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1709360uTT.LIZIZ(setState, true, null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1718990uj0 postState = (C1718990uj0) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1718990uj0(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1718990uj0 postState = (C1718990uj0) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1718990uj0(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1735280v9H setState = (C1735280v9H) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1735280v9H(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1735280v9H setState = (C1735280v9H) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1735280v9H(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS setState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS setState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1713070uZS(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1713070uZS postState = (C1713070uZS) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1713070uZS(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1730280v1D setState = (C1730280v1D) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ImActionInfo imActionInfo = setState.a;
        String str = setState.b;
        Boolean bool = Boolean.TRUE;
        return new C1730280v1D(imActionInfo, str, bool, bool);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1718730uia setState = (C1718730uia) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.FALSE;
        List<ServiceComponentSingleConf> list = setState.c;
        setState.getClass();
        return new C1718730uia(bool, false, list);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720410ulI setState = (C1720410ulI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720410ulI.LIZ(setState, false, 0, null, null, false, false, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720410ulI setState = (C1720410ulI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720410ulI.LIZ(setState, false, 0, null, null, false, false, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720410ulI setState = (C1720410ulI) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720410ulI.LIZ(setState, true, 0, null, null, false, false, 62);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720390ulG setState = (C1720390ulG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720390ulG.LIZ(setState, false, 0, 0, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720360ulD setState = (C1720360ulD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720360ulD.LIZ(setState, false, 0L, false, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720360ulD setState = (C1720360ulD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720360ulD.LIZ(setState, false, 0L, true, 3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720360ulD setState = (C1720360ulD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720360ulD.LIZ(setState, false, 0L, false, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720360ulD setState = (C1720360ulD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720360ulD.LIZ(setState, true, 0L, false, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1720360ulD setState = (C1720360ulD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1720360ulD.LIZ(setState, false, 0L, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1716390ueo setState = (C1716390ueo) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = setState.a;
        setState.getClass();
        return new C1716390ueo(i, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1750410vXg setState = (C1750410vXg) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1750410vXg(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        final C1742460vKr c1742460vKrCreate;
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1742480vKt interfaceC1742480vKt = (InterfaceC1742480vKt) ServiceManager.getService(InterfaceC1742480vKt.class);
        if (interfaceC1742480vKt != null && (c1742460vKrCreate = interfaceC1742480vKt.create(it)) != null) {
            return new ILynxEmojiAdapter(c1742460vKrCreate) { // from class: X.0vM0
                public static final /* synthetic */ int LIZIZ = 0;
                public final InterfaceC1743180vM1 LIZ;

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final int getAllEmojiCount() {
                    return this.LIZ.getAllEmojiCount();
                }

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final String getEmojiResourceMd5() {
                    return this.LIZ.getEmojiResourceMd5();
                }

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final Drawable getTabIcon(Context context) {
                    return this.LIZ.getTabIcon(context);
                }

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final boolean isValidEmojiText(String str) {
                    return this.LIZ.isValidEmojiText(str);
                }

                {
                    Intrinsics.checkNotNullParameter(c1742460vKrCreate, "adapterWrapper");
                    this.LIZ = c1742460vKrCreate;
                }

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final Drawable getRealDrawable(Context context, String str) {
                    return this.LIZ.getRealDrawable(context, str);
                }

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final List<LynxBaseEmoji> loadBaseEmoji(int i, int i2) {
                    List<C01PJ> listLoadBaseEmoji = this.LIZ.loadBaseEmoji(i, i2);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmoji, 10));
                    for (C01PJ c01pj : listLoadBaseEmoji) {
                        LynxBaseEmoji lynxBaseEmoji = new LynxBaseEmoji();
                        lynxBaseEmoji.setIconId(c01pj.LIZ);
                        lynxBaseEmoji.setLocalFilePath(c01pj.LIZIZ);
                        lynxBaseEmoji.setText(c01pj.LIZJ);
                        arrayList.add(lynxBaseEmoji);
                    }
                    return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                }

                @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
                public final List<LynxBaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
                    List<C01PJ> listLoadBaseEmojiAndEnsureSize = this.LIZ.loadBaseEmojiAndEnsureSize(list, i);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmojiAndEnsureSize, 10));
                    for (C01PJ c01pj : listLoadBaseEmojiAndEnsureSize) {
                        LynxBaseEmoji lynxBaseEmoji = new LynxBaseEmoji();
                        lynxBaseEmoji.setIconId(c01pj.LIZ);
                        lynxBaseEmoji.setLocalFilePath(c01pj.LIZIZ);
                        lynxBaseEmoji.setText(c01pj.LIZJ);
                        arrayList.add(lynxBaseEmoji);
                    }
                    return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                }
            };
        }
        return new DummyEmojiAdapter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C774720UKl c774720UKl = (C774720UKl) ((C409520Fut) obj).LIZ();
        if (c774720UKl != null) {
            C1740800vIB.LIZ = c774720UKl.LIZ();
            boolean z = false;
            if (c774720UKl.LIZ() != null && (!r0.isEmpty())) {
                z = true;
            }
            VipListHelper.LIZ = z;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String string;
        String string2;
        AbstractViewOnClickListenerC1702500uIP it = (AbstractViewOnClickListenerC1702500uIP) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = it.itemView.getTag(R.id.k5t);
        String str = "";
        if (tag == null || (string = tag.toString()) == null) {
            string = "";
        }
        Object tag2 = it.itemView.getTag(R.id.k5s);
        if (tag2 != null && (string2 = tag2.toString()) != null) {
            str = string2;
        }
        return new C1729040uzD("createHolder", string, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, setState.uri, setState.resId, setState.showAiIcon, setState.uiEnable, setState.contentDesc, 8, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, setState.uri, Integer.valueOf(R.drawable.im_ic_img_signin_defaultavatar), false, setState.uiEnable, setState.contentDesc, setState.visibility, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, setState.uri, setState.resId, setState.showAiIcon, setState.uiEnable, setState.contentDesc, 8, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AvatarState setState = (AvatarState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, setState.uri, setState.resId, setState.showAiIcon, setState.uiEnable, setState.contentDesc, 8, setState.clickListener, setState.longClickListener, setState.doubleClickListener, setState.blurAvatar, setState.blurRadius);
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        AudioEmojiState setState = (AudioEmojiState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isSender, false, setState.isAudioEmoji, setState.playUUid, setState.message, setState.mSessionInfo, setState.audioEmojiContent, setState.wallpaperRes, setState.wallpaperResDefault, setState.playCallback, setState.roomStateChangedCallback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        VoiceAndTextState setState = (VoiceAndTextState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.msg, setState.voiceSessionInfo, setState.content, setState.isSelf, Boolean.TRUE, setState.playIcon, setState.pauseIcon, setState.voiceWaveSize, setState.voiceTimeText, setState.textColor, setState.lineColor, setState.showMsgBubble, setState.notifyVisibleCallback, setState.textClickSelectAllListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        VoiceAndTextState resumeState = (VoiceAndTextState) obj;
        Intrinsics.checkNotNullParameter(resumeState, "$this$resumeState");
        return resumeState.copy(resumeState.msg, resumeState.voiceSessionInfo, resumeState.content, resumeState.isSelf, Boolean.FALSE, resumeState.playIcon, resumeState.pauseIcon, resumeState.voiceWaveSize, resumeState.voiceTimeText, resumeState.textColor, resumeState.lineColor, resumeState.showMsgBubble, resumeState.notifyVisibleCallback, resumeState.textClickSelectAllListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Context context = (Context) obj;
        if (context != null) {
            IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryInitPreloadContext preloadContextOpt WeakReference context ");
            sb.append(context);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            NitaPreloader nitaPreloader = NitaPreloader.LIZIZ;
            WeakReference<Context> weakReference = new WeakReference<>(context);
            nitaPreloader.getClass();
            NitaPreloader.LIZJ = weakReference;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$199(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null && iMUser.getFollowStatus() == 2 && !iMUser.isEnterprise()) {
            EmojiServiceProxy.get().LIZLLL();
            C1740330vHQ c1740330vHQ = C1740330vHQ.LIZ;
            String secUid = iMUser.getSecUid();
            Boolean boolValueOf = Boolean.valueOf(iMUser.getHasVirtualAvatar());
            IMUser.Companion.getClass();
            c1740330vHQ.LJ(IMUser.Companion.LIZLLL(iMUser), boolValueOf, secUid);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Throwable th = (Throwable) obj;
        HashMap map = new HashMap();
        map.put("error_msg", "report error send msg");
        map.put("error_desc", th);
        C568800MCl.LJIIJ("send_msg_error", map);
        CrashlyticsWrapper.catchException(new RuntimeException(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C12MO c12mo = (C12MO) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interrupt success, ");
        sb.append(c12mo.logId);
        IMLog.i("FormatInterruptChatLogic", StringBuilderCache.release(sb));
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        C1707820uQz.LJI(FormatMonitorData.Interrupt, c12mo.logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interrupt failed, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog.i("FormatInterruptChatLogic", StringBuilderCache.release(sb));
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        C1707820uQz.LJ(FormatMonitorData.Interrupt, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C12MO c12mo = (C12MO) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口成功， logid ");
        sb.append(c12mo.logId);
        IMLog.LIZIZ("FormatLongClickFunBtnServiceLogic", StringBuilderCache.release(sb));
        EventBusWrapper.post(new C1707680uQl(InterruptSource.BeDeleted));
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        C1707820uQz.LJI(FormatMonitorData.DeleteHistory, c12mo.logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口失败, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog.e("FormatLongClickFunBtnServiceLogic", StringBuilderCache.release(sb));
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        C1707820uQz.LJ(FormatMonitorData.DeleteHistory, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SingleSessionInfo singleSessionInfo;
        FormatChatInfo formatRoomInfo;
        SessionInfo sessionInfo = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        boolean z = false;
        if (ABFormatPublishExp.LIZ() && (!(sessionInfo instanceof SingleSessionInfo) || (singleSessionInfo = (SingleSessionInfo) sessionInfo) == null || (formatRoomInfo = singleSessionInfo.getFormatRoomInfo()) == null || !formatRoomInfo.getBlockFormatPost())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$230(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C12MO c12mo = (C12MO) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口成功， logid ");
        sb.append(c12mo.logId);
        IMLog.LIZIZ("IMInternalFormatServiceImpl", StringBuilderCache.release(sb));
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        C1707820uQz.LJI(FormatMonitorData.ClearHistory, c12mo.logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求接口失败, ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        IMLog.e("IMInternalFormatServiceImpl", StringBuilderCache.release(sb));
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
        C1707820uQz.LJ(FormatMonitorData.ClearHistory, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String strLIZIZ = C1841960xvL.LIZIZ(it);
        boolean z = false;
        Conversation conversationLJIILL = c20433414qfLIZ.LJIILL(strLIZIZ, false);
        if (ConversationExtKt.LLILZ(conversationLJIILL) && conversationLJIILL != null && conversationLJIILL.isMute() && !conversationLJIILL.isStickTop()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$246(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        GroupSessionInfo groupSessionInfo = (GroupSessionInfo) obj;
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        new C1854550yFe();
        C1854550yFe.LJIILL(String.valueOf(groupSessionInfo.getGroupOwnerId()), GeckoXAdapter.INVALID_BUCKET_ID, "chat", "", "click_left_corner");
        C1748700vUv.LIZ.LJII(String.valueOf(groupSessionInfo.getGroupOwnerId()), groupSessionInfo.getConversationId(), "", false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.READ_STATE, "req switch", null);
            return PlatformAbility.LIZIZ.getProfile().LJJJ();
        }
        Single singleError = Single.error(new SwitchNotReqException());
        Intrinsics.checkNotNull(singleError);
        return singleError;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        boolean z;
        BaseResponse rsp = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("req switch res = ");
        sb.append(rsp.status_code);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Lazy lazy = IMSetReadStateExp.LIZ;
        if (rsp.status_code != 0) {
            z = true;
        } else {
            z = false;
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setReadSwitchDirty(z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Throwable th = (Throwable) obj;
        if (!(th instanceof SwitchNotReqException)) {
            Lazy lazy = IMSetReadStateExp.LIZ;
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setReadSwitchDirty(true);
        }
        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail ");
        sb.append(th);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$252(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        State state = (State) obj;
        Intrinsics.checkNotNull(state);
        Intrinsics.checkNotNullParameter(state, "state");
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        String name = state.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        iMKevaConfigLIZ.saveByParcel(name, state, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$253(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SystemContent.Key it = (SystemContent.Key) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1747070vSI c1747070vSILIZ = C1747100vSL.LIZ(ImBanInfoEnterFrom.MESSAGE.getValue());
        c1747070vSILIZ.LIZIZ(ImBanInfoShowType.TOP_BAR);
        ImBanInfoClickType type = ImBanInfoClickType.DETAIL;
        Intrinsics.checkNotNullParameter(type, "type");
        c1747070vSILIZ.LIZLLL = type;
        c1747070vSILIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$259(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String strLIZIZ = C1841960xvL.LIZIZ(it);
        boolean z = false;
        Conversation conversationLJIILL = c20433414qfLIZ.LJIILL(strLIZIZ, false);
        if (ConversationExtKt.LLILZ(conversationLJIILL) && conversationLJIILL != null && conversationLJIILL.isMute() && !conversationLJIILL.isStickTop()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$260(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        boolean zLIZ;
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isGroupChat() && C1838840xqJ.LIZIZ.LIZJ().LJIIJ(it)) {
            zLIZ = true;
        } else {
            zLIZ = C1709030uSw.LIZ(it);
        }
        return Boolean.valueOf(!zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$261(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        if (((BaseResponse) obj).status_code == 0) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            AhaUtil.Companion.getClass();
            c1754050vdYLJ.LIZ.storeLong("key_custom_block_guide_hide_until", C848150X8w.LIZ().LIZ + (((C961180b0j) ImCustomBlockSettings.LIZIZ.getValue()).LIZIZ() * 86400000));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$263(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object any) {
        Intrinsics.checkNotNullParameter(any, "any");
        boolean z = false;
        if (any instanceof Conversation) {
            Conversation conversation = (Conversation) any;
            if (ConversationExtKt.LLILZ(conversation) && conversation.isMute() && !conversation.isStickTop()) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$272(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Throwable th = (Throwable) obj;
        HashMap map = new HashMap();
        map.put("error_msg", "report error send msg");
        map.put("error_desc", th);
        C568800MCl.LJIIJ("send_msg_error", map);
        CrashlyticsWrapper.catchException(new RuntimeException(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$273(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Throwable th = (Throwable) obj;
        HashMap map = new HashMap();
        map.put("error_msg", "report error");
        map.put("error_desc", th);
        C568800MCl.LJIIJ("send_msg_error", map);
        CrashlyticsWrapper.catchException(new RuntimeException(th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SingleSessionInfo singleSessionInfo;
        SessionInfo sessionInfo = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        String conversationId = sessionInfo.getConversationId();
        IMUser fromUser = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null) {
            fromUser = singleSessionInfo.getFromUser();
        }
        return Boolean.valueOf(IMAbReportBtnOptimizeExperiment.LIZLLL(fromUser, conversationId));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        boolean zLIZ;
        SessionInfo sessionInfo = (SessionInfo) obj;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (sessionInfo.isSingleChat()) {
            zLIZ = false;
        } else {
            zLIZ = C1838840xqJ.LIZIZ.config().LIZ(sessionInfo.getConversationId());
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        Map.Entry it = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1720340ulB c1720340ulB = new C1720340ulB();
        c1720340ulB.LIZJ = (String) it.getKey();
        c1720340ulB.LIZIZ = HadesEmojiResManager.LJ((String) it.getValue());
        return c1720340ulB;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String conversationId;
        HashSet<IMEnum.ConversationChangeReason> hashSet;
        C1710510uVK c1710510uVK = (C1710510uVK) obj;
        UpdateConversationInfo updateConversationInfo = c1710510uVK.LIZIZ;
        Conversation conversation = c1710510uVK.LIZ;
        if (B2CLibraConfigUtils.LIZIZ() && updateConversationInfo != null && ((updateConversationInfo.getOldReason() == 3 || ((hashSet = updateConversationInfo.LJFF) != null && hashSet.contains(IMEnum.ConversationChangeReason.MARK_READ))) && ConversationExtKt.LJLL(conversation))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StrangerReach-Test, mark read, clear ReachMsg flag for conversation:");
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            sb.append(conversationId);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (conversation != null) {
                ConversationExtKt.LLLII(conversation, "a:s_un_read_b2c_stranger_reach_msg", "", true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        boolean z;
        Boolean boolValueOf;
        Conversation conversation = (Conversation) obj;
        if (ConversationExtKt.LLIIII(conversation) && !ConversationExtKt.LLII(conversation)) {
            z = true;
        } else {
            z = false;
            IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filter:群聊不可用：isMember:");
            Boolean boolValueOf2 = null;
            if (conversation != null) {
                boolValueOf = Boolean.valueOf(conversation.isMember());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", isBanned:");
            sb.append(C1838840xqJ.LIZIZ.LIZJ().LJII(conversation));
            sb.append("isDissolved:");
            if (conversation != null) {
                boolValueOf2 = Boolean.valueOf(conversation.isDissolved());
            }
            sb.append(boolValueOf2);
            sb.append("，isGroupMuted：");
            sb.append(ConversationExtKt.LLII(conversation));
            IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        String uid;
        Disposable disposable;
        IMUser iMUser = (IMUser) obj;
        C1738670vEk c1738670vEk = C1738670vEk.a;
        if (ImGroupIdLogEventSetting.LIZ()) {
            String str = C1738670vEk.e;
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(str, uid)) {
                Disposable disposable2 = C1738670vEk.f;
                if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = C1738670vEk.f) != null) {
                    disposable.dispose();
                }
            } else {
                C1738670vEk.d = null;
                C1738670vEk.e = null;
            }
            if (iMUser == null || iMUser.getFollowStatus() != 2) {
                C1738670vEk.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        final FloatingBarConfigsResponse floatingBarConfigsResponse = (FloatingBarConfigsResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestFloatingBarTemplate success:");
        sb.append(floatingBarConfigsResponse.getFloatingBarConfigs());
        sb.append("，, optExp:");
        sb.append(ImPublicGroupExperienceOptExp.LIZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (ImPublicGroupExperienceOptExp.LIZ()) {
            ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0vci
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().saveFloatingBarTemplate(GsonUtil.LJIIIZ(floatingBarConfigsResponse.getFloatingBarConfigs()));
                }
            });
        } else {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().saveFloatingBarTemplate(GsonUtil.LJIIIZ(floatingBarConfigsResponse.getFloatingBarConfigs()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$271(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        SenderExpResponse senderExpResponse = (SenderExpResponse) obj;
        if (senderExpResponse.getIgnore()) {
            C1754140vdh.LJFF();
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("key_reverse_pull_time", System.currentTimeMillis());
        } else {
            Map<String, ExpResult> expMap = senderExpResponse.getExpMap();
            if (expMap != null) {
                for (Map.Entry<String, ExpResult> entry : expMap.entrySet()) {
                    C1754140vdh.LJ(entry);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ReverseSenderExpHelper pullExpValueInternal value = ");
                    sb.append(entry.getValue());
                    sb.append(", key = ");
                    sb.append(entry.getKey());
                    IMLog.i(StringBuilderCache.release(sb));
                }
            }
            List<String> list = C1754140vdh.LIZ;
            Task.call(new Callable() { // from class: X.0vdg
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    if (C1754140vdh.LJI()) {
                        LruCache lruCache = new LruCache(C1754140vdh.LIZIZ);
                        for (Map.Entry<String, C1744260vNl<String>> entry2 : C1754140vdh.LIZLLL.entrySet()) {
                            Map<String, Object> mapSnapshot = entry2.getValue().snapshot();
                            Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
                            for (Map.Entry<String, Object> entry3 : mapSnapshot.entrySet()) {
                                ExpResult expResult = (ExpResult) lruCache.get(entry3.getKey());
                                if (expResult == null) {
                                    expResult = new ExpResult(new LinkedHashMap());
                                }
                                C03XR.LIZ(expResult, new ExpResult((Map<String, Boolean>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to(entry2.getKey(), Boolean.TRUE))));
                                lruCache.put(entry3.getKey(), expResult);
                            }
                        }
                        C1754050vdY.LJ().LJLJLLL(lruCache.snapshot());
                    } else {
                        C1754050vdY.LJ().LJLJLLL(C1754140vdh.LIZJ.snapshot());
                    }
                    C1754050vdY.LJ().LIZ.storeLong("key_reverse_pull_time", System.currentTimeMillis());
                    return Unit.INSTANCE;
                }
            }, ThreadPoolHelper.getIOExecutor());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if ((!r3.getHasNetMarkRead()) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$43(kotlin.jvm.internal.AFLambdaS392S0000000_34 r3, java.lang.Object r4) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r4 = r0.LJII(r4)
            if (r4 == 0) goto L6d
            com.google.gson.Gson r0 = X.C1743770vMy.LIZ
            com.ss.android.ugc.aweme.im.sdk.module.session.LastMessageProperty r3 = X.C1743770vMy.LJIIIIZZ(r4)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "markread "
            r2.append(r0)
            r1 = 0
            if (r3 == 0) goto L6b
            java.lang.String r0 = r3.getKey()
        L27:
            r2.append(r0)
            r0 = 32
            r2.append(r0)
            if (r3 == 0) goto L39
            boolean r0 = r3.getHasMarkRead()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L39:
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r3 == 0) goto L6d
            boolean r1 = r3.getHasMarkRead()
            r0 = 1
            if (r1 == 0) goto L64
            boolean r0 = r3.getHasNetMarkRead()
            r0 = r0 ^ 1
            if (r0 == 0) goto L6d
        L54:
            java.lang.String r0 = "req dm like markread"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi r2 = com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil.LIZ
            long r0 = r4.getConversationShortId()
            io.reactivex.Observable r0 = r2.msgDmlikeMarkRead(r0)
            return r0
        L64:
            r3.setMark_read(r0)
            X.C1743770vMy.LJIIJ(r4, r3)
            goto L54
        L6b:
            r0 = r1
            goto L27
        L6d:
            java.lang.String r0 = "no req"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            io.reactivex.Observable r0 = io.reactivex.Observable.empty()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS392S0000000_34.invoke$43(kotlin.jvm.internal.AFLambdaS392S0000000_34, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        C1739630vGI c1739630vGI;
        BaseEmoji baseEmoji = (BaseEmoji) obj;
        Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            InterfaceC1737640vD5 emoji = PlatformAbility.LIZIZ.getEmoji();
            String str = null;
            AIEmojiRouteParam aIEmojiRouteParam = new AIEmojiRouteParam(null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null);
            if ((baseEmoji instanceof C1739630vGI) && (c1739630vGI = (C1739630vGI) baseEmoji) != null) {
                str = c1739630vGI.LJIIJJI;
            }
            aIEmojiRouteParam.setArtID(str);
            aIEmojiRouteParam.setEnterFrom("chat");
            aIEmojiRouteParam.setEnterMethod("emoji_panel");
            emoji.LIZLLL(topActivity, "emoji_panel", true, aIEmojiRouteParam);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        ApiServerException apiServerException;
        Throwable th = (Throwable) obj;
        C1739920vGl.LIZ().LIZ.edit().putLong("key_gif_search_hot_words_ts", System.currentTimeMillis()).commit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryLoadAllGifSearchKeyFromServer onError: error=");
        sb.append(th.getMessage());
        sb.append(", response=");
        String response = null;
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(AFLambdaS392S0000000_34 aFLambdaS392S0000000_34, Object obj) {
        InterfaceC1719220ujN attach = (InterfaceC1719220ujN) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            if (!IMFormatChatRoomComposeExp.LIZ()) {
                attach.LIZ(SingleEnterChatRequestServiceLogic.class);
                attach.LIZ(SingleChatBusinessServiceLogic.class);
                attach.LIZ(SingleUserInfoServiceLogic.class);
                attach.LIZ(SingleUserLabelServiceLogic.class);
            } else {
                attach.LIZ(FormatEnterChatRequestServiceLogic.class);
                attach.LIZ(FormatBusinessServiceLogic.class);
                attach.LIZ(FormatUserInfoServiceLogic.class);
            }
        } else {
            if (!IMFormatChatRoomComposeExp.LIZ()) {
                attach.LIZ(SingleEnterChatRequestServiceLogic.class);
                attach.LIZ(SingleChatBusinessServiceLogic.class);
                attach.LIZ(SingleUserInfoServiceLogic.class);
                attach.LIZ(SingleUserLabelServiceLogic.class);
                attach.LIZJ(SingleRecallNoticeServiceLogic.class, RipsServiceLogic.ServiceType.Business);
                attach.LIZJ(SingleTypingServiceLogic.class, RipsServiceLogic.ServiceType.Business);
                attach.LIZJ(SingleObserveUserUpdateServiceLogic.class, RipsServiceLogic.ServiceType.Business);
            } else {
                attach.LIZ(FormatEnterChatRequestServiceLogic.class);
                attach.LIZ(FormatBusinessServiceLogic.class);
                attach.LIZ(FormatUserInfoServiceLogic.class);
            }
            attach.LIZJ(SingleSendUserActionServiceLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatStreamOpenChatLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatDHSpeakServiceLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatInterruptChatServiceLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatGetRoomStateLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatSwitchChatModeLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatReportLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatLiveRoomEventLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(AIChatLoadingService.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(AICommonServiceLogic.class, RipsServiceLogic.ServiceType.Business);
            attach.LIZJ(FormatOpenTopicLogic.class, RipsServiceLogic.ServiceType.Business);
            if (((Boolean) EnableFormatGiftServiceSetting.LIZ.getValue()).booleanValue()) {
                attach.LIZJ(FormatGiftServiceLogic.class, RipsServiceLogic.ServiceType.Business);
            }
            if (!IMFormatChatRoomComposeExp.LIZ()) {
                attach.LIZJ(SingleRoomServiceCombineLogic.class, RipsServiceLogic.ServiceType.Business);
            }
        }
        return Unit.INSTANCE;
    }
}
