package kotlin.jvm.internal;

import X.AbstractC638890Ouy;
import X.AbstractC650090PVc;
import X.AbstractC654000PeF;
import X.AbstractC656170Phk;
import X.AbstractC660460Pof;
import X.C0C07;
import X.C0CKT;
import X.C0P2L;
import X.C0P5A;
import X.C0P9S;
import X.C0PR0;
import X.C0PR1;
import X.C0PRG;
import X.C0PSC;
import X.C0PSE;
import X.C0PSX;
import X.C0PTU;
import X.C0PV8;
import X.C0PVI;
import X.C0PVJ;
import X.C0PVK;
import X.C0PVL;
import X.C0PVW;
import X.C0PVZ;
import X.C0PW2;
import X.C0PWA;
import X.C0PWB;
import X.C0PWC;
import X.C0PWD;
import X.C0PWE;
import X.C0PWP;
import X.C0PWR;
import X.C0PWS;
import X.C0PZL;
import X.C0PZM;
import X.C0PZN;
import X.C0PZO;
import X.C0PZP;
import X.C0PZQ;
import X.C0PZS;
import X.C0PZT;
import X.C0PZU;
import X.C0QEQ;
import X.C0QES;
import X.C1121600fBT;
import X.C15B3;
import X.C1621630sBy;
import X.C1EWE;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C271180AdF;
import X.C289910BHu;
import X.C295200Bat;
import X.C297850BfA;
import X.C309490Bxw;
import X.C313670CBe;
import X.C638810Ouq;
import X.C638820Our;
import X.C638830Ous;
import X.C638840Out;
import X.C638850Ouu;
import X.C638860Ouv;
import X.C638900Ouz;
import X.C650160PVj;
import X.C650170PVk;
import X.C650180PVl;
import X.C650190PVm;
import X.C650260PVt;
import X.C650280PVv;
import X.C650290PVw;
import X.C650300PVx;
import X.C651240PZn;
import X.C651400Pa3;
import X.C651420Pa5;
import X.C652110PbC;
import X.C652170PbI;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C652710PcA;
import X.C653580PdZ;
import X.C654420Pev;
import X.C654440Pex;
import X.C656130Phg;
import X.C656140Phh;
import X.C656150Phi;
import X.C656160Phj;
import X.C656180Phl;
import X.C656190Phm;
import X.C660190PoE;
import X.C660250PoK;
import X.C660280PoN;
import X.C660330PoS;
import X.C660540Pon;
import X.C660550Poo;
import X.C660560Pop;
import X.C661500PqL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC20848416bP;
import X.InterfaceC316300CLh;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import X.InterfaceC649360PSh;
import X.InterfaceC650530PWu;
import X.InterfaceC651300PZt;
import X.InterfaceC653610Pdc;
import X.InterfaceC654470Pf0;
import X.InterfaceC655600Pgp;
import Y.ACListenerS542S0100000_15;
import Y.AConsumerS102S0100000_15;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.live.base.model.video.SoloKtvPublishModel;
import com.bytedance.android.live.browser.jsbridge.base.CheckDesktopGuideCanShowResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.live.ktv.common.model.bean.SwitchStatus;
import com.bytedance.android.live.ktv.common.search.view.CommonSearchEnterView;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper;
import com.bytedance.android.live.soloktv.view.LyricSeekLine;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.ssposter.util.PaidLiveTicketQRCodeShareHelper;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvComponentMidiFeedViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.theme.KtvThemeControl;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusPreviewDialog;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.RealTimeChorusUIInfo;
import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.UserChorusInfo;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.component.lyric.LyricComponentImplManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.impl.core.audio.CommonAudioManager;
import com.bytedance.live.livelink.kmp.impl.core.instance.AndroidClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS134S1200000_2;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ALambdaS952S0100000_15 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(InterfaceC642470P1u interfaceC642470P1u, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC642470P1u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(C0PTU c0ptu, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0ptu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(InterfaceC650530PWu interfaceC650530PWu, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC650530PWu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(InterfaceC651300PZt interfaceC651300PZt, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC651300PZt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(C654440Pex c654440Pex, int i) {
        super(2);
        this.$t = i;
        this.l0 = c654440Pex;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(C660330PoS c660330PoS, int i) {
        super(2);
        this.$t = i;
        this.l0 = c660330PoS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(C1121600fBT c1121600fBT, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1121600fBT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS952S0100000_15(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC656170Phk, AbstractC638890Ouy, C0PZL>.StateDefinitionBuilder<C656150Phi> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(CommonSearchEnterView commonSearchEnterView, int i) {
        super(2);
        this.$t = i;
        this.l0 = commonSearchEnterView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(SaveProgressFloatWindowManager saveProgressFloatWindowManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = saveProgressFloatWindowManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(PracticeSongFragment practiceSongFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = practiceSongFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(PaidLiveTicketQRCodeShareHelper paidLiveTicketQRCodeShareHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = paidLiveTicketQRCodeShareHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KtvCoreViewModel ktvCoreViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvCoreViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KtvComponentMidiFeedViewModel ktvComponentMidiFeedViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvComponentMidiFeedViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KtvComponentUIWidget ktvComponentUIWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvComponentUIWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KtvRoomCardWidget ktvRoomCardWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvRoomCardWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KtvRoomViewModel ktvRoomViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvRoomViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(OpusPreviewDialog opusPreviewDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = opusPreviewDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(RealTimeChorusMainViewWidget realTimeChorusMainViewWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = realTimeChorusMainViewWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(LyricComponentImplManager lyricComponentImplManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = lyricComponentImplManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(CommonAudioManager commonAudioManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = commonAudioManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(AndroidClient androidClient, int i) {
        super(2);
        this.$t = i;
        this.l0 = androidClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS952S0100000_15(Function1 function1, Function1<? super C0PVZ, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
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
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(MultiLinkUniversalAnimWidget multiLinkUniversalAnimWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = multiLinkUniversalAnimWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KtvThemeControl ktvThemeControl, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvThemeControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(ScrollLyricConfigV2 scrollLyricConfigV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = scrollLyricConfigV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(C0QES c0qes, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0qes;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(KSongSettingDialog kSongSettingDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = kSongSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(AdjustControlTabWrapper adjustControlTabWrapper, int i) {
        super(2);
        this.$t = i;
        this.l0 = adjustControlTabWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(BaseCoreViewModel baseCoreViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseCoreViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS952S0100000_15(Ref.IntRef intRef, int i) {
        super(2);
        this.$t = i;
        this.l0 = intRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656140Phh on = (C656140Phh) obj;
        C638850Ouu it = (C638850Ouu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656190Phm c656190Phm = C656190Phm.c;
        C0PZN c0pzn = C0PZN.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656190Phm, c0pzn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656180Phl on = (C656180Phl) obj;
        C638830Ous it = (C638830Ous) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656160Phj c656160Phj = C656160Phj.c;
        C0PZT c0pzt = C0PZT.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656160Phj, c0pzt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656180Phl on = (C656180Phl) obj;
        C638810Ouq it = (C638810Ouq) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656140Phh c656140Phh = C656140Phh.c;
        C0PZU c0pzu = C0PZU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656140Phh, c0pzu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656180Phl on = (C656180Phl) obj;
        C638850Ouu it = (C638850Ouu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656190Phm c656190Phm = C656190Phm.c;
        C0PZN c0pzn = C0PZN.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656190Phm, c0pzn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656160Phj on = (C656160Phj) obj;
        C638840Out it = (C638840Out) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656180Phl c656180Phl = C656180Phl.c;
        C0PZS c0pzs = C0PZS.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656180Phl, c0pzs);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656160Phj on = (C656160Phj) obj;
        C638860Ouv it = (C638860Ouv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656180Phl c656180Phl = C656180Phl.c;
        C0PZS c0pzs = C0PZS.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656180Phl, c0pzs);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656160Phj on = (C656160Phj) obj;
        C638810Ouq it = (C638810Ouq) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656140Phh c656140Phh = C656140Phh.c;
        C0PZU c0pzu = C0PZU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656140Phh, c0pzu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656160Phj on = (C656160Phj) obj;
        C638850Ouu it = (C638850Ouu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656190Phm c656190Phm = C656190Phm.c;
        C0PZN c0pzn = C0PZN.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656190Phm, c0pzn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656150Phi on = (C656150Phi) obj;
        C638850Ouu it = (C638850Ouu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656190Phm c656190Phm = C656190Phm.c;
        C0PZN c0pzn = C0PZN.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656190Phm, c0pzn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SoloKtvEditViewModel soloKtvEditViewModel = ((C660330PoS) aLambdaS952S0100000_15.l0).n;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(new C660280PoN(iIntValue, zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SoloKtvEditViewModel soloKtvEditViewModel = ((AdjustControlTabWrapper) aLambdaS952S0100000_15.l0).LJFF;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(new C660280PoN(iIntValue, zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ScrollLyricConfigV2 scrollLyricConfigV2 = (ScrollLyricConfigV2) aLambdaS952S0100000_15.l0;
        scrollLyricConfigV2.LJ = iIntValue;
        if (scrollLyricConfigV2.LIZ == 0) {
            scrollLyricConfigV2.LIZ = iIntValue2 / scrollLyricConfigV2.LJIIJJI;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656130Phg on = (C656130Phg) obj;
        C638900Ouz it = (C638900Ouz) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656140Phh c656140Phh = C656140Phh.c;
        C0PZM c0pzm = C0PZM.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656140Phh, c0pzm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        ((BaseCoreViewModel) aLambdaS952S0100000_15.l0).jl1(((Number) obj).intValue(), ((Number) obj2).longValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        ((KtvCoreViewModel) aLambdaS952S0100000_15.l0).jl1(((Number) obj).intValue(), ((Number) obj2).longValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        SwitchItemType type = (SwitchItemType) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(type, "type");
        ((KSongSettingDialog) aLambdaS952S0100000_15.l0).reversalSwitchCheckedState(type);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String key = (String) obj;
        JSONObject sei = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sei, "sei");
        ((KtvComponentUIWidget) aLambdaS952S0100000_15.l0).Qh(key, sei);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656130Phg on = (C656130Phg) obj;
        C638830Ous it = (C638830Ous) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656160Phj c656160Phj = C656160Phj.c;
        C0PZT c0pzt = C0PZT.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656160Phj, c0pzt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWC on = (C0PWC) obj;
        C650180PVl it = (C650180PVl) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C650290PVw c650290PVw = C650290PVw.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c650290PVw);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C650160PVj on = (C650160PVj) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE onEnter = (C0PWE) obj;
        AbstractC650090PVc it = (AbstractC650090PVc) obj2;
        Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS952S0100000_15.l0;
        if (function1 != null) {
            function1.invoke(onEnter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C0PVL it = (C0PVL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656130Phg on = (C656130Phg) obj;
        C638810Ouq it = (C638810Ouq) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656140Phh c656140Phh = C656140Phh.c;
        C0PZU c0pzu = C0PZU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656140Phh, c0pzu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA onEnter = (C0PWA) obj;
        AbstractC650090PVc it = (AbstractC650090PVc) obj2;
        Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS952S0100000_15.l0;
        if (function1 != null) {
            function1.invoke(onEnter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C0PVL it = (C0PVL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656130Phg on = (C656130Phg) obj;
        C638850Ouu it = (C638850Ouu) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656190Phm c656190Phm = C656190Phm.c;
        C0PZN c0pzn = C0PZN.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656190Phm, c0pzn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C0PVL it = (C0PVL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C650160PVj on = (C650160PVj) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE onEnter = (C0PWE) obj;
        AbstractC650090PVc it = (AbstractC650090PVc) obj2;
        Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS952S0100000_15.l0;
        if (function1 != null) {
            function1.invoke(onEnter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656140Phh on = (C656140Phh) obj;
        C638860Ouv it = (C638860Ouv) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656180Phl c656180Phl = C656180Phl.c;
        C0PZO c0pzo = C0PZO.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656180Phl, c0pzo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA onEnter = (C0PWA) obj;
        AbstractC650090PVc it = (AbstractC650090PVc) obj2;
        Intrinsics.checkNotNullParameter(onEnter, "$this$onEnter");
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS952S0100000_15.l0;
        if (function1 != null) {
            function1.invoke(onEnter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C650170PVk it = (C650170PVk) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWC c0pwc = C0PWC.LIZIZ;
        C0PWR c0pwr = C0PWR.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwc, c0pwr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656140Phh on = (C656140Phh) obj;
        C638840Out it = (C638840Out) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656180Phl c656180Phl = C656180Phl.c;
        C0PZO c0pzo = C0PZO.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656180Phl, c0pzo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        RemoteAudioPropertiesInfo[] infos = (RemoteAudioPropertiesInfo[]) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(infos, "infos");
        ((CommonAudioManager) aLambdaS952S0100000_15.l0).LJIJI(true, infos);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656140Phh on = (C656140Phh) obj;
        C638810Ouq it = (C638810Ouq) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656140Phh c656140Phh = C656140Phh.c;
        C0PZU c0pzu = C0PZU.LIZIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656140Phh, c0pzu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        ByteBuffer safeSeiBuffer = (ByteBuffer) obj;
        String safePopSei = (String) obj2;
        Intrinsics.checkNotNullParameter(safeSeiBuffer, "safeSeiBuffer");
        Intrinsics.checkNotNullParameter(safePopSei, "safePopSei");
        ((Ref.IntRef) aLambdaS952S0100000_15.l0).element = EffectWrapper.AlgorithmResult.buildBufferFromString(safePopSei, safeSeiBuffer);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C656150Phi on = (C656150Phi) obj;
        C638820Our it = (C638820Our) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZJ) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
            C656130Phg c656130Phg = C656130Phg.c;
            C0PZP c0pzp = C0PZP.LIZIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656130Phg, c0pzp);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C656140Phh c656140Phh = C656140Phh.c;
        C0PZQ c0pzq = C0PZQ.LIZIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c656140Phh, c0pzq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String str;
        String word = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(word, "word");
        if (zBooleanValue) {
            str = "history";
        } else {
            str = "hot";
        }
        ((CommonSearchEnterView) aLambdaS952S0100000_15.l0).LIZLLL(word, str, false);
        InterfaceC655600Pgp interfaceC655600Pgp = ((CommonSearchEnterView) aLambdaS952S0100000_15.l0).q;
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.Lg0(word, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String str;
        String word = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(word, "word");
        if (zBooleanValue) {
            str = "history";
        } else {
            str = "hot";
        }
        ((CommonSearchEnterView) aLambdaS952S0100000_15.l0).LIZLLL(word, str, false);
        InterfaceC655600Pgp interfaceC655600Pgp = ((CommonSearchEnterView) aLambdaS952S0100000_15.l0).q;
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.Lg0(word, zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        C654440Pex c654440Pex = (C654440Pex) aLambdaS952S0100000_15.l0;
        C654420Pev c654420Pev = c654440Pex.LIZJ;
        String name = c654440Pex.LIZ;
        c654420Pev.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC654470Pf0 interfaceC654470Pf0 = c654420Pev.LIZ;
        if (interfaceC654470Pf0 != null) {
            interfaceC654470Pf0.gb(name, zBooleanValue, jLongValue);
        }
        ((C654440Pex) aLambdaS952S0100000_15.l0).LIZIZ.setOneDrawCallback(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String reason = (String) obj2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLynxAnim.success:");
        sb.append(zBooleanValue);
        sb.append(",reason:");
        sb.append(reason);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        if (!zBooleanValue) {
            ((MultiLinkUniversalAnimWidget) aLambdaS952S0100000_15.l0).Ig(null);
            ((MultiLinkUniversalAnimWidget) aLambdaS952S0100000_15.l0).vh("start_failed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        View view = (View) obj;
        final Bitmap saveBitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(saveBitmap, "saveBitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ukn);
        if (imageView != null) {
            final PaidLiveTicketQRCodeShareHelper paidLiveTicketQRCodeShareHelper = (PaidLiveTicketQRCodeShareHelper) aLambdaS952S0100000_15.l0;
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0OwJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    paidLiveTicketQRCodeShareHelper.getClass();
                    float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(280.0f) / saveBitmap.getWidth();
                    Matrix matrix = new Matrix();
                    matrix.postScale(fLJIIIZ, fLJIIIZ);
                    Bitmap bitmap = saveBitmap;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), saveBitmap.getHeight(), matrix, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String message;
        Throwable th = (Throwable) obj2;
        ((KtvComponentMidiFeedViewModel) aLambdaS952S0100000_15.l0).p.set(((Boolean) obj).booleanValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaEngineFactory loadLibrary fail in callback: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C661500PqL.LIZIZ("KtvComponentMidiFeedViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        DraweeController controller;
        Animatable animatable;
        DraweeController controller2;
        Animatable animatable2;
        ((Number) obj).intValue();
        if (((Boolean) obj2).booleanValue() && (controller = ((KtvThemeControl) aLambdaS952S0100000_15.l0).LIZIZ.getController()) != null && (animatable = controller.getAnimatable()) != null && animatable.isRunning() && (controller2 = ((KtvThemeControl) aLambdaS952S0100000_15.l0).LIZIZ.getController()) != null && (animatable2 = controller2.getAnimatable()) != null) {
            animatable2.stop();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C650160PVj on = (C650160PVj) obj;
        C650190PVm it = (C650190PVm) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C650190PVm it = (C650190PVm) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        MusicPanel musicPanel;
        C0PWE on = (C0PWE) obj;
        C651240PZn it = (C651240PZn) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        MusicPanel musicPanel2 = it.LIZJ;
        if (musicPanel2 == null) {
            musicPanel = on.LIZIZ;
        } else {
            musicPanel = musicPanel2;
        }
        C0PV8 c0pv8 = it.LIZLLL;
        if (musicPanel2 == null) {
            musicPanel2 = on.LIZIZ;
        }
        C0PWA c0pwa = new C0PWA(musicPanel, c0pv8, new C0PWD(it.LJ, musicPanel2, new ArrayList()));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C0PVI it = (C0PVI) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWB c0pwb = new C0PWB(on.LIZIZ, on.LIZLLL);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwb, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C650190PVm it = (C650190PVm) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        MusicPanel musicPanel;
        C0PWA on = (C0PWA) obj;
        C651240PZn it = (C651240PZn) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        MusicPanel musicPanel2 = it.LIZJ;
        if (musicPanel2 == null) {
            musicPanel = on.LIZIZ;
        } else {
            musicPanel = musicPanel2;
        }
        C0PV8 c0pv8 = it.LIZLLL;
        C0PWD c0pwd = on.LIZLLL;
        long j = it.LJ;
        if (musicPanel2 == null) {
            musicPanel2 = c0pwd.LIZIZ;
        }
        C0PWA c0pwa = new C0PWA(musicPanel, c0pv8, C0PWD.LIZ(c0pwd, j, musicPanel2, 4));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C0PVJ it = (C0PVJ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWA c0pwa = new C0PWA(on.LIZIZ, null, on.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C0PVK it = (C0PVK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C651240PZn it = (C651240PZn) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWA c0pwa = new C0PWA(on.LIZIZ, it.LIZLLL, C0PWD.LIZ(on.LIZJ, it.LJ, null, 6));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C650160PVj on = (C650160PVj) obj;
        C0PVK it = (C0PVK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C0PVK it = (C0PVK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C651240PZn it = (C651240PZn) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        MusicPanel musicPanel = on.LIZIZ;
        C0PWA c0pwa = new C0PWA(musicPanel, it.LIZLLL, new C0PWD(it.LJ, musicPanel, new ArrayList()));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C0PVW it = (C0PVW) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C0PWD c0pwd = new C0PWD(10L, on.LIZIZ, it.LIZJ);
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWA c0pwa = new C0PWA(on.LIZIZ, null, c0pwd);
        C650260PVt c650260PVt = new C650260PVt(on.LIZIZ, c0pwd);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c650260PVt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWE on = (C0PWE) obj;
        C0PVL it = (C0PVL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C650280PVv c650280PVv = new C650280PVv(true);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c650280PVv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C0PVI it = (C0PVI) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWB c0pwb = new C0PWB(on.LIZIZ, on.LIZLLL);
        C650300PVx c650300PVx = C650300PVx.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwb, c650300PVx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C0PVK it = (C0PVK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C650280PVv c650280PVv = new C650280PVv(false);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c650280PVv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C0PVL it = (C0PVL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C650280PVv c650280PVv = new C650280PVv(true);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c650280PVv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWA on = (C0PWA) obj;
        C651240PZn it = (C651240PZn) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWA c0pwa = new C0PWA(on.LIZIZ, it.LIZLLL, C0PWD.LIZ(on.LIZLLL, it.LJ, null, 6));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C0PVJ it = (C0PVJ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWA c0pwa = new C0PWA(on.LIZIZ, null, on.LIZJ);
        C650300PVx c650300PVx = C650300PVx.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c650300PVx);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C0PVK it = (C0PVK) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWE c0pwe = new C0PWE(it.LIZJ);
        C650280PVv c650280PVv = new C650280PVv(false);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwe, c650280PVv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PWB on = (C0PWB) obj;
        C0PVL it = (C0PVL) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C650160PVj c650160PVj = C650160PVj.LIZIZ;
        C650280PVv c650280PVv = new C650280PVv(true);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c650160PVj, c650280PVv);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C0PVZ curState;
        int iIntValue = ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        BaseCoreViewModel baseCoreViewModel = ((KtvRoomViewModel) aLambdaS952S0100000_15.l0).p;
        if (baseCoreViewModel != null) {
            curState = baseCoreViewModel.getCurState();
        } else {
            curState = null;
        }
        if ((curState instanceof C0PWA) && ((KtvRoomViewModel) aLambdaS952S0100000_15.l0).d.Fl1() && iIntValue == 1) {
            ToastUtil.centerToast("检测到发热严重，建议切歌后稍后再点歌");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CheckDesktopGuideCanShowResultModel checkDesktopGuideCanShowResultModel = new CheckDesktopGuideCanShowResultModel();
        checkDesktopGuideCanShowResultModel.LIZIZ(CheckDesktopGuideCanShowResultModel.Code.Success);
        checkDesktopGuideCanShowResultModel.LIZ(Boolean.valueOf(zBooleanValue));
        ((C1121600fBT) aLambdaS952S0100000_15.l0).finishWithResult(checkDesktopGuideCanShowResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String methodName = (String) obj;
        HashMap hashMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        InterfaceC642540P2b interfaceC642540P2bLJIILL = ((InterfaceC642470P1u) aLambdaS952S0100000_15.l0).LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_ENGINE_EVENT, new C0P5A(methodName), hashMap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String methodName = (String) obj;
        HashMap hashMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        InterfaceC642540P2b interfaceC642540P2bLJIILL = ((InterfaceC642470P1u) aLambdaS952S0100000_15.l0).LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_ENGINE_EVENT_EX, new C0P5A(methodName), hashMap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        String methodName = (String) obj;
        HashMap hashMap = (HashMap) obj2;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        InterfaceC642540P2b interfaceC642540P2bLJIILL = ((InterfaceC642470P1u) aLambdaS952S0100000_15.l0).LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.RTC_WTN_STREAM_EVENT, new C0P5A(methodName), hashMap));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        AbstractC654000PeF abstractC654000PeFLJIILIIL;
        FrameLayout.LayoutParams layoutParams;
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        InterfaceC653610Pdc interfaceC653610PdcFV = ((PracticeSongFragment) aLambdaS952S0100000_15.l0).FV();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (interfaceC653610PdcFV != null) {
            abstractC654000PeFLJIILIIL = interfaceC653610PdcFV.LJIILIIL();
        } else {
            abstractC654000PeFLJIILIIL = null;
        }
        if ((abstractC654000PeFLJIILIIL instanceof ScrollLyricConfigV2) && abstractC654000PeFLJIILIIL != null) {
            PracticeSongFragment practiceSongFragment = (PracticeSongFragment) aLambdaS952S0100000_15.l0;
            if (abstractC654000PeFLJIILIIL.LIZ > 0) {
                LyricSeekLine lyricSeekLine = practiceSongFragment.G;
                if (lyricSeekLine != null) {
                    layoutParams2 = lyricSeekLine.getLayoutParams();
                }
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.topMargin = layoutParams.height / 2;
                    layoutParams.gravity = -1;
                    LyricSeekLine lyricSeekLine2 = practiceSongFragment.G;
                    if (lyricSeekLine2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lyricSeekLine2, layoutParams);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int i;
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        if (((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZIZ()) {
            ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZ(false, false);
        }
        ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LJII(true);
        if (((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZLLL()) {
            i = R.string.__res_0x7f119e24;
        } else {
            i = R.string.__res_0x7f119e25;
        }
        ToastUtil.centerToast(i);
        KtvContext.L1.getClass();
        C0PWP.LJI().Dl1().setValue(Boolean.TRUE);
        String strLIZ = C295200Bat.LIZ();
        String ownerUserIdString = C309490Bxw.LIZJ().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        KtvLoggerHelper.LJJJI(C309490Bxw.LIZJ().getRoomId(), strLIZ, "sound_card", ownerUserIdString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) throws JSONException {
        String tag = (String) obj;
        MusicPanel musicPanel = (MusicPanel) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (C270760AcZ.LJIIIIZZ()) {
            C0PRG c0prg = C0PRG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KSong stateMachineFinishCB tag: ");
            sb.append(tag);
            String strRelease = StringBuilderCache.release(sb);
            c0prg.getClass();
            C0PRG.LJJJIL(musicPanel, strRelease);
        }
        if (Intrinsics.areEqual(tag, "Singing") && musicPanel != null) {
            KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) aLambdaS952S0100000_15.l0;
            ktvComponentUIWidget.Ah(musicPanel);
            KtvComponentMidiViewModel ktvComponentMidiViewModel = ktvComponentUIWidget.f6719O;
            if (ktvComponentMidiViewModel != null) {
                boolean z = true;
                if (!KtvUtilsKt.LJJI(musicPanel.getMusic())) {
                    z = false;
                }
                ktvComponentMidiViewModel.cl1(musicPanel, z);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) throws JSONException {
        String tag = (String) obj;
        MusicPanel musicPanel = (MusicPanel) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (C270760AcZ.LJIIIIZZ()) {
            C0PRG c0prg = C0PRG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ktv stateMachineFinishCB tag: ");
            sb.append(tag);
            String strRelease = StringBuilderCache.release(sb);
            c0prg.getClass();
            C0PRG.LJJJIL(musicPanel, strRelease);
        }
        if (Intrinsics.areEqual(tag, "Singing") && musicPanel != null) {
            ((C0PTU) aLambdaS952S0100000_15.l0).al1(musicPanel, KtvUtilsKt.LJJI(musicPanel.getMusic()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        GetMVListResponse getMVListResponse = (GetMVListResponse) obj;
        ((Boolean) obj2).booleanValue();
        int size = 0;
        if (getMVListResponse == null) {
            ArrayList arrayList = (ArrayList) ((OpusPreviewDialog) aLambdaS952S0100000_15.l0).getVm().c.getValue();
            List list = (List) ((OpusPreviewDialog) aLambdaS952S0100000_15.l0).getVm().b.getValue();
            if ((arrayList != null && !arrayList.isEmpty()) || (list != null && !list.isEmpty())) {
                Function2<Integer, Boolean, Unit> dialogExposureListener = ((OpusPreviewDialog) aLambdaS952S0100000_15.l0).getDialogExposureListener();
                if (dialogExposureListener != null) {
                    if (arrayList != null) {
                        size = arrayList.size();
                    }
                    dialogExposureListener.invoke(Integer.valueOf(size), Boolean.FALSE);
                }
            } else {
                ((OpusPreviewDialog) aLambdaS952S0100000_15.l0).showErrorView();
            }
        } else {
            Function2<Integer, Boolean, Unit> dialogExposureListener2 = ((OpusPreviewDialog) aLambdaS952S0100000_15.l0).getDialogExposureListener();
            if (dialogExposureListener2 != null) {
                List<KtvMVInfo> list2 = getMVListResponse.c;
                if (list2 != null) {
                    size = list2.size();
                }
                dialogExposureListener2.invoke(Integer.valueOf(size), Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        RoomLinkMicSyncData roomLinkMicSyncData;
        ClientUIInfo clientUIInfo;
        ArrayList arrayList;
        Map<String, UserChorusInfo> userInfoString;
        Collection<UserChorusInfo> collectionValues;
        String syncKey = (String) obj;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = (RealTimeChorusMainViewWidget) aLambdaS952S0100000_15.l0;
        realTimeChorusMainViewWidget.getClass();
        if (Intrinsics.areEqual(syncKey, MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA.getSyncKey()) && (obj2 instanceof RoomLinkMicSyncData) && (roomLinkMicSyncData = (RoomLinkMicSyncData) obj2) != null && (clientUIInfo = roomLinkMicSyncData.clientUIInfo) != null) {
            ((ArrayList) realTimeChorusMainViewWidget.U).clear();
            List<UserChorusInfo> list = realTimeChorusMainViewWidget.U;
            RealTimeChorusUIInfo realTimeChorusInfo = clientUIInfo.getRealTimeChorusInfo();
            if (realTimeChorusInfo != null && (userInfoString = realTimeChorusInfo.getUserInfoString()) != null && (collectionValues = userInfoString.values()) != null) {
                arrayList = new ArrayList();
                for (Object obj3 : collectionValues) {
                    if (((UserChorusInfo) obj3).getOrder() > 0) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            ((ArrayList) list).addAll(arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        if (iIntValue > 0) {
            float f = iIntValue;
            LyricsDisplayConfig lyricsDisplayConfig = ((LyricComponentImplManager) aLambdaS952S0100000_15.l0).LIZ;
            if (lyricsDisplayConfig.LIZLLL != f) {
                lyricsDisplayConfig.LJFF(f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("size change,request:");
                sb.append(((LyricComponentImplManager) aLambdaS952S0100000_15.l0).LIZJ);
                C652170PbI.LIZLLL(StringBuilderCache.release(sb));
                C652110PbC c652110PbC = ((LyricComponentImplManager) aLambdaS952S0100000_15.l0).LIZJ;
                if (c652110PbC != null) {
                    LyricComponentImplManager lyricComponentImplManager = (LyricComponentImplManager) aLambdaS952S0100000_15.l0;
                    lyricComponentImplManager.LIZIZ.LIZJ.LIZ(c652110PbC, lyricComponentImplManager.LIZ);
                    c652110PbC.LIZLLL(c652110PbC);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptureWidthHeightChange width=");
        sb.append(iIntValue);
        sb.append(" height=");
        sb.append(iIntValue2);
        C0P9S.LIZJ("AndroidClient", StringBuilderCache.release(sb));
        AndroidClient androidClient = (AndroidClient) aLambdaS952S0100000_15.l0;
        InterfaceC316300CLh interfaceC316300CLh = androidClient.LIZIZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(androidClient, 22, 0L, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        Long l;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAppear: ");
        sb.append(zBooleanValue);
        C1EWE.LIZIZ(4, "AudiencePreloadToolbarView", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            C0QEQ c0qeq = ((C0QES) aLambdaS952S0100000_15.l0).c;
            if (c0qeq != null) {
                Long lValueOf = Long.valueOf(c0qeq.b);
                if (lValueOf.longValue() == 0) {
                    C0QES c0qes = (C0QES) aLambdaS952S0100000_15.l0;
                    lValueOf.longValue();
                    c0qes.c.b = HostProxy.getHostService().getLiveService().getTimeStamp("enter_room", "start") + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis());
                }
            }
            C0QEQ c0qeq2 = ((C0QES) aLambdaS952S0100000_15.l0).c;
            if (c0qeq2 != null && (l = c0qeq2.c) != null && l.longValue() == 0) {
                C0QES c0qes2 = (C0QES) aLambdaS952S0100000_15.l0;
                l.longValue();
                c0qes2.c.c = Long.valueOf(SystemClock.elapsedRealtime() - c0qes2.c.b);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("duration: ");
                sb2.append(c0qes2.c.c);
                C1EWE.LIZIZ(4, "AudiencePreloadToolbarView", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LJII(false);
        boolean zLJI = ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LJI();
        int i = R.string.__res_0x7f119e23;
        if (zLJI) {
            if (((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZLLL()) {
                ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZ(true, false);
            }
            if (((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZLLL()) {
                i = R.string.__res_0x7f119e22;
            }
            ToastUtil.centerToast(i);
        } else {
            if (((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZIZ()) {
                ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZ(false, false);
            }
            if (((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LIZLLL()) {
                i = R.string.__res_0x7f119e21;
            }
            ToastUtil.centerToast(i);
        }
        ((InterfaceC651300PZt) aLambdaS952S0100000_15.l0).LJII(false);
        KtvContext.L1.getClass();
        C0PWP.LJI().Dl1().setValue(Boolean.FALSE);
        String strLIZ = C295200Bat.LIZ();
        String ownerUserIdString = C309490Bxw.LIZJ().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        KtvLoggerHelper.LJJJI(C309490Bxw.LIZJ().getRoomId(), strLIZ, "earphone", ownerUserIdString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        boolean z;
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Boolean value;
        InterfaceC650530PWu interfaceC650530PWu;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        InterfaceC650530PWu interfaceC650530PWu2 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
        if (interfaceC650530PWu2 != null) {
            interfaceC650530PWu2.LJII(false);
        }
        InterfaceC650530PWu interfaceC650530PWu3 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
        if (interfaceC650530PWu3 != null && interfaceC650530PWu3.LJI()) {
            z = true;
        } else {
            z = false;
        }
        int i = R.string.__res_0x7f119e23;
        if (z) {
            if (((InterfaceC650530PWu) aLambdaS952S0100000_15.l0).LIZLLL()) {
                ((InterfaceC650530PWu) aLambdaS952S0100000_15.l0).LJJI(true);
            }
            if (((InterfaceC650530PWu) aLambdaS952S0100000_15.l0).LIZLLL()) {
                i = R.string.__res_0x7f119e22;
            }
            ToastUtil.centerToast(i);
        } else {
            InterfaceC650530PWu interfaceC650530PWu4 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
            if (interfaceC650530PWu4 != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWu4.LJIILLIIL()) != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue() && (interfaceC650530PWu = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0) != null) {
                interfaceC650530PWu.LJJI(false);
            }
            InterfaceC650530PWu interfaceC650530PWu5 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
            if (interfaceC650530PWu5 != null && interfaceC650530PWu5.LIZLLL()) {
                i = R.string.__res_0x7f119e21;
            }
            ToastUtil.centerToast(i);
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtDl1 = ktvContextLJI.Dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Boolean.FALSE);
        }
        String strLIZ = C295200Bat.LIZ();
        String ownerUserIdString = C309490Bxw.LIZJ().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        KtvLoggerHelper.LJJJI(C309490Bxw.LIZJ().getRoomId(), strLIZ, "earphone", ownerUserIdString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Boolean value;
        InterfaceC650530PWu interfaceC650530PWu;
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        InterfaceC650530PWu interfaceC650530PWu2 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
        if (interfaceC650530PWu2 != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWu2.LJIILLIIL()) != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue() && (interfaceC650530PWu = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0) != null) {
            interfaceC650530PWu.LJJI(false);
        }
        InterfaceC650530PWu interfaceC650530PWu3 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
        if (interfaceC650530PWu3 != null) {
            interfaceC650530PWu3.LJII(true);
        }
        InterfaceC650530PWu interfaceC650530PWu4 = (InterfaceC650530PWu) aLambdaS952S0100000_15.l0;
        if (interfaceC650530PWu4 != null && interfaceC650530PWu4.LIZLLL()) {
            i = R.string.__res_0x7f119e24;
        } else {
            i = R.string.__res_0x7f119e25;
        }
        ToastUtil.centerToast(i);
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtDl1 = ktvContextLJI.Dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Boolean.TRUE);
        }
        String strLIZ = C295200Bat.LIZ();
        String ownerUserIdString = C309490Bxw.LIZJ().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        KtvLoggerHelper.LJJJI(C309490Bxw.LIZJ().getRoomId(), strLIZ, "sound_card", ownerUserIdString);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C650160PVj on = (C650160PVj) obj;
        C651240PZn it = (C651240PZn) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        MusicPanel musicPanel = it.LIZJ;
        if (musicPanel == null) {
            musicPanel = new MusicPanel(new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null), 0, null, false, null, null, null, 536870910);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWA c0pwa = new C0PWA(musicPanel, it.LIZLLL, new C0PWD(it.LJ, musicPanel, new ArrayList()));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwa, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        C650160PVj on = (C650160PVj) obj;
        C0PVI it = (C0PVI) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        MusicPanel musicPanel = it.LIZJ;
        if (musicPanel == null) {
            musicPanel = new MusicPanel(new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null), 0, null, false, null, null, null, 536870910);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS952S0100000_15.l0;
        C0PWB c0pwb = new C0PWB(musicPanel, new C0PWD(it.LIZLLL, musicPanel, new ArrayList()));
        C0PWS c0pws = C0PWS.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c0pwb, c0pws);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        SwitchItemType type = (SwitchItemType) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(type, "type");
        SwitchItemType switchItemType = SwitchItemType.AUDIENCE_SING;
        if (type == switchItemType) {
            KSongSettingDialog kSongSettingDialog = (KSongSettingDialog) aLambdaS952S0100000_15.l0;
            String strObtainActionType = kSongSettingDialog.obtainActionType(zBooleanValue);
            if (zBooleanValue) {
                PluginProperty<Boolean> pluginProperty = C0C07.LJLIL;
                if (!pluginProperty.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                    Context context = kSongSettingDialog.getContext();
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dc7);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119dc6);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    LiveDialog liveDialogLJFF = C0PSX.LJFF(context, strLJJIII, strLJJIII2, new ALambdaS28S1110000_15(kSongSettingDialog, zBooleanValue, strObtainActionType, 0), new ALambdaS128S0110000_15(kSongSettingDialog, zBooleanValue, 1));
                    if (liveDialogLJFF != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLJFF);
                    }
                } else {
                    kSongSettingDialog.updateSettingByType.invoke(switchItemType, Boolean.valueOf(zBooleanValue), strObtainActionType);
                }
            } else if (!kSongSettingDialog.closeAudienceSingSwitchPreCheck()) {
                kSongSettingDialog.reversalSwitchCheckedState(switchItemType);
            } else if (kSongSettingDialog.hasApplyUser()) {
                Context context2 = kSongSettingDialog.getContext();
                String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119dc1);
                Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119dc0);
                Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
                LiveDialog liveDialogLJFF2 = C0PSX.LJFF(context2, strLJJIII3, strLJJIII4, new ALambdaS28S1110000_15(kSongSettingDialog, zBooleanValue, strObtainActionType, 1), new ALambdaS128S0110000_15(kSongSettingDialog, zBooleanValue, 2));
                if (liveDialogLJFF2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLJFF2);
                }
            } else {
                kSongSettingDialog.updateSettingByType.invoke(switchItemType, Boolean.valueOf(zBooleanValue), strObtainActionType);
            }
        } else {
            SwitchItemType switchItemType2 = SwitchItemType.MULTI_CHORUS;
            if (type == switchItemType2) {
                KSongSettingDialog kSongSettingDialog2 = (KSongSettingDialog) aLambdaS952S0100000_15.l0;
                String strObtainActionType2 = kSongSettingDialog2.obtainActionType(zBooleanValue);
                if (zBooleanValue && C0PSE.LIZ()) {
                    Context context3 = kSongSettingDialog2.getContext();
                    String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a853);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
                    String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f11a852);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
                    LiveDialog liveDialogLJFF3 = C0PSX.LJFF(context3, strLJJIII5, strLJJIII6, new ALambdaS28S1110000_15(kSongSettingDialog2, zBooleanValue, strObtainActionType2, 2), new ALambdaS128S0110000_15(kSongSettingDialog2, zBooleanValue, 3));
                    if (liveDialogLJFF3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLJFF3);
                    }
                } else {
                    kSongSettingDialog2.updateSettingByType.invoke(switchItemType2, Boolean.valueOf(zBooleanValue), strObtainActionType2);
                }
            } else if (type == SwitchItemType.KTV_CHALLENGE) {
                KSongSettingDialog kSongSettingDialog3 = (KSongSettingDialog) aLambdaS952S0100000_15.l0;
                C271180AdF.LIZIZ(kSongSettingDialog3.obtainActionType(zBooleanValue), type);
                if (!zBooleanValue) {
                    C0PR0.d.getClass();
                    C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
                    if (c0pscLIZIZ != null) {
                        C651420Pa5 c651420Pa5Yc0 = c0pscLIZIZ.Yc0();
                        KtvContext.L1.getClass();
                        C0PWP.LJI().Bl1().LIZ(new C651400Pa3(c651420Pa5Yc0.LIZJ, c651420Pa5Yc0.LIZLLL, ChallengeChangeType.SWITCH_TURN_OFF, SwitchStatus.CLOSE.getValue(), "ksong_setting_page", "", c651420Pa5Yc0.LJFF, 256));
                    }
                } else {
                    Context context4 = kSongSettingDialog3.getContext();
                    if (context4 != null) {
                        C0PSE.LJ(context4, "ksong_setting_page");
                    }
                    kSongSettingDialog3.dismissMainDialog(kSongSettingDialog3.getContext());
                }
                kSongSettingDialog3.dismissAllowingStateLoss();
            } else {
                SwitchItemType switchItemType3 = SwitchItemType.HIDE_LYRICS_FOR_SUBTITLE;
                if (type == switchItemType3) {
                    ((KSongSettingDialog) aLambdaS952S0100000_15.l0).updateSettingByType.invoke(switchItemType3, Boolean.valueOf(zBooleanValue), ((KSongSettingDialog) aLambdaS952S0100000_15.l0).obtainActionType(zBooleanValue));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) throws JSONException {
        IRoom value;
        InterfaceC1162204Zt<C0PW2> interfaceC1162204ZtQl1;
        C0PW2 value2;
        long jLJIILIIL;
        InterfaceC1162204Zt<IRoom> room;
        ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn() && !C270760AcZ.LJIIIIZZ()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJFF = C313670CBe.LJFF((KtvRoomCardWidget) aLambdaS952S0100000_15.l0);
            if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            InterfaceC649360PSh interfaceC649360PSh = ((KtvRoomCardWidget) aLambdaS952S0100000_15.l0).i;
            if (interfaceC649360PSh != null && interfaceC649360PSh.T01()) {
                KtvContext.L1.getClass();
                if (C0PWP.LJI().Fl1()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", "ktv_singing_alert");
                    KtvContext ktvContextLJI = C0PWP.LJI();
                    long roomId = 0;
                    if (ktvContextLJI != null && (interfaceC1162204ZtQl1 = ktvContextLJI.ql1()) != null && (value2 = interfaceC1162204ZtQl1.getValue()) != null) {
                        KtvMusic ktvMusicLIZIZ = value2.LIZIZ();
                        if (ktvMusicLIZIZ != null) {
                            jLJIILIIL = ktvMusicLIZIZ.LJIILIIL();
                        } else {
                            jLJIILIIL = 0;
                        }
                        jSONObject.put("music_id", jLJIILIIL);
                    }
                    KtvRoomCardWidget ktvRoomCardWidget = (KtvRoomCardWidget) aLambdaS952S0100000_15.l0;
                    if (value != null) {
                        roomId = value.getRoomId();
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    ktvRoomCardWidget.getClass();
                    ktvRoomCardWidget.q.add(((LinkApis) LiveClient.get().getService(LinkApis.class)).degradeAlertRequest(roomId, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(217), 265), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(218), 265)));
                    KtvRoomCardWidget ktvRoomCardWidget2 = (KtvRoomCardWidget) aLambdaS952S0100000_15.l0;
                    ktvRoomCardWidget2.getClass();
                    LiveDialog.Builder builder = new LiveDialog.Builder(ktvRoomCardWidget2.context, 4);
                    C297850BfA c297850BfA = builder.LIZ;
                    c297850BfA.LJIIJ = true;
                    c297850BfA.LIZLLL = "检测到你卡顿严重，是否先切歌稍后再试？";
                    builder.LIZJ(0, "确定", new ACListenerS542S0100000_15(ktvRoomCardWidget2, 5));
                    builder.LIZJ(1, "取消", new DialogInterface.OnClickListener() { // from class: X.0PUc
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.LJII();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS952S0100000_15 aLambdaS952S0100000_15, Object obj, Object obj2) {
        final long jLJI;
        String str;
        String str2;
        String str3;
        String str4;
        String filePath = (String) obj;
        final long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        ((SaveProgressFloatWindowManager) aLambdaS952S0100000_15.l0).LIZ = filePath;
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && interfaceC1162704ZyAl1.getValue() != null) {
            SaveProgressFloatWindowManager saveProgressFloatWindowManager = (SaveProgressFloatWindowManager) aLambdaS952S0100000_15.l0;
            SoloKtvTimelineManager soloKtvTimelineManager = saveProgressFloatWindowManager.LJ;
            if (soloKtvTimelineManager != null) {
                jLJI = soloKtvTimelineManager.LJI();
            } else {
                jLJI = 0;
            }
            AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
            String str5 = "";
            if (abstractC660460Pof instanceof C660540Pon) {
                ActivityUtil.LIZ.getClass();
                final Activity activityLIZLLL = ActivityUtil.LIZLLL();
                final Function3<Boolean, String, String, Unit> releaseFloatWindowCB = saveProgressFloatWindowManager.LJI;
                final Function1<Integer, Unit> updateProgressCB = saveProgressFloatWindowManager.LJIIIIZZ;
                Intrinsics.checkNotNullParameter(releaseFloatWindowCB, "releaseFloatWindowCB");
                Intrinsics.checkNotNullParameter(updateProgressCB, "updateProgressCB");
                C652520Pbr c652520Pbr = C652520Pbr.LIZ;
                c652520Pbr.getClass();
                JSONObject jSONObject = new JSONObject();
                c652520Pbr.LJIIL(jSONObject);
                C652520Pbr.LJIIJJI(jSONObject);
                C0CKT c0ckt = C0CKT.LIZ;
                LinkMonitorData linkMonitorData = LinkMonitorData.BusinessSoloKtvPublishStart;
                C0CKT.LJIJJLI(c0ckt, linkMonitorData, jSONObject, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("api call publish start:");
                sb.append(linkMonitorData.getEventTypeValue());
                sb.append(", extra:");
                sb.append(jSONObject);
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SoloKtvFullLinkMonitor");
                sb2.append(" :");
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(C652520Pbr.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                C660190PoE.LIZLLL = C660560Pop.LIZ;
                C660190PoE.LIZJ(C660190PoE.LJ);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C660190PoE.LJFF = string;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                String str6 = C660190PoE.LIZIZ;
                List<String> list = C660190PoE.LIZJ;
                String str7 = C660190PoE.LJFF;
                C660250PoK c660250PoK = C660190PoE.LJ;
                if (c660250PoK != null) {
                    str3 = c660250PoK.LIZIZ;
                } else {
                    str3 = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("anchor_type", "13048");
                if (str3 == null) {
                    str3 = "";
                }
                linkedHashMap.put("anchor_id", str3);
                C660250PoK c660250PoK2 = C660190PoE.LJ;
                if (c660250PoK2 == null || (str4 = c660250PoK2.LIZJ) == null) {
                    str4 = "";
                }
                String str8 = C652510Pbq.LIZ().l;
                if (str8 != null) {
                    str5 = str8;
                }
                ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).soloKtvVideoSilentPublish(activityLIZLLL, new SoloKtvPublishModel(filePath, "solo_ktv", str6, list, str7, linkedHashMap, str4, str5, C652710PcA.LJJIIJ(), C652710PcA.LJJIIJZLJL(), C652710PcA.LJJIII(), C652710PcA.LJJIIZ()), new InterfaceC20848416bP() { // from class: com.bytedance.android.live.soloktv.util.VideoPublishUtil$publish$1
                    @Override // X.InterfaceC20848416bP
                    public final void LIZ(String creationId) {
                        Intrinsics.checkNotNullParameter(creationId, "creationId");
                    }

                    @Override // X.InterfaceC20848416bP
                    public final void LIZJ() throws JSONException {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS134S1200000_2((Function3) releaseFloatWindowCB, (Function3<? super Boolean, ? super String, ? super String, Unit>) "publish error", (String) activityLIZLLL, (Context) 0));
                        C652520Pbr c652520Pbr2 = C652520Pbr.LIZ;
                        c652520Pbr2.getClass();
                        JSONObject jSONObject2 = new JSONObject();
                        c652520Pbr2.LJIIL(jSONObject2);
                        C652520Pbr.LJIIJJI(jSONObject2);
                        jSONObject2.put(MiPushCommandMessage.KEY_REASON, "publish error");
                        C0CKT c0ckt2 = C0CKT.LIZ;
                        LinkMonitorData linkMonitorData2 = LinkMonitorData.BusinessSoloKtvPublishFail;
                        C0CKT.LJIJJLI(c0ckt2, linkMonitorData2, jSONObject2, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("api call publish fail:");
                        sb3.append(linkMonitorData2.getEventTypeValue());
                        sb3.append(", extra:");
                        sb3.append(jSONObject2);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        String strLIZIZ2 = C269880Ab9.LIZIZ();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("SoloKtvFullLinkMonitor");
                        sb4.append(" :");
                        sb4.append(strRelease2);
                        sb4.append(", invoke class :");
                        sb4.append(C652520Pbr.class.getSimpleName());
                        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
                    }

                    @Override // X.InterfaceC20848416bP
                    public final void LIZIZ() throws JSONException {
                        float f;
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS527S0200000_2((Function3) releaseFloatWindowCB, (Function3<? super Boolean, ? super String, ? super String, Unit>) activityLIZLLL, (Context) 6));
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j = jCurrentTimeMillis;
                        if (jCurrentTimeMillis2 > j) {
                            float f2 = jCurrentTimeMillis2 - j;
                            float fCurrentTimeMillis = jLJI / ((System.currentTimeMillis() - jCurrentTimeMillis) + jLongValue);
                            long j2 = jLJI;
                            if (j2 > 0) {
                                f = j2 / f2;
                            } else {
                                f = 0.0f;
                            }
                            C652520Pbr c652520Pbr2 = C652520Pbr.LIZ;
                            c652520Pbr2.getClass();
                            JSONObject jSONObject2 = new JSONObject();
                            c652520Pbr2.LJIIL(jSONObject2);
                            C652520Pbr.LJIIJJI(jSONObject2);
                            jSONObject2.put("video_duration", Float.valueOf(j2));
                            jSONObject2.put("duration", Float.valueOf(f2));
                            jSONObject2.put("total_duration", Float.valueOf(fCurrentTimeMillis));
                            jSONObject2.put("speed", Float.valueOf(f));
                            C0CKT c0ckt2 = C0CKT.LIZ;
                            LinkMonitorData linkMonitorData2 = LinkMonitorData.BusinessSoloKtvPublishSuccess;
                            C0CKT.LJIJJLI(c0ckt2, linkMonitorData2, jSONObject2, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("api call publish success:");
                            sb3.append(linkMonitorData2.getEventTypeValue());
                            sb3.append(", extra:");
                            sb3.append(jSONObject2);
                            String strRelease2 = StringBuilderCache.release(sb3);
                            String strLIZIZ2 = C269880Ab9.LIZIZ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("SoloKtvFullLinkMonitor");
                            sb4.append(" :");
                            sb4.append(strRelease2);
                            sb4.append(", invoke class :");
                            sb4.append(C652520Pbr.class.getSimpleName());
                            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
                        }
                    }

                    @Override // X.InterfaceC20848416bP
                    public final void LIZLLL(int i) {
                        updateProgressCB.invoke(Integer.valueOf(((int) (i * 0.2d)) + 80));
                    }
                });
            } else if (abstractC660460Pof instanceof C660550Poo) {
                ActivityUtil.LIZ.getClass();
                final Activity activityLIZLLL2 = ActivityUtil.LIZLLL();
                final Function3<Boolean, String, String, Unit> releaseFloatWindowCB2 = saveProgressFloatWindowManager.LJI;
                Intrinsics.checkNotNullParameter(releaseFloatWindowCB2, "releaseFloatWindowCB");
                C660190PoE.LIZLLL = new AbstractC660460Pof() { // from class: X.0Poq
                };
                C660190PoE.LIZJ(C660190PoE.LJ);
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C660190PoE.LJFF = string2;
                C652520Pbr c652520Pbr2 = C652520Pbr.LIZ;
                c652520Pbr2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                c652520Pbr2.LJIIL(jSONObject2);
                C652520Pbr.LJIIJJI(jSONObject2);
                C0CKT c0ckt2 = C0CKT.LIZ;
                LinkMonitorData linkMonitorData2 = LinkMonitorData.BusinessSoloKtvDraftStart;
                C0CKT.LJIJJLI(c0ckt2, linkMonitorData2, jSONObject2, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("api call draft start:");
                sb3.append(linkMonitorData2.getEventTypeValue());
                sb3.append(", extra:");
                sb3.append(jSONObject2);
                String strRelease2 = StringBuilderCache.release(sb3);
                String strLIZIZ2 = C269880Ab9.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SoloKtvFullLinkMonitor");
                sb4.append(" :");
                sb4.append(strRelease2);
                sb4.append(", invoke class :");
                sb4.append(C652520Pbr.class.getSimpleName());
                ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                String str9 = C660190PoE.LIZIZ;
                List<String> list2 = C660190PoE.LIZJ;
                String str10 = C660190PoE.LJFF;
                C660250PoK c660250PoK3 = C660190PoE.LJ;
                if (c660250PoK3 != null) {
                    str = c660250PoK3.LIZIZ;
                } else {
                    str = null;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("anchor_type", "13048");
                if (str == null) {
                    str = "";
                }
                linkedHashMap2.put("anchor_id", str);
                C660250PoK c660250PoK4 = C660190PoE.LJ;
                if (c660250PoK4 == null || (str2 = c660250PoK4.LIZJ) == null) {
                    str2 = "";
                }
                String str11 = C652510Pbq.LIZ().l;
                if (str11 != null) {
                    str5 = str11;
                }
                ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).soloKtvVideoSaveDraft(activityLIZLLL2, new SoloKtvPublishModel(filePath, "solo_ktv", str9, list2, str10, linkedHashMap2, str2, str5, C652710PcA.LJJIIJ(), C652710PcA.LJJIIJZLJL(), C652710PcA.LJJIII(), C652710PcA.LJJIIZ()), new C15B3() { // from class: com.bytedance.android.live.soloktv.util.VideoPublishUtil$saveDraft$1
                    @Override // X.C15B3
                    public final void LIZ() throws JSONException {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15((Function3) releaseFloatWindowCB2, (Function3<? super Boolean, ? super String, ? super String, Unit>) activityLIZLLL2, (Context) 38));
                        C652520Pbr c652520Pbr3 = C652520Pbr.LIZ;
                        c652520Pbr3.getClass();
                        JSONObject jSONObject3 = new JSONObject();
                        c652520Pbr3.LJIIL(jSONObject3);
                        C652520Pbr.LJIIJJI(jSONObject3);
                        jSONObject3.put(MiPushCommandMessage.KEY_REASON, "");
                        C0CKT c0ckt3 = C0CKT.LIZ;
                        LinkMonitorData linkMonitorData3 = LinkMonitorData.BusinessSoloKtvDraftFail;
                        C0CKT.LJIJJLI(c0ckt3, linkMonitorData3, jSONObject3, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("api call publish fail:");
                        sb5.append(linkMonitorData3.getEventTypeValue());
                        sb5.append(", extra:");
                        sb5.append(jSONObject3);
                        String strRelease3 = StringBuilderCache.release(sb5);
                        String strLIZIZ3 = C269880Ab9.LIZIZ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("SoloKtvFullLinkMonitor");
                        sb6.append(" :");
                        sb6.append(strRelease3);
                        sb6.append(", invoke class :");
                        sb6.append(C652520Pbr.class.getSimpleName());
                        ALogger.i(strLIZIZ3, StringBuilderCache.release(sb6));
                    }

                    @Override // X.C15B3
                    public final void onDraftSaveSuccess() throws JSONException {
                        float f;
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS527S0200000_2((Function3) releaseFloatWindowCB2, (Function3<? super Boolean, ? super String, ? super String, Unit>) activityLIZLLL2, (Context) 7));
                        if (System.currentTimeMillis() > jCurrentTimeMillis2) {
                            float fCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                            float fCurrentTimeMillis2 = jLJI / ((System.currentTimeMillis() - jCurrentTimeMillis2) + jLongValue);
                            long j = jLJI;
                            if (j > 0) {
                                f = j / fCurrentTimeMillis;
                            } else {
                                f = 0.0f;
                            }
                            C652520Pbr c652520Pbr3 = C652520Pbr.LIZ;
                            c652520Pbr3.getClass();
                            JSONObject jSONObject3 = new JSONObject();
                            c652520Pbr3.LJIIL(jSONObject3);
                            C652520Pbr.LJIIJJI(jSONObject3);
                            jSONObject3.put("video_duration", Float.valueOf(j));
                            jSONObject3.put("duration", Float.valueOf(fCurrentTimeMillis));
                            jSONObject3.put("total_duration", Float.valueOf(fCurrentTimeMillis2));
                            jSONObject3.put("speed", Float.valueOf(f));
                            C0CKT c0ckt3 = C0CKT.LIZ;
                            LinkMonitorData linkMonitorData3 = LinkMonitorData.BusinessSoloKtvDraftSuccess;
                            C0CKT.LJIJJLI(c0ckt3, linkMonitorData3, jSONObject3, LiveTracingMonitor.EventModule.SOLO_KTV, 0, null, false, null, 120);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("api call publish success:");
                            sb5.append(linkMonitorData3.getEventTypeValue());
                            sb5.append(", extra:");
                            sb5.append(jSONObject3);
                            String strRelease3 = StringBuilderCache.release(sb5);
                            String strLIZIZ3 = C269880Ab9.LIZIZ();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("SoloKtvFullLinkMonitor");
                            sb6.append(" :");
                            sb6.append(strRelease3);
                            sb6.append(", invoke class :");
                            sb6.append(C652520Pbr.class.getSimpleName());
                            ALogger.i(strLIZIZ3, StringBuilderCache.release(sb6));
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
