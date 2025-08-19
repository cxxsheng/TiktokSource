package kotlin.jvm.internal;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0GW1;
import X.C0M0O;
import X.C0RJL;
import X.C0RMG;
import X.C0T42;
import X.C0T5O;
import X.C0T93;
import X.C0T9A;
import X.C0TC7;
import X.C0THA;
import X.C0UTE;
import X.C1371380lgL;
import X.C1518840pWB;
import X.C1518850pWC;
import X.C1527810pke;
import X.C161B;
import X.C1BSH;
import X.C1GLY;
import X.C1H26;
import X.C1I1E;
import X.C1ILF;
import X.C20453114tq;
import X.C20742215zN;
import X.C21622919d2;
import X.C2377351Hv8;
import X.C2377401HvD;
import X.C2377411HvE;
import X.C2377451HvI;
import X.C2377461HvJ;
import X.C2377481HvL;
import X.C2377491HvM;
import X.C2377611HvY;
import X.C2381351I3u;
import X.C443301hE;
import X.C739230SsQ;
import X.C745180T4v;
import X.C748910TJe;
import X.C766080Tud;
import X.C950360ajH;
import X.C958790aws;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.presenter.BlockWordFlowPresenter;
import com.bytedance.android.livesdk.chatroom.roommanage.manage.bantalk.LiveRoomBanTalkPresenter;
import com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser.LiveRoomBanUserPresenter;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.constant.TopViewSlideType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.salamander.anniex.SLEventType;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.core.WaveNode$stateMachine$2;
import com.bytedance.wave.core.WaveNode.CancelCallback;
import com.bytedance.wave.core.WaveNode.StartNodeCallback;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.JumpReqType;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.ui.NearbyUgcDetailBottomPresenter;
import com.ss.android.ugc.aweme.closefriends.moment.anim.MomentPageShareAnimServiceImp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsMessageCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.GoodsShareCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.poi.PoiMessageCardHandler;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCHandler;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.PublishIMShareComponent;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.atfriend.AtFriendComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.checkpoint.CheckPointComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.otherlogic.OtherLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprecheck.PublishPreCheckComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.publishprefmob.PublishPrefMobComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.xbiz.CreationXBizPublishComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.text.DefaultTextStickerInputMobListener;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS524S0200000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l1 = alsComponentBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(C1ILF c1ilf, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1ilf;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(Activity activity, MomentPageShareAnimServiceImp momentPageShareAnimServiceImp, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = momentPageShareAnimServiceImp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS524S0200000_52(LiveRoomBanTalkPresenter liveRoomBanTalkPresenter, LiveRoomBanTalkPresenter liveRoomBanTalkPresenter2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = liveRoomBanTalkPresenter;
        this.l0 = liveRoomBanTalkPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(SLAnnieXMonitor sLAnnieXMonitor, C1518850pWC c1518850pWC, int i) {
        super(1);
        this.$t = i;
        this.l1 = sLAnnieXMonitor;
        this.l0 = c1518850pWC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(SLAnnieXMonitor sLAnnieXMonitor, C1527810pke c1527810pke, int i) {
        super(1);
        this.$t = i;
        this.l1 = sLAnnieXMonitor;
        this.l0 = c1527810pke;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS524S0200000_52(SLAnnieXMonitor sLAnnieXMonitor, SLAnnieXMonitor sLAnnieXMonitor2, Map<String, Object> map) {
        super(1);
        this.$t = map;
        this.l1 = sLAnnieXMonitor;
        this.l0 = sLAnnieXMonitor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WaveNet waveNet, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = waveNet;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WaveNode.CancelCallback cancelCallback, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = cancelCallback;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WaveNode$stateMachine$2 waveNode$stateMachine$2, C0T42 c0t42, int i) {
        super(1);
        this.$t = i;
        this.l1 = waveNode$stateMachine$2;
        this.l0 = c0t42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WaveNode waveNode, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l1 = waveNode;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS524S0200000_52(GoodsMessageCardHandler goodsMessageCardHandler, GoodsMessageCardHandler goodsMessageCardHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = goodsMessageCardHandler;
        this.l0 = goodsMessageCardHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS524S0200000_52(PoiMessageCardHandler poiMessageCardHandler, PoiMessageCardHandler poiMessageCardHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = poiMessageCardHandler;
        this.l0 = poiMessageCardHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(CreationData creationData, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(DefaultTextStickerInputMobListener defaultTextStickerInputMobListener, C1371380lgL c1371380lgL, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultTextStickerInputMobListener;
        this.l0 = c1371380lgL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WXMediaMessage wXMediaMessage, WechatChannel wechatChannel, int i) {
        super(1);
        this.$t = i;
        this.l0 = wXMediaMessage;
        this.l1 = wechatChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WXMediaMessage wXMediaMessage, WechatMomentChannel wechatMomentChannel, int i) {
        super(1);
        this.$t = i;
        this.l0 = wXMediaMessage;
        this.l1 = wechatMomentChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(ALambdaS132S1200000_52 aLambdaS132S1200000_52, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l1 = aLambdaS132S1200000_52;
        this.l0 = th;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((GoodsMessageCardHandler) aLambdaS524S0200000_52.l1).LJIILJJIL((List) aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((GoodsShareCardHandler) aLambdaS524S0200000_52.l1).LJIILJJIL((List) aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((PoiMessageCardHandler) aLambdaS524S0200000_52.l1).LJIILJJIL((List) aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNode.this.LJ.LJFF(aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishIMShareComponent publishIMShareComponent = new PublishIMShareComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishIMShareComponent.afterInit$als_release(jUptimeMillis);
        return publishIMShareComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0RMG c0rmg = new C0RMG(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0rmg.afterInit$als_release(jUptimeMillis);
        return c0rmg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC753930Tb2 abstractC753930Tb2 = ((WaveNode) aLambdaS524S0200000_52.l1).LIZJ;
        if (abstractC753930Tb2 != null) {
            abstractC753930Tb2.LIZIZ(aLambdaS524S0200000_52.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishIMShareComponent publishIMShareComponent = new PublishIMShareComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishIMShareComponent.afterInit$als_release(jUptimeMillis);
        return publishIMShareComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0THA c0tha = new C0THA(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tha.afterInit$als_release(jUptimeMillis);
        return c0tha;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0RMG c0rmg = new C0RMG(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0rmg.afterInit$als_release(jUptimeMillis);
        return c0rmg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishIMShareComponent publishIMShareComponent = new PublishIMShareComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishIMShareComponent.afterInit$als_release(jUptimeMillis);
        return publishIMShareComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS524S0200000_52.l1, (Context) aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS524S0200000_52.l1, (Context) aLambdaS524S0200000_52.l0);
        creativeMobEvent.appendParam("is_local_item", 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((Activity) aLambdaS524S0200000_52.l0).getWindow().setSharedElementEnterTransition(null);
        ((MomentPageShareAnimServiceImp) aLambdaS524S0200000_52.l1).LJIIIZ((Activity) aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((Activity) aLambdaS524S0200000_52.l0).getWindow().setSharedElementEnterTransition(null);
        ((MomentPageShareAnimServiceImp) aLambdaS524S0200000_52.l1).LJIIIZ((Activity) aLambdaS524S0200000_52.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0THA c0tha = new C0THA(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tha.afterInit$als_release(jUptimeMillis);
        return c0tha;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ReeditComponent reeditComponent = new ReeditComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        reeditComponent.afterInit$als_release(jUptimeMillis);
        return reeditComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0RMG c0rmg = new C0RMG(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0rmg.afterInit$als_release(jUptimeMillis);
        return c0rmg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ReeditComponent reeditComponent = new ReeditComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        reeditComponent.afterInit$als_release(jUptimeMillis);
        return reeditComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0RMG c0rmg = new C0RMG(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0rmg.afterInit$als_release(jUptimeMillis);
        return c0rmg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ReeditComponent reeditComponent = new ReeditComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        reeditComponent.afterInit$als_release(jUptimeMillis);
        return reeditComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0THA c0tha = new C0THA(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tha.afterInit$als_release(jUptimeMillis);
        return c0tha;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0RMG c0rmg = new C0RMG(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0rmg.afterInit$als_release(jUptimeMillis);
        return c0rmg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T9A c0t9a = new C0T9A(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t9a.afterInit$als_release(jUptimeMillis);
        return c0t9a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ReeditComponent reeditComponent = new ReeditComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        reeditComponent.afterInit$als_release(jUptimeMillis);
        return reeditComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CheckPointComponent checkPointComponent = new CheckPointComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        checkPointComponent.afterInit$als_release(jUptimeMillis);
        return checkPointComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0T93 c0t93 = new C0T93(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0t93.afterInit$als_release(jUptimeMillis);
        return c0t93;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPrefMobComponent publishPrefMobComponent = new PublishPrefMobComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPrefMobComponent.afterInit$als_release(jUptimeMillis);
        return publishPrefMobComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((WaveNet) aLambdaS524S0200000_52.l1).LJI.LIZLLL(new C745180T4v(aLambdaS524S0200000_52.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DraftAndPublishComponent draftAndPublishComponent = new DraftAndPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        draftAndPublishComponent.afterInit$als_release(jUptimeMillis);
        return draftAndPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        OtherLogicComponent otherLogicComponent = new OtherLogicComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        otherLogicComponent.afterInit$als_release(jUptimeMillis);
        return otherLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C766080Tud c766080Tud = new C766080Tud(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c766080Tud.afterInit$als_release(jUptimeMillis);
        return c766080Tud;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CreationXBizPublishComponent creationXBizPublishComponent = new CreationXBizPublishComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        creationXBizPublishComponent.afterInit$als_release(jUptimeMillis);
        return creationXBizPublishComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0RMG c0rmg = new C0RMG(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0rmg.afterInit$als_release(jUptimeMillis);
        return c0rmg;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C748910TJe c748910TJe = new C748910TJe(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c748910TJe.afterInit$als_release(jUptimeMillis);
        return c748910TJe;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0TC7 c0tc7 = new C0TC7(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c0tc7.afterInit$als_release(jUptimeMillis);
        return c0tc7;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AtFriendComponent atFriendComponent = new AtFriendComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        atFriendComponent.afterInit$als_release(jUptimeMillis);
        return atFriendComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C739230SsQ c739230SsQ = new C739230SsQ(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        c739230SsQ.afterInit$als_release(jUptimeMillis);
        return c739230SsQ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishPreCheckComponent publishPreCheckComponent = new PublishPreCheckComponent(it);
        ((AlsComponentBuilder) aLambdaS524S0200000_52.l1).getClass();
        publishPreCheckComponent.afterInit$als_release(jUptimeMillis);
        return publishPreCheckComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((BlockWordFlowPresenter) aLambdaS524S0200000_52.l1).LJFF.remove(Integer.valueOf(((C958790aws) aLambdaS524S0200000_52.l0).LIZIZ()));
        ((BlockWordFlowPresenter) aLambdaS524S0200000_52.l1).LIZ.LJI((C958790aws) aLambdaS524S0200000_52.l0);
        BlockWordFlowPresenter blockWordFlowPresenter = (BlockWordFlowPresenter) aLambdaS524S0200000_52.l1;
        blockWordFlowPresenter.LIZ.LIZ(blockWordFlowPresenter.LJFF.size(), ((BlockWordFlowPresenter) aLambdaS524S0200000_52.l1).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        LiveRoomBanTalkPresenter liveRoomBanTalkPresenter = (LiveRoomBanTalkPresenter) aLambdaS524S0200000_52.l1;
        int i = liveRoomBanTalkPresenter.LJIIJ - 1;
        liveRoomBanTalkPresenter.LJIIJ = i;
        if (i >= 0) {
            liveRoomBanTalkPresenter.LIZ.LIZ(i, liveRoomBanTalkPresenter.LJIIJJI);
        }
        ((Function0) aLambdaS524S0200000_52.l0).invoke();
        ((LiveRoomBanTalkPresenter) aLambdaS524S0200000_52.l1).LJIIIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNode waveNode = ((WaveNode$stateMachine$2) aLambdaS524S0200000_52.l1).LIZ;
        AbstractC753930Tb2 abstractC753930Tb2 = waveNode.LIZJ;
        Intrinsics.checkNotNull(abstractC753930Tb2);
        waveNode.LIZLLL = abstractC753930Tb2.LIZ((AbstractC745160T4t) aLambdaS524S0200000_52.l0, ((WaveNode$stateMachine$2) aLambdaS524S0200000_52.l1).LIZ.new CancelCallback());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        WaveNode waveNode = ((WaveNode$stateMachine$2) aLambdaS524S0200000_52.l1).LIZ;
        waveNode.LIZJ = waveNode.LJI.invoke();
        AbstractC753930Tb2 abstractC753930Tb2 = ((WaveNode$stateMachine$2) aLambdaS524S0200000_52.l1).LIZ.LIZJ;
        Intrinsics.checkNotNull(abstractC753930Tb2);
        abstractC753930Tb2.LIZJ((C0T42) aLambdaS524S0200000_52.l0, ((WaveNode$stateMachine$2) aLambdaS524S0200000_52.l1).LIZ.new StartNodeCallback());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        DefaultTextStickerInputMobListener defaultTextStickerInputMobListener = (DefaultTextStickerInputMobListener) aLambdaS524S0200000_52.l1;
        String str = defaultTextStickerInputMobListener.LIZ;
        String str2 = defaultTextStickerInputMobListener.LIZIZ;
        EventMapBuilder eventMapBuilderLIZ = C0RJL.LIZ(defaultTextStickerInputMobListener.LIZJ, str, str2, defaultTextStickerInputMobListener.LJFF, defaultTextStickerInputMobListener.LIZLLL, defaultTextStickerInputMobListener.LJ);
        eventMapBuilderLIZ.appendParam(" font", ((C1371380lgL) aLambdaS524S0200000_52.l0).LIZIZ);
        eventMapBuilderLIZ.appendParam("is_subtitle", 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        LiveRoomBanTalkPresenter liveRoomBanTalkPresenter = (LiveRoomBanTalkPresenter) aLambdaS524S0200000_52.l1;
        int i = liveRoomBanTalkPresenter.LJIIJ + 1;
        liveRoomBanTalkPresenter.LJIIJ = i;
        int i2 = liveRoomBanTalkPresenter.LJIIJJI;
        if (i <= i2) {
            liveRoomBanTalkPresenter.LIZ.LIZ(i, i2);
        }
        ((Function0) aLambdaS524S0200000_52.l0).invoke();
        ((LiveRoomBanTalkPresenter) aLambdaS524S0200000_52.l1).LJIIIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        LiveRoomBanUserPresenter liveRoomBanUserPresenter = (LiveRoomBanUserPresenter) aLambdaS524S0200000_52.l1;
        int i = liveRoomBanUserPresenter.LJI - 1;
        liveRoomBanUserPresenter.LJI = i;
        if (i >= 0) {
            liveRoomBanUserPresenter.LIZ.LIZ(i, liveRoomBanUserPresenter.LJII);
        }
        ((Function0) aLambdaS524S0200000_52.l0).invoke();
        ((LiveRoomBanUserPresenter) aLambdaS524S0200000_52.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        if (((Number) obj).intValue() == 2 && ((StreamVCHandler) aLambdaS524S0200000_52.l1).LIZ != -1) {
            C1I1E c1i1e = (C1I1E) aLambdaS524S0200000_52.l0;
            if (c1i1e.LJ <= CollectionsKt__CollectionsKt.getLastIndex(c1i1e.LJIIIIZZ)) {
                ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "startStream next");
                ((StreamVCHandler) aLambdaS524S0200000_52.l1).LIZJ((C1I1E) aLambdaS524S0200000_52.l0, true);
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        LiveRoomBanUserPresenter liveRoomBanUserPresenter = (LiveRoomBanUserPresenter) aLambdaS524S0200000_52.l1;
        int i = liveRoomBanUserPresenter.LJI + 1;
        liveRoomBanUserPresenter.LJI = i;
        int i2 = liveRoomBanUserPresenter.LJII;
        if (i <= i2) {
            liveRoomBanUserPresenter.LIZ.LIZ(i, i2);
        }
        ((Function0) aLambdaS524S0200000_52.l0).invoke();
        ((LiveRoomBanUserPresenter) aLambdaS524S0200000_52.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            ((WXMediaMessage) aLambdaS524S0200000_52.l0).thumbData = bArr;
        }
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        ((WechatChannel) aLambdaS524S0200000_52.l1).getClass();
        req.transaction = "weixin";
        req.message = (WXMediaMessage) aLambdaS524S0200000_52.l0;
        req.scene = 0;
        Object value = ((WechatChannel) aLambdaS524S0200000_52.l1).b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IWXAPI) value).sendReq(req);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            ((WXMediaMessage) aLambdaS524S0200000_52.l0).thumbData = bArr;
        }
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = ((WechatMomentChannel) aLambdaS524S0200000_52.l1).key();
        req.message = (WXMediaMessage) aLambdaS524S0200000_52.l0;
        req.scene = 1;
        Object value = ((WechatMomentChannel) aLambdaS524S0200000_52.l1).b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IWXAPI) value).sendReq(req);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2381351I3u c2381351I3u = ((WaveNode) ((ALambdaS132S1200000_52) aLambdaS524S0200000_52.l1).l2).LJ;
        Object obj2 = ((WaveNode) ((ALambdaS132S1200000_52) aLambdaS524S0200000_52.l1).l2).LJFF;
        Throwable th = (Throwable) aLambdaS524S0200000_52.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionName:");
        sb.append(((ALambdaS132S1200000_52) aLambdaS524S0200000_52.l1).s0);
        c2381351I3u.LJ(new WaveException(obj2, th, 777004, StringBuilderCache.release(sb)), new C0T5O(0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        String extra;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20742215zN.LIZ(((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getDetailFeedContext().getActivity(), (Aweme) aLambdaS524S0200000_52.l0, ((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getFeedParam());
        String enterFrom = ((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ((Aweme) aLambdaS524S0200000_52.l0);
        if (nearbyHotRankPoiStructLIZIZ != null) {
            extra = nearbyHotRankPoiStructLIZIZ.getExtra();
        } else {
            extra = null;
        }
        C443301hE.LIZ(enterFrom, "related_location", extra);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        String extra;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20742215zN.LIZ(((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getDetailFeedContext().getActivity(), (Aweme) aLambdaS524S0200000_52.l0, ((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getFeedParam());
        String enterFrom = ((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ((Aweme) aLambdaS524S0200000_52.l0);
        if (nearbyHotRankPoiStructLIZIZ != null) {
            extra = nearbyHotRankPoiStructLIZIZ.getExtra();
        } else {
            extra = null;
        }
        C443301hE.LIZ(enterFrom, "related_location", extra);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        TopViewSlideType topViewSlideType = (TopViewSlideType) obj;
        C1ILF c1ilf = (C1ILF) aLambdaS524S0200000_52.l1;
        Intrinsics.checkNotNull(topViewSlideType);
        c1ilf.LIZLLL = topViewSlideType;
        if (((C1ILF) aLambdaS524S0200000_52.l1).LIZLLL == TopViewSlideType.NO_RESULT) {
            C1ILF c1ilf2 = (C1ILF) aLambdaS524S0200000_52.l1;
            if (c1ilf2.LIZ == null) {
                c1ilf2.LIZ = (Runnable) aLambdaS524S0200000_52.l0;
            }
            c1ilf2.getClass();
            C1BSH c1bsh = C1BSH.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyComplete. doLanding:");
            sb.append(true);
            c1bsh.LIZLLL("ColdLanding", StringBuilderCache.release(sb));
            Runnable runnable = c1ilf2.LIZ;
            if (runnable != null) {
                runnable.run();
            }
            c1ilf2.LIZ = null;
            Disposable disposable = ((C1ILF) aLambdaS524S0200000_52.l1).LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS524S0200000_52.l1;
        C1518850pWC c1518850pWC = (C1518850pWC) aLambdaS524S0200000_52.l0;
        sLAnnieXMonitor.getClass();
        if (!C2377451HvI.LIZ(SLEventType.JSB_PERF, sLAnnieXMonitor.LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportJSBPerf: monitor is disabled. session_id: ");
            sb.append(sLAnnieXMonitor.LIZ.LJ);
            SLAnnieXMonitor.LJIIIIZZ(StringBuilderCache.release(sb));
            return null;
        }
        C2377491HvM c2377491HvM = new C2377491HvM();
        Intrinsics.checkNotNullParameter(c1518850pWC, "<set-?>");
        c2377491HvM.LIZJ = c1518850pWC;
        sLAnnieXMonitor.LIZ(c2377491HvM, new ALambdaS883S0100000_52(c2377491HvM, 46));
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS524S0200000_52.l1;
        C1527810pke c1527810pke = (C1527810pke) aLambdaS524S0200000_52.l0;
        sLAnnieXMonitor.getClass();
        if (!C2377451HvI.LIZ(SLEventType.PV, sLAnnieXMonitor.LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPV: monitor is disabled. session_id: ");
            sb.append(sLAnnieXMonitor.LIZ.LJ);
            SLAnnieXMonitor.LJIIIIZZ(StringBuilderCache.release(sb));
            return null;
        }
        if (sLAnnieXMonitor.LJ) {
            return null;
        }
        C2377611HvY c2377611HvY = new C2377611HvY();
        Intrinsics.checkNotNullParameter(c1527810pke, "<set-?>");
        c2377611HvY.LIZJ = c1527810pke;
        sLAnnieXMonitor.LIZ(c2377611HvY, new ALambdaS883S0100000_52(c2377611HvY, 48));
        sLAnnieXMonitor.LJ = true;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$135(kotlin.jvm.internal.ALambdaS524S0200000_52 r9, java.lang.Object r10) {
        /*
            com.bytedance.ies.nleimage.jni.Layer r10 = (com.bytedance.ies.nleimage.jni.Layer) r10
            java.lang.String r0 = "$this$useSelectedLayer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Object r0 = r9.l1
            com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r0 = (com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView) r0
            com.bytedance.ies.nleimage.jni.NLEImage r3 = r0.b
            if (r3 == 0) goto Lca
            java.lang.Object r0 = r9.l0
            X.1H26 r0 = (X.C1H26) r0
            X.1H28 r6 = r0.LIZ
            if (r6 == 0) goto L5b
            android.view.MotionEvent r0 = r6.LIZ
            float r2 = r0.getX()
            float r0 = r6.LIZIZ
            float r2 = r2 + r0
            android.view.MotionEvent r0 = r6.LIZ
            float r1 = r0.getY()
            float r0 = r6.LIZJ
            float r1 = r1 + r0
            X.1IGH r0 = X.C1IGG.LIZIZ(r3, r2, r1)
            if (r0 == 0) goto Lca
            float r5 = r0.LIZ
            float r4 = r0.LIZIZ
            android.view.MotionEvent r0 = r6.LIZ
            float r1 = r0.getX()
            android.view.MotionEvent r0 = r6.LIZ
            float r0 = r0.getY()
            X.1IGH r0 = X.C1IGG.LIZIZ(r3, r1, r0)
            if (r0 == 0) goto Lca
            float r2 = r0.LIZ
            float r1 = r0.LIZIZ
            float r0 = r10.LJI()
            float r2 = r2 - r5
            float r0 = r0 + r2
            r10.LJIIJJI(r0)
            float r0 = r10.LJII()
            float r1 = r1 - r4
            float r0 = r0 + r1
            r10.LJIIL(r0)
        L5b:
            java.lang.Object r0 = r9.l0
            X.1H26 r0 = (X.C1H26) r0
            java.lang.Float r0 = r0.LIZJ
            if (r0 == 0) goto L9a
            java.lang.Object r1 = r9.l1
            com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r1 = (com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView) r1
            float r8 = r0.floatValue()
            float r0 = r10.LJ()
            r1.getClass()
            float r7 = r8 * r0
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r5 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            r4 = -1065353216(0xffffffffc0800000, float:-4.0)
            r2 = 1082130432(0x40800000, float:4.0)
            r1 = 1036831949(0x3dcccccd, float:0.1)
            if (r0 >= 0) goto Ld2
            float r0 = androidx.core.math.MathUtils.clamp(r7, r4, r5)
        L87:
            r10.LJIIIZ(r0)
            float r0 = r10.LJFF()
            float r8 = r8 * r0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lcd
            float r0 = androidx.core.math.MathUtils.clamp(r8, r4, r5)
        L97:
            r10.LJIIJ(r0)
        L9a:
            java.lang.Object r0 = r9.l0
            X.1H26 r0 = (X.C1H26) r0
            java.lang.Float r0 = r0.LIZIZ
            if (r0 == 0) goto Lb4
            float r0 = r0.floatValue()
            float r2 = r10.LIZLLL()
            float r2 = r2 + r0
            r0 = 360(0x168, float:5.04E-43)
            float r0 = (float) r0
            float r2 = r2 % r0
            long r0 = r10.LIZ
            com.bytedance.ies.nleimage.jni.NLEImageSwigJNI.Layer_setRotate(r0, r10, r2)
        Lb4:
            int r0 = r3.LJIILJJIL(r10)
            r2 = 1
            if (r0 != 0) goto Lca
            int r0 = r3.LJIIL()
            if (r0 != 0) goto Lca
            java.lang.Object r1 = r9.l1
            com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView r1 = (com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView) r1
            X.1Bod r0 = r1.f
            r1.LJFF(r0, r2)
        Lca:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lcd:
            float r0 = androidx.core.math.MathUtils.clamp(r8, r1, r2)
            goto L97
        Ld2:
            float r0 = androidx.core.math.MathUtils.clamp(r7, r1, r2)
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS524S0200000_52.invoke$135(kotlin.jvm.internal.ALambdaS524S0200000_52, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        C0M0O c0m0o;
        PublishSubject<C0UTE> publishSubjectLJJIL;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NearbyUgcDetailBottomPresenter nearbyUgcDetailBottomPresenter = (NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1;
        Aweme aweme = (Aweme) aLambdaS524S0200000_52.l0;
        Context contextP = nearbyUgcDetailBottomPresenter.getFeedContext().getContextP();
        String extra = null;
        if (contextP != null && !NetworkUtils.isNetworkAvailable(contextP)) {
            DmtToast.makeNegativeToast(contextP, "网络异常，请重试", 0).show();
        } else {
            InterfaceC1659530tB6 feedContextNullable = nearbyUgcDetailBottomPresenter.getDetailFeedContext().getFeedContextNullable();
            if ((feedContextNullable instanceof C0M0O) && (c0m0o = (C0M0O) feedContextNullable) != null && (publishSubjectLJJIL = c0m0o.LJJIL()) != null) {
                publishSubjectLJJIL.onNext(new C0UTE(JumpReqType.JUMP_NEXT_HOT, nearbyUgcDetailBottomPresenter, aweme));
            }
        }
        C21622919d2.LIZ(((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getFeedContext().getContextP());
        String enterFrom = ((NearbyUgcDetailBottomPresenter) aLambdaS524S0200000_52.l1).getFeedParam().getEnterFrom();
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ((Aweme) aLambdaS524S0200000_52.l0);
        if (nearbyHotRankPoiStructLIZIZ != null) {
            extra = nearbyHotRankPoiStructLIZIZ.getExtra();
        }
        C443301hE.LIZ(enterFrom, "cityhotspot_change_btn", extra);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        if (!C2377451HvI.LIZIZ()) {
            SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS524S0200000_52.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("collectPerformanceFromLynxSDK: performanceAndE2ESwitch is disabled. session_id:");
            sb.append(((SLAnnieXMonitor) aLambdaS524S0200000_52.l1).LIZ.LJ);
            String strRelease = StringBuilderCache.release(sb);
            sLAnnieXMonitor.getClass();
            SLAnnieXMonitor.LJIIIIZZ(strRelease);
        } else {
            if (!C2377451HvI.LIZ(SLEventType.PERFORMANCE, ((SLAnnieXMonitor) aLambdaS524S0200000_52.l1).LIZLLL)) {
                SLAnnieXMonitor sLAnnieXMonitor2 = (SLAnnieXMonitor) aLambdaS524S0200000_52.l1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("collectPerformanceFromLynxSDK: monitor is disabled. session_id:");
                sb2.append(((SLAnnieXMonitor) aLambdaS524S0200000_52.l1).LIZ.LJ);
                String strRelease2 = StringBuilderCache.release(sb2);
                sLAnnieXMonitor2.getClass();
                SLAnnieXMonitor.LJIIIIZZ(strRelease2);
                return null;
            }
            C1GLY c1gly = ((SLAnnieXMonitor) aLambdaS524S0200000_52.l1).LJIIIIZZ.LIZ;
            if (c1gly.LJ == null) {
                c1gly.LJ = new LinkedHashMap();
            }
            Map<String, Map<String, Object>> map = ((SLAnnieXMonitor) aLambdaS524S0200000_52.l1).LJIIIIZZ.LIZ.LJ;
            Intrinsics.checkNotNull(map);
            Object obj2 = ((Map) aLambdaS524S0200000_52.l0).get("entryType");
            Object obj3 = ((Map) aLambdaS524S0200000_52.l0).get("name");
            if (obj2 != null && obj3 != null && (obj2 instanceof String) && (obj3 instanceof String)) {
                if (C950360ajH.LIZJ(obj2, map)) {
                    Object obj4 = map.get(obj2);
                    Intrinsics.checkNotNull(obj4);
                    C950360ajH.LJ((Map) obj4, obj3, (Map) aLambdaS524S0200000_52.l0);
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(obj3, (Map) aLambdaS524S0200000_52.l0);
                    Intrinsics.checkNotNullParameter(map, "<this>");
                    map.put(obj2, linkedHashMap);
                }
                Object obj5 = ((Map) aLambdaS524S0200000_52.l0).get("identifier");
                if (obj5 != null && (obj5 instanceof String) && Intrinsics.areEqual(obj2, "pipeline") && Intrinsics.areEqual(obj5, "__lynx_timing_actual_fmp")) {
                    C2377481HvL c2377481HvL = new C2377481HvL();
                    c2377481HvL.LIZLLL = Boolean.TRUE;
                    ((SLAnnieXMonitor) aLambdaS524S0200000_52.l1).LJIIJJI(c2377481HvL);
                    return null;
                }
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS524S0200000_52 aLambdaS524S0200000_52, Object obj) {
        ((Boolean) obj).booleanValue();
        SLAnnieXMonitor sLAnnieXMonitor = (SLAnnieXMonitor) aLambdaS524S0200000_52.l1;
        C1518840pWB c1518840pWB = (C1518840pWB) aLambdaS524S0200000_52.l0;
        sLAnnieXMonitor.getClass();
        if (!C2377451HvI.LIZ(SLEventType.JSB_ERROR, sLAnnieXMonitor.LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportJSBError: monitor is disabled. session_id: ");
            sb.append(sLAnnieXMonitor.LIZ.LJ);
            SLAnnieXMonitor.LJIIIIZZ(StringBuilderCache.release(sb));
            return null;
        }
        C2377401HvD c2377401HvD = C2377411HvE.LIZ;
        String str = c1518840pWB.LIZ;
        Intrinsics.checkNotNull(str);
        C2377351Hv8 c2377351Hv8LIZ = c2377401HvD.LIZ(str, "jsb_error_error_message");
        if (c2377351Hv8LIZ.LIZIZ() != null) {
            Object objLIZIZ = c2377351Hv8LIZ.LIZIZ();
            Intrinsics.checkNotNull(objLIZIZ);
            String str2 = (String) objLIZIZ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1518840pWB.LIZ = str2;
        }
        String str3 = c1518840pWB.LJ;
        if (str3 != null) {
            Intrinsics.checkNotNull(str3);
            C2377351Hv8 c2377351Hv8LIZ2 = c2377401HvD.LIZ(str3, "jsb_error_jsb_params");
            if (c2377351Hv8LIZ2.LIZIZ() != null) {
                Object objLIZIZ2 = c2377351Hv8LIZ2.LIZIZ();
                Intrinsics.checkNotNull(objLIZIZ2);
                c1518840pWB.LJ = (String) objLIZIZ2;
            } else {
                c1518840pWB.LJ = "{\"status\":\"params length exceeds 1000\"}";
            }
        }
        C2377461HvJ c2377461HvJ = new C2377461HvJ();
        c2377461HvJ.LIZJ = c1518840pWB;
        sLAnnieXMonitor.LIZ(c2377461HvJ, new ALambdaS577S0200000_52(c2377461HvJ, sLAnnieXMonitor, 5));
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS524S0200000_52(GoodsShareCardHandler goodsShareCardHandler, GoodsShareCardHandler goodsShareCardHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = goodsShareCardHandler;
        this.l0 = goodsShareCardHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(NLEImagePreviewView nLEImagePreviewView, C1H26 c1h26, int i) {
        super(1);
        this.$t = i;
        this.l1 = nLEImagePreviewView;
        this.l0 = c1h26;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(StreamVCHandler streamVCHandler, C1I1E c1i1e, int i) {
        super(1);
        this.$t = i;
        this.l1 = streamVCHandler;
        this.l0 = c1i1e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS524S0200000_52(LiveRoomBanUserPresenter liveRoomBanUserPresenter, LiveRoomBanUserPresenter liveRoomBanUserPresenter2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = liveRoomBanUserPresenter;
        this.l0 = liveRoomBanUserPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(WaveNode$stateMachine$2 waveNode$stateMachine$2, AbstractC745160T4t abstractC745160T4t, int i) {
        super(1);
        this.$t = i;
        this.l1 = waveNode$stateMachine$2;
        this.l0 = abstractC745160T4t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(BlockWordFlowPresenter blockWordFlowPresenter, C958790aws c958790aws, int i) {
        super(1);
        this.$t = i;
        this.l1 = blockWordFlowPresenter;
        this.l0 = c958790aws;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(NearbyUgcDetailBottomPresenter nearbyUgcDetailBottomPresenter, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyUgcDetailBottomPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS524S0200000_52(SLAnnieXMonitor sLAnnieXMonitor, C1518840pWB c1518840pWB, int i) {
        super(1);
        this.$t = i;
        this.l1 = sLAnnieXMonitor;
        this.l0 = c1518840pWB;
    }
}
