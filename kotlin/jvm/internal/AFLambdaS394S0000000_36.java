package kotlin.jvm.internal;

import X.AbstractC1814050xCK;
import X.AbstractC1820110xM6;
import X.AbstractC1851800yBD;
import X.AbstractC1860890yPs;
import X.C0FQE;
import X.C0K4F;
import X.C0KA0;
import X.C1682500tm9;
import X.C1708080uRP;
import X.C1721260umf;
import X.C1738740vEr;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1758570vkq;
import X.C1819780xLZ;
import X.C1819860xLh;
import X.C1822560xQ3;
import X.C1826210xVw;
import X.C1827270xXe;
import X.C1835810xlQ;
import X.C1840800xtT;
import X.C1842120xvb;
import X.C1844510xzS;
import X.C1845510y14;
import X.C1845520y15;
import X.C1845530y16;
import X.C1848980y6f;
import X.C1849320y7D;
import X.C1851400yAZ;
import X.C1852670yCc;
import X.C1853560yE3;
import X.C1854740yFx;
import X.C1855180yGf;
import X.C1855750yHa;
import X.C1856430yIg;
import X.C1856440yIh;
import X.C1857800yKt;
import X.C1857810yKu;
import X.C1857860yKz;
import X.C1857930yL6;
import X.C1859550yNi;
import X.C1860620yPR;
import X.C1862450ySO;
import X.C1863050yTM;
import X.C1864010yUu;
import X.C1864300yVN;
import X.C1864820yWD;
import X.C1865360yX5;
import X.C1865420yXB;
import X.C1866330yYe;
import X.C1866550yZ0;
import X.C1866710yZG;
import X.C1892540zEv;
import X.C20541515Ji;
import X.C522410KUa;
import X.C555440Ljf;
import X.C561100Lsn;
import X.C969890bEm;
import X.InterfaceC1719220ujN;
import X.InterfaceC1721300umj;
import X.InterfaceC1728110uxi;
import X.InterfaceC1820180xMD;
import X.InterfaceC1866910yZa;
import Y.ACallableS423S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.basic.eventbus.EventAdapterManager;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.common.notification.XrNotificationRequestAbandonReason;
import com.bytedance.android.xr.common.notification.XrNotificationRequestManager;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.android.xr.xrsdk_api.model.Participant;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrMissCallSafeSetting;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ABIMFixChatRoomTopAnrExp;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeQualifiedResponse;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.business.b2c.libra.GetServiceLibraConfigResponse;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.group.api.exp.ImJoinGroupReportToastSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatSelectGroupPanelSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatColdStartManager;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerCellStateServiceLogic;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.im.rips.priority.config.RipsNode;
import com.ss.android.ugc.aweme.im.rips.session.config.TitleBarDefault;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageMenuConf;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RecUserManagerPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.ImSkylightPreloader;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.DuoShanNoticePushBannerState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupImageUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.customerserve.CustomerServeLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans.FansGroupAssistantEntry;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans.FansGroupAssistantLayoutUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.fans.FansGroupAssistantLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.search.SearchUI;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupMemberActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupMemberActiveResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListEntrance;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.message.widget.popview.control.NoticeFoldFrequencyControl;
import com.ss.android.ugc.aweme.message2.onlinelist.OnlineListMonitor;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public class AFLambdaS394S0000000_36 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(165);
    public final int $t;

    public static AFLambdaS394S0000000_36 get$arr$(int i) {
        AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = (AFLambdaS394S0000000_36) arr$.get(i);
        if (aFLambdaS394S0000000_36 != null) {
            return aFLambdaS394S0000000_36;
        }
        arr$.compareAndSet(i, null, new AFLambdaS394S0000000_36(i));
        return (AFLambdaS394S0000000_36) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS394S0000000_36(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ViewModel viewModel = (ViewModel) obj;
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        return viewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Number) obj).intValue();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        return C1859550yNi.LJII(((Boolean) obj).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1862450ySO.LIZIZ(((C1864010yUu) obj).LIZ, "tab_change", "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1862450ySO.LIZIZ(((C1864010yUu) obj).LIZ, "tab_change", "click");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856440yIh setState = (C1856440yIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1856440yIh.LIZ(setState, false, "", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856440yIh setState = (C1856440yIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1856440yIh.LIZ(setState, false, "auto_exit", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856440yIh setState = (C1856440yIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1856440yIh.LIZ(setState, false, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856440yIh setState = (C1856440yIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1856440yIh.LIZ(setState, true, null, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856440yIh setState = (C1856440yIh) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1856440yIh.LIZ(setState, false, "show", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e("TopOnlineUserList", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof IMContact) {
            return (IMContact) it;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof IMContact) {
            return (IMContact) it;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1738740vEr it = (C1738740vEr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1738740vEr it = (C1738740vEr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1853560yE3 setState = (C1853560yE3) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1853560yE3.LIZ(setState, false, null, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1827270xXe createStickerHolderItemView = (C1827270xXe) obj;
        Intrinsics.checkNotNullParameter(createStickerHolderItemView, "$this$createStickerHolderItemView");
        createStickerHolderItemView.setEnableText(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        final ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new BaseStickerViewHolder<Object>(parent) { // from class: X.0xV1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new View(parent.getContext()));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Intrinsics.checkNotNullParameter((FrameLayout.LayoutParams) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Intrinsics.checkNotNullParameter((C1827270xXe) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Intrinsics.checkNotNullParameter((FrameLayout.LayoutParams) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Intrinsics.checkNotNullParameter((C1827270xXe) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Intrinsics.checkNotNullParameter((FrameLayout.LayoutParams) obj, "<this>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1827270xXe createNewStickerHolderItemViewV2 = (C1827270xXe) obj;
        Intrinsics.checkNotNullParameter(createNewStickerHolderItemViewV2, "$this$createNewStickerHolderItemViewV2");
        createNewStickerHolderItemViewV2.setTextSize(11);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        GenericEffectPanelModel it = (GenericEffectPanelModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        AbstractC1814050xCK it = (AbstractC1814050xCK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        XrFeedShareSceneManager.a.getClass();
        XrFeedShareSceneManager.q = (String) obj;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857860yKz postState = (C1857860yKz) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1857860yKz.LIZIZ(postState, false, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857860yKz postState = (C1857860yKz) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1857860yKz.LIZIZ(postState, true, false, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ServerRoom it = (ServerRoom) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        IMLog.e(th);
        IMResManager.LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ImTask.callInBackground("IMConsultListFragment_handleMsg", new ACallableS423S0100000_36((IMUser) obj, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1842120xvb it = (C1842120xvb) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMLog2.LIZJ(IMModuleTag.ERROR, String.valueOf((C1835810xlQ) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        FilterData it = (FilterData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857800yKt setState = (C1857800yKt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1857800yKt.LIZIZ(setState, false, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857800yKt setState = (C1857800yKt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1857800yKt.LIZIZ(setState, true, null, null, 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857800yKt setState = (C1857800yKt) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1857800yKt.LIZIZ(setState, false, "", "", 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Conversation it = (Conversation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isStickTop());
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        MessageMenuConf conf = (MessageMenuConf) obj;
        Intrinsics.checkNotNullParameter(conf, "conf");
        return conf.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMLog.i("上报成功");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LJIIJ(IMModuleTag.IM_LAUNCH_TASK, msg, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1682500tm9.LIZ("??lyd getFamiliarList failed");
        FamiliarListFetcher.LIZ = false;
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1866550yZ0 postState = (C1866550yZ0) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1866550yZ0(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1866550yZ0 postState = (C1866550yZ0) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1866550yZ0(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1866550yZ0 setState = (C1866550yZ0) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1866550yZ0(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1866550yZ0 setState = (C1866550yZ0) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1866550yZ0(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        if (!(!((Boolean) obj).booleanValue())) {
            C1860620yPR.LIZ.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) obj);
        sb.append(RecUserManagerPreloader.LJFF);
        sb.append(" == null");
        IMLog.i(StringBuilderCache.release(sb));
        RecUserManagerPreloader.LJFF = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        boolean z;
        AbstractC1860890yPs it = (AbstractC1860890yPs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof C1863050yTM) && !((C1863050yTM) it).LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C969890bEm setState = (C969890bEm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969890bEm(1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C969890bEm setState = (C969890bEm) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969890bEm(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1866330yYe it = (C1866330yYe) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PlatformAbility.LIZIZ.getAwemeMain().h1();
        return Boolean.valueOf(TextUtils.equals("NOTIFICATION", it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        DuoShanNoticePushBannerState setState = (DuoShanNoticePushBannerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new DuoShanNoticePushBannerState(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        DuoShanNoticePushBannerState setState = (DuoShanNoticePushBannerState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new DuoShanNoticePushBannerState(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856430yIg setState = (C1856430yIg) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1856430yIg(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1856430yIg setState = (C1856430yIg) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1856430yIg(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1864820yWD setState = (C1864820yWD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1864820yWD(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1864820yWD setState = (C1864820yWD) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C1864820yWD(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CustomerServeLogic.Companion.getClass();
        C1864300yVN.LIZ("right_corner");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1840800xtT builder = (C1840800xtT) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LIZ = CollectionsKt__CollectionsKt.mutableListOf(ListEntrance.WEI_XIN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String singleId = it.getSingleId();
        Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
        return singleId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String singleId = it.getSingleId();
        Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
        return singleId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        TopKFriendsManager.LJ = false;
        TopKFriendsManager.LJII(-1, null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query error,no data ");
        sb.append((Throwable) obj);
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            NoticeFoldFrequencyControl noticeFoldFrequencyControl = NoticeFoldFrequencyControl.LIZIZ;
            NoticeFoldFrequencyControl.LIZIZ.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual("ON_TAB_NAME_NOTIFICATION_CLICK", name) && OnlineListMonitor.LIZLLL == 0) {
            OnlineListMonitor.LIZLLL = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1852670yCc setState = (C1852670yCc) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1852670yCc.LIZ(setState, null, false, 0, null, false, true, true, 95);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1826210xVw setState = (C1826210xVw) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1826210xVw.LIZ(setState, null, null, new JediBooleanEvent(false), null, null, 55);
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String modelId;
        GenericEffectPanelModel it = (GenericEffectPanelModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Effect effect = GenericEffectPanelModelKt.getEffect(it);
        if (effect != null && (modelId = GenericEffectPanelModelKt.getModelId(effect)) != null) {
            return modelId;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IXrFeedShareEventCallback iXrFeedShareEventCallback;
        C1758570vkq localMsg = (C1758570vkq) obj;
        Intrinsics.checkNotNullParameter(localMsg, "localMsg");
        String str = localMsg.LIZ;
        if (str != null && (iXrFeedShareEventCallback = XrFeedShareSceneManager.i) != null) {
            iXrFeedShareEventCallback.onFeedShareDebugInfoShow(str);
        }
        if (localMsg.LIZIZ) {
            XrFeedShareSceneManager.a.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        XrFeedShareSceneManager.a.getClass();
        ((XrEnvImpl) XrFeedShareSceneManager.n.getValue()).refreshChatRoomPersonalDialog();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ((Boolean) obj).booleanValue();
        XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
        XrFeedShareSceneManager.LJJIIZ(xrFeedShareSceneManager, true, null, false, 6);
        xrFeedShareSceneManager.LJJJI(false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        VoipInfoV2 it = (VoipInfoV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!XrUserManager.LIZLLL(it.getFromImUid()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ContactSelectHelper.LIZ.getClass();
        return Boolean.valueOf(C1845520y15.LIZ(ContactSelectHelper.LIZIZ).LIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857810yKu postState = (C1857810yKu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1857810yKu.LIZIZ(postState, false, 0, 0, null, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857810yKu postState = (C1857810yKu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1857810yKu.LIZIZ(postState, false, 0, 0, null, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857810yKu postState = (C1857810yKu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1857810yKu.LIZIZ(postState, true, 0, 0, null, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857810yKu postState = (C1857810yKu) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C1857810yKu.LIZIZ(postState, true, 0, 0, null, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857930yL6 postState = (C1857930yL6) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C1857930yL6(false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1857930yL6 postState = (C1857930yL6) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        C20541515Ji c20541515Ji = postState.c;
        postState.getClass();
        return new C1857930yL6(true, c20541515Ji);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String singleId = it.getSingleId();
        Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
        return singleId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String singleId = it.getSingleId();
        Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
        return singleId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String singleId = it.getSingleId();
        Intrinsics.checkNotNullExpressionValue(singleId, "getSingleId(...)");
        return singleId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        FilterData it = (FilterData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("filter_type", it.LIZJ);
        C561100Lsn.LIZ(c1849320y7D, "click_share_to_group_filter");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1840800xtT builder = (C1840800xtT) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LIZ = CollectionsKt__CollectionsKt.mutableListOf(ListEntrance.WEI_XIN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1840800xtT builder = (C1840800xtT) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LIZ = CollectionsKt__CollectionsKt.mutableListOf(ListEntrance.WEI_XIN);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1719220ujN attach = (InterfaceC1719220ujN) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        attach.LIZ(PickerCellStateServiceLogic.class);
        attach.LIZ(PickerPageServiceLogic.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ContactSelectHelper.LIZ.getClass();
        return Boolean.valueOf(C1845520y15.LIZ(ContactSelectHelper.LIZIZ).LIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ContactSelectHelper.LIZ.getClass();
        return Boolean.valueOf(C1845510y14.LIZ(ContactSelectHelper.LIZIZ).LIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ContactSelectHelper.LIZ.getClass();
        return Boolean.valueOf(C1845530y16.LIZ(ContactSelectHelper.LIZIZ).LIZ(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        boolean z;
        IconInfo it = (IconInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(it.LJJI());
        if (abstractC1851800yBDLIZ != null && !abstractC1851800yBDLIZ.LJIIJJI()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        NormalGroupRecommendManager.LIZ.getClass();
        NormalGroupRecommendManager.LIZIZ().setValue((GetGroupNormalRecommendResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Conversation con = (Conversation) obj;
        Intrinsics.checkNotNullParameter(con, "con");
        String conversationId = con.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return conversationId;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Boolean bool = (Boolean) obj;
        ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
        Intrinsics.checkNotNull(bool);
        imExceptionMonitor.LJIJJ(1, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1866910yZa scopedData = (InterfaceC1866910yZa) obj;
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        scopedData.LIZLLL(String.class, PlatformAbility.LIZIZ.getRelation().getUniqueKey(), "relationUniqueKey");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUcColorRingDataNotReady subscribe call hasUcForceRefresh = ");
        sb.append(EventAdapterManager.LIZLLL);
        ALog.i("CloseFriendsController", StringBuilderCache.release(sb));
        if (!EventAdapterManager.LIZLLL) {
            EventAdapterManager.LIZLLL = true;
            EventBusWrapper.post(new Object() { // from class: X.0yAC
            });
            Disposable disposable = EventAdapterManager.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSkylightPreloader generateComponents success, num ");
        sb.append(arrayList.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ImSkylightPreloader.LIZIZ.addAll(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1865420yXB setState = (C1865420yXB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f111e97);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setState.getClass();
        return new C1865420yXB(string, true, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1865420yXB setState = (C1865420yXB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f116404);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setState.getClass();
        return new C1865420yXB(string, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1865420yXB setState = (C1865420yXB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f117387);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setState.getClass();
        return new C1865420yXB(string, true, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1865420yXB setState = (C1865420yXB) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1163f7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setState.getClass();
        return new C1865420yXB(string, false, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        GroupMemberActiveResponse response = (GroupMemberActiveResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<GroupMemberActiveInfo> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            for (GroupMemberActiveInfo groupMemberActiveInfo : listLJJLIIIJLJLI) {
                groupMemberActiveInfo.setLastActiveTime(groupMemberActiveInfo.getLastActiveTime() * 1000);
            }
        }
        return response;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String req_id;
        GenericEffectPanelModel it = (GenericEffectPanelModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Effect effect = GenericEffectPanelModelKt.getEffect(it);
        if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (req_id = genericTemplateModel.getReq_id()) != null) {
            return req_id;
        }
        return "0";
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Long lValueOf;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        GenericEffectPanelModel it = (GenericEffectPanelModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Effect effect = GenericEffectPanelModelKt.getEffect(it);
        if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            lValueOf = Long.valueOf(genericTemplateModel.getType());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        GenericEffectPanelModel it = (GenericEffectPanelModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Effect effect = GenericEffectPanelModelKt.getEffect(it);
        if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
            return template_id;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031 A[PHI: r0
      0x0031: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v6 java.lang.String) binds: [B:14:0x002e, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$163(kotlin.jvm.internal.AFLambdaS394S0000000_36 r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r2 = (com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r2 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getEffect(r2)
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isGenericTemplate(r2)
            java.lang.String r1 = "0"
            if (r0 == 0) goto L28
            if (r2 == 0) goto L27
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r2)
            if (r0 == 0) goto L27
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L27
            java.lang.String r0 = r0.getReq_id()
            if (r0 != 0) goto L31
        L27:
            return r1
        L28:
            if (r2 == 0) goto L27
            java.lang.String r0 = r2.getRecId()
            if (r0 != 0) goto L31
            return r1
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS394S0000000_36.invoke$163(kotlin.jvm.internal.AFLambdaS394S0000000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        XrEvnModel xrEvnModel;
        ItemSharingParam it = (ItemSharingParam) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isFeedShareFloatWindow()) {
            XrFeedShareSceneManager.a.LJJIZ(null, true);
        } else {
            XrFeedShareSceneManager.a.LJJJI(false, true);
        }
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.switchFeedShare(true, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        XrEvnModel xrEvnModel;
        ItemSharingParam it = (ItemSharingParam) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isFeedShareFloatWindow()) {
            XrFeedShareSceneManager.a.LJJIZ(null, true);
        } else {
            XrFeedShareSceneManager.a.LJJJI(false, true);
        }
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.switchFeedShare(true, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        XrEvnModel xrEvnModel;
        ItemSharingParam it = (ItemSharingParam) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        XrRoomInfo xrRoomInfo = XrFeedShareSceneManager.b;
        if (xrRoomInfo != null && (xrEvnModel = xrRoomInfo.LJI) != null && xrEvnModel.isFeedShareFloatWindow()) {
            XrFeedShareSceneManager.a.LJJIZ(null, true);
        } else {
            XrFeedShareSceneManager.a.LJJJI(false, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null && c1835810xlQ.LIZ == 100) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1848980y6f c1848980y6f = (C1848980y6f) ImJoinGroupReportToastSettings.LIZIZ.getValue();
            if (c1848980y6f == null) {
                c1848980y6f = ImJoinGroupReportToastSettings.LIZ;
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, c1848980y6f.LIZIZ(), null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1865360yX5 setState = (C1865360yX5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f111e97);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setState.getClass();
        return new C1865360yX5(string, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1865360yX5 setState = (C1865360yX5) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f117387);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setState.getClass();
        return new C1865360yX5(string, true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            XrNotificationRequestManager.LIZ.getClass();
            ((Handler) XrNotificationRequestManager.LJFF.getValue()).postDelayed(XrNotificationRequestManager.LJI, 1000L);
        } else {
            XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
            xrNotificationRequestManager.getClass();
            if (XrNotificationRequestManager.LIZJ == null && (!XrMissCallSafeSetting.LIZ() || XrNotificationRequestManager.LJIIL.get() == 0)) {
                XrNotificationRequestManager.LJFF(xrNotificationRequestManager);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        List filterDataList = (List) obj;
        Intrinsics.checkNotNullParameter(filterDataList, "filterDataList");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("filter_type", CollectionsKt___CollectionsKt.joinToString$default(filterDataList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, get$arr$(65), 30, null));
        C561100Lsn.LIZ(c1849320y7D, "show_share_to_group_list");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        int i;
        IMConversation iMConversation;
        IMContact iMContact = (IMContact) obj;
        IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = IMIncentiveChatInvitePanelServiceImpl.LIZ;
        String conversationId = null;
        if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null) {
            conversationId = iMConversation.getConversationId();
        }
        iMIncentiveChatInvitePanelServiceImpl.getClass();
        int iLJJIJIIJI = IMIncentiveChatInvitePanelServiceImpl.LJJIJIIJI(conversationId);
        if (iLJJIJIIJI != 1 && iLJJIJIIJI != 2) {
            i = R.color.ConstTextInverse;
        } else {
            i = R.color.__res_0x7f060156;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        int i;
        IMConversation iMConversation;
        IMContact iMContact = (IMContact) obj;
        IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = IMIncentiveChatInvitePanelServiceImpl.LIZ;
        String conversationId = null;
        if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null) {
            conversationId = iMConversation.getConversationId();
        }
        iMIncentiveChatInvitePanelServiceImpl.getClass();
        int iLJJIJIIJI = IMIncentiveChatInvitePanelServiceImpl.LJJIJIIJI(conversationId);
        if (iLJJIJIIJI != 1 && iLJJIJIIJI != 2) {
            i = R.drawable.im_incentive_search_share_btn_bg;
        } else {
            i = R.drawable.im_incentive_search_share_btn_selected_bg;
        }
        return Integer.valueOf(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String str = (String) obj;
        if (TextUtils.isEmpty(IncentiveChatColdStartManager.LIZIZ) && !TextUtils.equals(IncentiveChatColdStartManager.LIZIZ, str)) {
            IncentiveChatColdStartManager incentiveChatColdStartManager = IncentiveChatColdStartManager.LIZ;
            PlatformAbility.LIZIZ.getGold().LJIIJJI();
            IncentiveChatColdStartManager.LIZIZ("cold_launch", true, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(it, 432);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, SearchUI.class, SearchLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(it, 433);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, SearchUI.class, SearchLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(it, 434);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(it, 435);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, FansGroupAssistantEntry.class, FansGroupAssistantLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(it, 436);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, FansGroupAssistantLayoutUI.class, FansGroupAssistantLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        GetGroupNormalRecommendResponse getGroupNormalRecommendResponse = (GetGroupNormalRecommendResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get recommendGroup cache ");
        sb.append(getGroupNormalRecommendResponse);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (getGroupNormalRecommendResponse != null) {
            NormalGroupRecommendManager.LIZ.getClass();
            if (NormalGroupRecommendManager.LIZIZ().getValue() == 0) {
                IMLog2.LIZJ(iMModuleTag, "set recommendGroup cache ");
                getGroupNormalRecommendResponse.b = true;
                NormalGroupRecommendManager.LIZIZ().setValue(getGroupNormalRecommendResponse);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        IMUser iMUser = (IMUser) obj;
        if (iMUser != null) {
            IMUser.Companion.getClass();
            IMUser.Companion.LIZ(iMUser);
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(iMUser);
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            IMUserRepository.LJJJJIZL("IMUser-UpdateIMUserInfoEvent", strLIZ, null, null, listMutableListOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String strLJ;
        String strLJI;
        ChatRelation chatRelationLIZ;
        C1855180yGf c1855180yGfLJFF;
        C1855180yGf c1855180yGfLIZIZ;
        C1855750yHa c1855750yHaLIZJ;
        C1855750yHa c1855750yHaLIZLLL;
        C1844510xzS it = (C1844510xzS) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numValueOf = Integer.valueOf(it.LIZIZ());
        C0KA0 c0ka0 = (C0KA0) it.LIZ();
        if (c0ka0 != null) {
            strLJ = c0ka0.LJ();
        } else {
            strLJ = null;
        }
        C0KA0 c0ka02 = (C0KA0) it.LIZ();
        if (c0ka02 != null) {
            strLJI = c0ka02.LJI();
        } else {
            strLJI = null;
        }
        C0KA0 c0ka03 = (C0KA0) it.LIZ();
        if (c0ka03 != null) {
            chatRelationLIZ = c0ka03.LIZ();
        } else {
            chatRelationLIZ = null;
        }
        C0KA0 c0ka04 = (C0KA0) it.LIZ();
        if (c0ka04 != null) {
            c1855180yGfLJFF = c0ka04.LJFF();
        } else {
            c1855180yGfLJFF = null;
        }
        C0KA0 c0ka05 = (C0KA0) it.LIZ();
        if (c0ka05 != null) {
            c1855180yGfLIZIZ = c0ka05.LIZIZ();
        } else {
            c1855180yGfLIZIZ = null;
        }
        C0KA0 c0ka06 = (C0KA0) it.LIZ();
        if (c0ka06 != null) {
            c1855750yHaLIZJ = c0ka06.LIZJ();
        } else {
            c1855750yHaLIZJ = null;
        }
        C0KA0 c0ka07 = (C0KA0) it.LIZ();
        if (c0ka07 != null) {
            c1855750yHaLIZLLL = c0ka07.LIZLLL();
        } else {
            c1855750yHaLIZLLL = null;
        }
        return new C1854740yFx(numValueOf, null, strLJ, strLJI, chatRelationLIZ, c1855180yGfLJFF, c1855180yGfLIZIZ, c1855750yHaLIZJ, c1855750yHaLIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[PHI: r3
      0x0053: PHI (r3v2 int) = (r3v1 int), (r3v5 int) binds: [B:9:0x002d, B:14:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$140(kotlin.jvm.internal.AFLambdaS394S0000000_36 r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.TopKFriendListResponse r4 = (com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.TopKFriendListResponse) r4
            r3 = 0
            com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LJ = r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryQueryTopFriendList ret:"
            r1.append(r0)
            r2 = 0
            if (r4 == 0) goto L59
            java.util.List r0 = r4.LJJLIIIJLLLLLLLZ()
        L15:
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            if (r4 == 0) goto L57
            java.util.List r0 = r4.LJJLIIJ()
        L23:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r4 == 0) goto L53
            java.lang.Integer r0 = r4.LJJLIIIJLJLI()
            if (r0 == 0) goto L39
            int r3 = r0.intValue()
        L39:
            java.util.List r0 = r4.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto L53
            java.util.Set r1 = kotlin.collections.CollectionsKt.toMutableSet(r0)
        L43:
            java.util.List r0 = r4.LJJLIIJ()
            if (r0 == 0) goto L4d
            java.util.Set r2 = kotlin.collections.CollectionsKt.toMutableSet(r0)
        L4d:
            com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LJII(r3, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L53:
            r1 = r2
            if (r4 == 0) goto L4d
            goto L43
        L57:
            r0 = r2
            goto L23
        L59:
            r0 = r2
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS394S0000000_36.invoke$140(kotlin.jvm.internal.AFLambdaS394S0000000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Integer numValueOf;
        Participant memberInfo;
        boolean z;
        VoipInfoV2 it = (VoipInfoV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iIntValue = it.getCallType().intValue();
        if (iIntValue == CallType.Call_TYPE_1V1.getValue()) {
            int status = it.getStatus();
            if (status == VoipStatus.CALLING.getValue() || status == VoipStatus.RINGING.getValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (iIntValue == CallType.Call_TYPE_MULT.getValue()) {
                Call call_info = it.getCall_info();
                if (call_info != null && (memberInfo = call_info.getMemberInfo(XrUserManager.LIZJ())) != null) {
                    numValueOf = Integer.valueOf(memberInfo.getStatus());
                } else {
                    numValueOf = null;
                }
                int value = VoipStatus.CALLING.getValue();
                if (numValueOf == null || numValueOf.intValue() != value) {
                    int value2 = VoipStatus.RINGING.getValue();
                    if (numValueOf == null || numValueOf.intValue() != value2) {
                    }
                }
                z = true;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        InterfaceC1728110uxi it = (InterfaceC1728110uxi) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (IMNewTitleBarRefactorExp.LIZIZ()) {
            TitleBarDefault titleBarDefault = TitleBarDefault.LIZ;
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(it, 265);
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_36, 0);
            return new C1721260umf(new RipsNode(aLambdaS867S0100000_36, CreateGroupImageUI.class, CreateGroupLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
        }
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return null;
        }
        TitleBarDefault titleBarDefault2 = TitleBarDefault.LIZ;
        ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(it, 266);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(aLambdaS867S0100000_362, 0);
        return new C1721260umf(new RipsNode(aLambdaS867S0100000_362, SearchUI.class, SearchLogic.class, C1708080uRP.class, R.id.r5__res_0x7f0a77b1), (List<? extends InterfaceC1721300umj>) null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String str;
        GetServiceLibraConfigResponse getServiceLibraConfigResponse = (GetServiceLibraConfigResponse) obj;
        if (getServiceLibraConfigResponse.status_code == 0) {
            IMLog.i("fetch done");
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("key_b2c_stranger_libra_query_time", System.currentTimeMillis());
            Map<String, String> mapLJJLIIIJLJLI = getServiceLibraConfigResponse.LJJLIIIJLJLI();
            if (mapLJJLIIIJLJLI != null) {
                str = mapLJJLIIIJLJLI.get("comment_potential_user_push_box_classify");
            } else {
                str = null;
            }
            C1754050vdY.LJ().LIZ.storeInt("key_b2c_stranger_libra_ui_mode", C522410KUa.LIZIZ(0, str));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch failed, code:");
            sb.append(getServiceLibraConfigResponse.status_code);
            sb.append(" msg:");
            sb.append(getServiceLibraConfigResponse.status_msg);
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        String str = (String) obj;
        if (ABIMFixChatRoomTopAnrExp.LIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("asyncExt 组 time:");
            sb.append(jCurrentTimeMillis);
            sb.append(", recordLocal:");
            sb.append(str);
            IMLog.e("MessageConfManager", StringBuilderCache.release(sb));
            Keva repo = Keva.getRepo("im_platform_conf");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C0FQE.LIZ());
            sb2.append("global_conf");
            repo.storeString(StringBuilderCache.release(sb2), str);
            MessageConfManager.LJII(jCurrentTimeMillis);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$91(kotlin.jvm.internal.AFLambdaS394S0000000_36 r3, java.lang.Object r4) {
        /*
            java.util.List r4 = (java.util.List) r4
            com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher.LIZIZ = r4
            X.0vdY r3 = X.C1754050vdY.LJ()
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher.LIZIZ
            java.lang.String r2 = "key_familiar_feed_im_user_profile_uid_backup_data"
            if (r1 == 0) goto L21
            r3.getClass()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r1)     // Catch: java.lang.Exception -> L29
            com.bytedance.keva.Keva r0 = r3.LIZ     // Catch: java.lang.Exception -> L29
            r0.storeString(r2, r1)     // Catch: java.lang.Exception -> L29
            goto L3a
        L21:
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = ""
            r1.storeString(r2, r0)
            goto L3a
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.ut.ims"
            java.lang.String r2 = "sekfamfeimusprocarbac1usd"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "setKeyFamiliarFeedIMUserProfileCardBackupUserData error:"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r0, r4)
        L3a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "??lyd getFamiliarList uidList:"
            r1.append(r0)
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1682500tm9.LIZ(r0)
            X.0vdY r2 = X.C1754050vdY.LJ()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            com.bytedance.keva.Keva r3 = r2.LIZ
            java.lang.String r2 = "key_familiar_feed_im_user_profile_data_date"
            long r0 = r0.longValue()
            r3.storeLong(r2, r0)
            r0 = 0
            com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.FamiliarListFetcher.LIZ = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS394S0000000_36.invoke$91(kotlin.jvm.internal.AFLambdaS394S0000000_36, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ConsultingModeQualifiedResponse consultingModeQualifiedResponse = (ConsultingModeQualifiedResponse) obj;
        if (consultingModeQualifiedResponse.status_code == 0) {
            IMModuleTag iMModuleTag = IMModuleTag.SERVICE_CONTAINER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterpriseModeManager onImInit rsp.qualified=");
            sb.append(consultingModeQualifiedResponse.LJJLJ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            C1754050vdY.LJ().LJJLJLI("sp_key_support_im_enterprise_mode", consultingModeQualifiedResponse.LJJLJ());
            EnterpriseModeManager.LJIIIZ();
            C1754050vdY.LJ().LJLLI("sp_key_im_enterprise_mode_guide_bg", consultingModeQualifiedResponse.LJJLIIJ());
            Integer numLJJLIIIJLLLLLLLZ = consultingModeQualifiedResponse.LJJLIIIJLLLLLLLZ();
            if (numLJJLIIIJLLLLLLLZ != null) {
                int iIntValue = numLJJLIIIJLLLLLLLZ.intValue();
                EnterpriseModeManager.LIZIZ = Integer.valueOf(iIntValue);
                C1754050vdY.LJ().LIZ.storeInt("sp_key_im_enterprise_merchant_status", iIntValue);
            }
            ConsultingModeGuideConfig consultingModeGuideConfigLJJLIIIJLJLI = consultingModeQualifiedResponse.LJJLIIIJLJLI();
            String str = "";
            if (consultingModeGuideConfigLJJLIIIJLJLI != null) {
                EnterpriseModeManager.LIZJ = consultingModeGuideConfigLJJLIIIJLJLI;
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                String strLIZJ = C0K4F.LIZJ(consultingModeGuideConfigLJJLIIIJLJLI);
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                c1754050vdYLJ.LJLLI("sp_key_im_enterprise_guide_config", strLIZJ);
            }
            ConsultingTagGuideConfig consultingTagGuideConfigLJJLJLI = consultingModeQualifiedResponse.LJJLJLI();
            if (consultingTagGuideConfigLJJLJLI != null) {
                EnterpriseModeManager.LIZLLL = consultingTagGuideConfigLJJLJLI;
                C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
                String strLIZJ2 = C0K4F.LIZJ(consultingTagGuideConfigLJJLJLI);
                if (strLIZJ2 != null) {
                    str = strLIZJ2;
                }
                c1754050vdYLJ2.LJLLI("sp_key_im_enterprise_tag_guide_config", str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        IncentiveChatSelectGroupPanelSettings incentiveChatSelectGroupPanelSettings = IncentiveChatSelectGroupPanelSettings.INSTANCE;
        ViewExtensionFunctionsKt.updateLayoutSize(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, incentiveChatSelectGroupPanelSettings.getPanelTitleImageHeightDp(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
        c555440Ljf.LIZ.LIZLLL = incentiveChatSelectGroupPanelSettings.getPanelTitleImageUrl();
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        float f = 20;
        builderNewBuilder.LJFF = new C1892540zEv(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f);
        c555440Ljf.LIZ.LJJ = builderNewBuilder.build();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(platformAbility.getApplication().getApplicationContext(), R.drawable.__res_0x7f08234a);
        Drawable drawable = ContextCompat.getDrawable(platformAbility.getApplication().getApplicationContext(), R.drawable.__res_0x7f08234a);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIJ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        Integer numValueOf;
        AbstractC1820110xM6 abstractC1820110xM6;
        C1819860xLh c1819860xLh;
        InterfaceC1820180xMD interfaceC1820180xMD;
        AbstractC1820110xM6 abstractC1820110xM62;
        if (((Boolean) obj).booleanValue()) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reShowNotificationRunnable, blockPolicy = ");
            XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
            xrNotificationRequestManager.getClass();
            C1819860xLh c1819860xLh2 = XrNotificationRequestManager.LIZJ;
            if (c1819860xLh2 != null && (abstractC1820110xM62 = c1819860xLh2.LIZ) != null) {
                numValueOf = Integer.valueOf(abstractC1820110xM62.LJIILJJIL());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
            C1819860xLh c1819860xLh3 = XrNotificationRequestManager.LIZJ;
            if (c1819860xLh3 != null && (interfaceC1820180xMD = c1819860xLh3.LIZIZ) != null) {
                interfaceC1820180xMD.LIZJ(XrNotificationRequestManager.LIZJ());
            }
            C1819860xLh c1819860xLh4 = XrNotificationRequestManager.LIZJ;
            if (c1819860xLh4 != null && (abstractC1820110xM6 = c1819860xLh4.LIZ) != null && abstractC1820110xM6.LJIILJJIL() == NotificationWidget.NotificationBlockPolicy.POLICY_WAIT.getValue() && (c1819860xLh = XrNotificationRequestManager.LIZJ) != null) {
                xrNotificationRequestManager.LIZLLL(c1819860xLh, true);
            }
            XrNotificationRequestManager.LIZJ = null;
            if (!XrNotificationRequestManager.LIZIZ.isEmpty()) {
                ((Handler) XrNotificationRequestManager.LJFF.getValue()).postDelayed(XrNotificationRequestManager.LJI, 0L);
            }
        } else {
            XrNotificationRequestManager xrNotificationRequestManager2 = XrNotificationRequestManager.LIZ;
            xrNotificationRequestManager2.getClass();
            C1819860xLh c1819860xLh5 = XrNotificationRequestManager.LIZJ;
            if (c1819860xLh5 != null) {
                AbstractC1820110xM6 abstractC1820110xM63 = c1819860xLh5.LIZ;
                if (c1819860xLh5.LIZIZ.LIZ(abstractC1820110xM63) && c1819860xLh5.LIZ.k) {
                    abstractC1820110xM63.LJIIJJI(XrNotificationRequestManager.LJIIIZ);
                    C1819780xLZ.LIZ.showNotification(abstractC1820110xM63);
                } else {
                    XrNotificationRequestManager.LJFF(xrNotificationRequestManager2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS394S0000000_36 aFLambdaS394S0000000_36, Object obj) {
        C1819860xLh c1819860xLh;
        C1819860xLh c1819860xLhLJII;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNotificationRunnable, block: ");
        sb.append(zBooleanValue);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", StringBuilderCache.release(sb), 1);
        XrNotificationRequestManager xrNotificationRequestManager = XrNotificationRequestManager.LIZ;
        xrNotificationRequestManager.getClass();
        CopyOnWriteArrayList<C1819860xLh> copyOnWriteArrayList = XrNotificationRequestManager.LIZIZ;
        if (copyOnWriteArrayList.isEmpty()) {
            QmiHandler.removeCallbacks2((Handler) XrNotificationRequestManager.LJFF.getValue(), XrNotificationRequestManager.LJI);
            if (XrMissCallSafeSetting.LIZ()) {
                XrNotificationRequestManager.LJIIL.getAndDecrement();
            }
        } else if (zBooleanValue) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", "showNotificationRunnable, ShouldBlock", 1);
            C1819860xLh c1819860xLh2 = (C1819860xLh) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList);
            if (c1819860xLh2 != null) {
                InterfaceC1820180xMD interfaceC1820180xMD = c1819860xLh2.LIZIZ;
                if (interfaceC1820180xMD != null) {
                    interfaceC1820180xMD.LIZJ(XrNotificationRequestManager.LIZJ());
                }
                AbstractC1820110xM6 abstractC1820110xM6 = c1819860xLh2.LIZ;
                if (abstractC1820110xM6 != null && abstractC1820110xM6.LJIILJJIL() == NotificationWidget.NotificationBlockPolicy.POLICY_SKIP.getValue() && (c1819860xLhLJII = xrNotificationRequestManager.LJII()) != null) {
                    c1819860xLhLJII.LIZIZ.LIZIZ(c1819860xLhLJII.LIZ, XrNotificationRequestAbandonReason.BLOCK_POLICY);
                }
            }
            if (XrMissCallSafeSetting.LIZ()) {
                XrNotificationRequestManager.LJIIL.getAndDecrement();
            }
            if (c1819860xLh2 != null) {
                ((Handler) XrNotificationRequestManager.LJFF.getValue()).postDelayed(XrNotificationRequestManager.LJI, 0L);
            }
        } else {
            synchronized (xrNotificationRequestManager) {
                if (!copyOnWriteArrayList.isEmpty()) {
                    c1819860xLh = (C1819860xLh) CollectionsKt__MutableCollectionsKt.removeFirst(copyOnWriteArrayList);
                } else {
                    c1819860xLh = null;
                }
            }
            XrNotificationRequestManager.LIZJ = c1819860xLh;
            if (XrMissCallSafeSetting.LIZ()) {
                XrNotificationRequestManager.LJIIL.getAndDecrement();
            }
            C1819860xLh c1819860xLh3 = XrNotificationRequestManager.LIZJ;
            if (c1819860xLh3 != null) {
                AbstractC1820110xM6 abstractC1820110xM62 = c1819860xLh3.LIZ;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", "showNotificationRunnable", 1);
                if (c1819860xLh3.LIZIZ.LIZ(c1819860xLh3.LIZ)) {
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", "showNotificationRunnable, ShouldShow", 1);
                    abstractC1820110xM62.LJIIJJI(XrNotificationRequestManager.LJIIIZ);
                    C1819780xLZ.LIZ.showNotification(abstractC1820110xM62);
                } else {
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrNotificationRequestManager", "showNotificationRunnable, skip", 1);
                    XrNotificationRequestManager.LJFF(xrNotificationRequestManager);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$93(kotlin.jvm.internal.AFLambdaS394S0000000_36 r6, java.lang.Object r7) {
        /*
            X.01NF r7 = (X.C01NF) r7
            java.util.List r7 = r7.LIZ()
            if (r7 == 0) goto L91
            java.util.Iterator r6 = r7.iterator()
        Lc:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r5 = r6.next()
            X.0CW4 r5 = (X.C0CW4) r5
            java.util.List r2 = r5.LIZ()
            r4 = 1
            r1 = 0
            java.lang.String r3 = ""
            if (r2 == 0) goto L30
            int r0 = r2.size()
            if (r0 <= 0) goto L8f
            java.lang.Object r2 = r2.get(r1)
        L2c:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L31
        L30:
            r2 = r3
        L31:
            java.util.List r1 = r5.LIZ()
            if (r1 == 0) goto L46
            int r0 = r1.size()
            if (r4 >= r0) goto L8d
            java.lang.Object r0 = r1.get(r4)
        L41:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L46
            r3 = r0
        L46:
            int r0 = r2.compareTo(r3)
            if (r0 <= 0) goto L4f
            r0 = r3
            r3 = r2
            r2 = r0
        L4f:
            X.0y7h r0 = X.C1849620y7h.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " 服务端返回退场关系组 uidFirst: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "  uidSecond: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1849620y7h.LJI(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 95
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.Map<java.lang.String, X.0e9Q> r1 = X.C1849620y7h.LIZJ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto Lc
            r1.remove(r2)
            goto Lc
        L8d:
            r0 = r3
            goto L41
        L8f:
            r2 = r3
            goto L2c
        L91:
            boolean r0 = X.C1748690vUu.LIZIZ(r7)
            if (r0 == 0) goto La0
            X.0y7h r0 = X.C1849620y7h.LIZ
            X.0y7i<V> r1 = X.CallableC1849630y7i.a
            java.lang.String r0 = "SocialNetworkCreateGroupShareManager_saveGroupInfo"
            com.ss.android.ugc.aweme.im.thread.ImTask.callInBackground(r0, r1)
        La0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS394S0000000_36.invoke$93(kotlin.jvm.internal.AFLambdaS394S0000000_36, java.lang.Object):java.lang.Object");
    }
}
