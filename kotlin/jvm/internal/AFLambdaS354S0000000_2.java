package kotlin.jvm.internal;

import X.AbstractC1467205hz;
import X.AbstractC1467305i0;
import X.C04SF;
import X.C04SI;
import X.C04YG;
import X.C058E;
import X.C05B9;
import X.C05PK;
import X.C1240950iHy;
import X.C1363505Fe;
import X.C1456505gG;
import X.C1480405k7;
import X.C1621630sBy;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C2359291HGy;
import X.C260130A1g;
import X.C274780Aj3;
import X.C289910BHu;
import X.C817760Vvn;
import X.C936910aNa;
import X.C937270aOA;
import X.C941030aUE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702506eq;
import X.InterfaceC1826600xWZ;
import X.InterfaceC912590ZkM;
import Y.ACListenerS40S0100000_2;
import Y.AComparatorS56S0000000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.ScreenChatSettingGetResponse;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.VideoTalkRoomApplyCancelDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.enterroom.IUpdateLastEnterRoomTimeTask;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.TagDesc;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCollectListLargeModeExp;
import com.ss.android.ugc.aweme.commercialize.model.SearchCommerceInfoStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ADemoStubState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.OneSeeReadStateState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.bullet.BlockStatusState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply.CommentContentState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.B2cQuickReplyState;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public class AFLambdaS354S0000000_2 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(188);
    public final int $t;

    public static AFLambdaS354S0000000_2 get$arr$(int i) {
        AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = (AFLambdaS354S0000000_2) arr$.get(i);
        if (aFLambdaS354S0000000_2 != null) {
            return aFLambdaS354S0000000_2;
        }
        arr$.compareAndSet(i, null, new AFLambdaS354S0000000_2(i));
        return (AFLambdaS354S0000000_2) arr$.get(i);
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS354S0000000_2(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$162(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Number) obj).longValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        boolean z;
        if (((WeakReference) obj).get() == null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(IsNotNullOrEmptyKt.isNotNullOrEmpty(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1467205hz(context) { // from class: X.05hv
            @Override // X.AbstractC1467205hz
            public float getDefaultFontSize() {
                return 13.0f;
            }

            @Override // X.AbstractC1467205hz
            public String getDefaultTextColorArgb() {
                return "#99161823";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1467205hz, com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.v.NearbyC2FeedFooterTagTextView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_view_NearbyC2FeedFooterTagTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.d("RoomChoosePVCountDialog", "has uploaded option successfully");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        SearchCommerceInfoStruct it = (SearchCommerceInfoStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        SearchCommerceInfoStruct it = (SearchCommerceInfoStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Void it = (Void) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.e("RoomChoosePVCountDialog", "fail to upload option", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText("已加入离线缓存列表");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082b96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C058E it = (C058E) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C058E it = (C058E) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ADemoStubState setState = (ADemoStubState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ADemoStubState(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        MsgSelectBoxState setState = (MsgSelectBoxState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new MsgSelectBoxState(false, 0, false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        CommentContentState setState = (CommentContentState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new CommentContentState(null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ProfileServiceImpl.LIZ().refreshUserProfile(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        DialogFragment dialog = (DialogFragment) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ViewGroup.MarginLayoutParams configMarginLayoutParams = (ViewGroup.MarginLayoutParams) obj;
        Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
        configMarginLayoutParams.topMargin = StatusBarUtil.getStatusBarHeight();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        final FrameLayout it = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new InterfaceC1826600xWZ(it) { // from class: X.05VK
            public final FrameLayout LIZ;
            public final View LIZIZ;
            public final View LIZJ;
            public final View LIZLLL;
            public final View LJ;

            @Override // X.InterfaceC1826600xWZ
            public final void LIZIZ(Function0<Unit> onEmptyRetry) {
                Intrinsics.checkNotNullParameter(onEmptyRetry, "onEmptyRetry");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, new ACListenerS40S0100000_2(onEmptyRetry, 4631));
            }

            @Override // X.InterfaceC1826600xWZ
            public final void LIZ(boolean z) {
                int i;
                int i2;
                int childCount = this.LIZ.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, i3);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == this.LIZLLL) {
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i2);
                    } else {
                        if (!z) {
                            i = 0;
                        } else {
                            i = 4;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(it, "container");
                this.LIZ = it;
                FrameLayout frameLayout = new FrameLayout(it.getContext());
                Context context = it.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                StyleTextView styleTextView = new StyleTextView(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.gravity = 49;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView, layoutParams);
                styleTextView.setGravity(17);
                styleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(it.getContext().getResources(), R.color.__res_0x7f061bec));
                styleTextView.setTextSize(14.0f);
                styleTextView.setLineSpacing(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1.0f);
                styleTextView.setText("网络错误，请点击重试");
                frameLayout.addView(styleTextView);
                Context context2 = it.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                StyleTextView styleTextView2 = new StyleTextView(context2);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 233.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.gravity = 49;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView2, layoutParams2);
                styleTextView2.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 311.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                styleTextView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                styleTextView2.setMaxLines(1);
                styleTextView2.setEllipsize(TextUtils.TruncateAt.END);
                styleTextView2.setGravity(17);
                styleTextView2.setTextColor(-1);
                styleTextView2.setTextSize(15.0f);
                styleTextView2.setLineSpacing(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 1.0f);
                styleTextView2.setText("重试");
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1089071069);
                gradientDrawable.setColor(654311423);
                styleTextView2.setBackground(gradientDrawable);
                frameLayout.addView(styleTextView2);
                it.addView(frameLayout, -1, -1);
                Triple triple = new Triple(frameLayout, styleTextView, styleTextView2);
                this.LIZIZ = (View) triple.getThird();
                this.LIZJ = (View) triple.getSecond();
                this.LIZLLL = (View) triple.getFirst();
                this.LJ = (View) triple.getFirst();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity it = (Activity) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.isMultiSync());
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.i(" LiveAnchorTeleprompter", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = it.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(IsNotNullOrEmptyKt.isNotNullOrEmpty(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.i("OpusMvModel", "playMv error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.e("ttlive_link", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(IsNotNullOrEmptyKt.isNotNullOrEmpty(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11abe1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.d("RelateLiveInsertPresenter_", String.valueOf((Throwable) obj));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Room) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.e("LandscapeRefreshTetris", ((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C941030aUE it = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (Room) it.data;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C937270aOA.LIZ("VerifyDialog", ((Throwable) obj).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f11b35d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C1363505Fe it = (C1363505Fe) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C1363505Fe it = (C1363505Fe) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ExceptionUtils.handleException(C1621630sBy.LJI(), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(((Throwable) obj).getMessage());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.i("", "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.e("AudioLiveService", "notification check error", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1467205hz(context) { // from class: X.05ht
            @Override // X.AbstractC1467205hz
            public float getDefaultFontSize() {
                return 12.0f;
            }

            @Override // X.AbstractC1467205hz
            public String getDefaultTextColorArgb() {
                return "#99161823";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1467205hz, com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.tag12.LifeMallTopToolsBubbleTextTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_tagview_LifeMallTopToolsBubbleTextTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1467305i0(context) { // from class: X.05QR
            @Override // X.AbstractC1467305i0
            public float getDefaultFontSize() {
                return 12.0f;
            }

            @Override // X.AbstractC1467305i0
            public String getDefaultTextColorArgb() {
                return "#99161823";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1467305i0, com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.com.bub.tag12.LifeMallTopToolsBubbleCountDownTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_common_bubble_tagview_LifeMallTopToolsBubbleCountDownTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc item = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        String text = item.getText();
        if (text == null) {
            return "";
        }
        return text;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1467205hz(context) { // from class: X.05hy
            @Override // X.AbstractC1467205hz
            public float getDefaultFontSize() {
                return 12.0f;
            }

            @Override // X.AbstractC1467205hz
            public String getDefaultTextColorArgb() {
                return "#99161823";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.AbstractC1467205hz, X.InterfaceC1467805i5
            public final void LJIJI(TagDesc data) {
                Intrinsics.checkNotNullParameter(data, "data");
                super.LJIJI(data);
                if (GrouponCollectListLargeModeExp.LIZ()) {
                    Integer numValueOf = Integer.valueOf(data.getFontSize());
                    int iIntValue = numValueOf.intValue();
                    Number numberValueOf = numValueOf;
                    if (iIntValue <= 0) {
                        numberValueOf = Float.valueOf(getDefaultFontSize());
                    }
                    C1111104Gc.LIZJ(this, numberValueOf.floatValue());
                }
            }

            @Override // X.AbstractC1467205hz, com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.top3.pa.tag12.LifeMallTopToolsPanelTextTagView", "com_bytedance_locallife_aweme_groupon_bizmodule_toptools_panel_tagview_LifeMallTopToolsPanelTextTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc data = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(Intrinsics.areEqual("text", data.getType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc data = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(Intrinsics.areEqual("image", data.getType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11891f).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112dd8);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        DmtToast.makeNeutralToast(applicationContext, strLJFF, 0).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        MsgSelectBoxState setState = (MsgSelectBoxState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(!setState.isSelected(), setState.topMargin, setState.show, setState.onSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        OneSeeReadStateState setState = (OneSeeReadStateState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.textEnd, setState.textPre, setState.readCount, setState.isGroupChat, setState.clickListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        BlockStatusState setState = (BlockStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new BlockStatusState(null, null, null, false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        BlockStatusState setState = (BlockStatusState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new BlockStatusState(null, null, null, false, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        B2cQuickReplyState setState = (B2cQuickReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, setState.data, setState.callback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cb5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cb8, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Boolean bool;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_SETTING;
        C260130A1g data = ((ScreenChatSettingGetResponse) ((C941030aUE) obj).data).getData();
        if (data == null || (bool = data.b) == null) {
            bool = Boolean.TRUE;
        }
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cb9, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        return (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cc9, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        return (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ceb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
        return (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup parent = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1cb1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
        return (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        View.inflate(customTail.getContext(), R.layout.__res_0x7f0d2308, customTail);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(15.0f);
        textView.setMaxLines(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            DuxToast.showText(currentActivity, "网络错误，请重试");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            DuxToast.showText(currentActivity, "删除失败，请重试");
        }
        CrashlyticsWrapper.logException(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/data/upload/ error: ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.d("OpenPlatformPerfReporter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.getLayoutParams().height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.getLayoutParams().height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.getLayoutParams().height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", "cancel");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("关闭所有词条，");
        sb.append(((C941030aUE) obj).statusCode);
        ALogger.i(" LiveAnchorTeleprompter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        UCTable it = (UCTable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isMultiSync());
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ((Boolean) obj).booleanValue();
        EventBusWrapper.post(new C1456505gG(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(0, textView.getTextSize() * 0.9f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(0, textView.getTextSize() * 0.9f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        VideoTalkRoomApplyCancelDialog.Companion.getClass();
        ALogger.e(VideoTalkRoomApplyCancelDialog.TAG, "LinkAudienceApi#getUserWaitingRankPosition()失败", e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            ToastUtil.centerToast(th.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncSecondLevelTabList ;; isSuccess == ");
        sb.append(zBooleanValue);
        ALogger.i("SoloKtvHomeFragment", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        RoomCart roomCart;
        Room room = (Room) obj;
        boolean z = false;
        if (room != null && (roomCart = room.roomCart) != null && roomCart.showCart == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Disposable disposable;
        InterfaceC1702506eq it = (InterfaceC1702506eq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pair = (Pair) it.getValue();
        if (pair != null && (disposable = (Disposable) pair.getSecond()) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Reference reference;
        InterfaceC1162304Zu it = (InterfaceC1162304Zu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Pair pair = (Pair) it.getValue();
        if (pair != null && (reference = (Reference) pair.getSecond()) != null) {
            reference.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Disposable disposable;
        InterfaceC1702506eq it = (InterfaceC1702506eq) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IUpdateLastEnterRoomTimeTask iUpdateLastEnterRoomTimeTask = (IUpdateLastEnterRoomTimeTask) it.getValue();
        if (iUpdateLastEnterRoomTimeTask != null && (disposable = iUpdateLastEnterRoomTimeTask.getDisposable()) != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C04SI.LIZ(false, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("querySubscribeStatus fail: ");
        sb.append((Throwable) obj);
        ALogger.e("AppointmentAudienceWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ALogger.e("VipLiveEndService", ((Throwable) obj).getMessage());
        ToastUtil.centerToast(R.string.__res_0x7f11b270);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(System.currentTimeMillis()), "last_enter_room_time");
        sharedPrefHelperLIZIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        IGameCpLiveService gameCpLiveService;
        Boolean bool = (Boolean) obj;
        IMiddlewareHostGameCP iMiddlewareHostGameCP = (IMiddlewareHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iMiddlewareHostGameCP != null && (gameCpLiveService = iMiddlewareHostGameCP.getGameCpLiveService()) != null) {
            Intrinsics.checkNotNull(bool);
            gameCpLiveService.isCleanModeChange(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Room it = (Room) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RoomCart roomCart = it.roomCart;
        boolean z = false;
        if (roomCart != null && roomCart.showCart == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        boolean z;
        VideoTalkRoomEvent it = (VideoTalkRoomEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.what == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        ALogger.e("PlayListContainerView", "LinkAudienceApi#getUserWaitingRankPosition()失败", e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DialogFragment dialogFragment = (DialogFragment) it.get();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        WeakReference it = (WeakReference) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DialogFragment dialogFragment = (DialogFragment) it.get();
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc data = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(Intrinsics.areEqual("text", data.getType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc data = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(Intrinsics.areEqual("count_down", data.getType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc data = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(Intrinsics.areEqual("image", data.getType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        TagDesc data = (TagDesc) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        return Boolean.valueOf(Intrinsics.areEqual("text", data.getType()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ImageView setLeftIconAttrs = (ImageView) obj;
        Intrinsics.checkNotNullParameter(setLeftIconAttrs, "$this$setLeftIconAttrs");
        ViewGroup.LayoutParams layoutParams = setLeftIconAttrs.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = UnitUtils.dp2px(20);
        marginLayoutParams.bottomMargin = UnitUtils.dp2px(11);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(setLeftIconAttrs, marginLayoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            boolean zBooleanValue = bool.booleanValue();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (zBooleanValue) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_slient_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendVideoMuteMob", "(Z)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C05B9 it = (C05B9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(it.LIZ);
        sb.append(": ");
        sb.append(it.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d330c, it, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new JediSimpleViewHolder<C05PK>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.05PB
            public final View a;

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(C05PK c05pk) {
                C05PK item = c05pk;
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.LIZIZ instanceof Integer) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.oyw);
                    int iIntValue = ((Number) item.LIZIZ).intValue();
                    if (iIntValue != 0) {
                        if (iIntValue == 1) {
                            textView.setText(this.a.getContext().getString(R.string.__res_0x7f117767));
                            return;
                        }
                        return;
                    }
                    textView.setText(this.a.getContext().getString(R.string.__res_0x7f116207));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) throws Throwable {
        ViewGroup it = (ViewGroup) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(it.getContext()), R.layout.__res_0x7f0d330b, it, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new JediSimpleViewHolder<C05PK>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.05P8
            public final View a;
            public final DmtStatusView b;
            public final ImageView c;

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
            public final void onBind(C05PK c05pk) {
                C05PK item = c05pk;
                Intrinsics.checkNotNullParameter(item, "item");
                Object obj2 = item.LIZIZ;
                if (obj2 instanceof C05PA) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, null);
                    int i = ((C05PA) obj2).LIZ;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                this.b.showEmpty();
                                this.c.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        this.b.showError();
                        this.c.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(obj2, 2031));
                        return;
                    }
                    this.b.showLoading();
                    this.c.setVisibility(8);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tum);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.b = dmtStatusView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tul);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewInflate = LayoutInflater.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()).inflate(R.layout.view_default_empty_list, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getString(R.string.__res_0x7f1161c1));
                textView.setTextSize(13.0f);
                textView.setGravity(17);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getResources(), R.color.__res_0x7f060198));
                View viewInflate2 = LayoutInflater.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()).inflate(R.layout.__res_0x7f0d4472, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView2 = (TextView) viewInflate2;
                textView2.setText(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getString(R.string.__res_0x7f1161b5));
                textView.setTextSize(13.0f);
                textView2.setGravity(17);
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext());
                builderCreateDefaultBuilder.setEmptyView(textView);
                builderCreateDefaultBuilder.setErrorView(textView2);
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String str = ((BaseResponse) obj).status_msg;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            DuxToast.showText(C1740710vI2.LIZJ(), str);
        } else {
            DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f114b19);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException apiServerException;
        String errorMsg;
        Throwable th = (Throwable) obj;
        if ((th instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) && (errorMsg = (apiServerException = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) th).getErrorMsg()) != null && !StringsKt__StringsKt.isBlank(errorMsg)) {
            DuxToast.showText(C1740710vI2.LIZJ(), apiServerException.getErrorMsg());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update error: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.e("ToolbarPoiBehaviorUtil", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && (baseResponse == null || baseResponse.error_code != 0)) {
            C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null && (baseResponse == null || baseResponse.error_code != 0)) {
            C1745020vOz.LJIIIIZZ(activityLJ, "修改失败", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice/detail fetch fail, some exception happen ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        delegate.getClass();
        IMLog2Delegate.LIZ(strRelease, null);
        CrashlyticsWrapper.logException(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        C05B9 it = (C05B9) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(it.LIZ);
        sb.append(": ");
        sb.append(it.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ToastUtil.centerToast(R.string.__res_0x7f119e7e);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chooseMv failed ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("OpusMvModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        if (currentUser instanceof User) {
            RxBus.LIZJ().LIZ(new UserProfileEvent(currentUser));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.AFLambdaS354S0000000_2 r0, java.lang.Object r1) {
        /*
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r0 = r1 instanceof com.bytedance.android.live.base.exception.ApiServerException
            if (r0 == 0) goto L1c
            com.bytedance.android.live.base.exception.ApiServerException r1 = (com.bytedance.android.live.base.exception.ApiServerException) r1
            java.lang.String r0 = r1.getPrompt()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1c
            java.lang.String r0 = r1.getPrompt()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L19:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1c:
            java.lang.String r0 = "服务异常，请稍后重试"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS354S0000000_2.invoke$33(kotlin.jvm.internal.AFLambdaS354S0000000_2, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                    ToastUtil.centerToast(apiServerException.getPrompt());
                }
            }
            ToastUtil.centerToast(R.string.__res_0x7f11af37);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share failed, error: ");
            sb.append(th.getMessage());
            ALogger.e("ShareFansWidget", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dislike失败");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.e("LiveDrawerParentAction", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String prompt;
        ApiServerException apiServerException;
        String prompt2;
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        Intrinsics.checkNotNullParameter(th, "<this>");
        if ((th instanceof CustomApiServerException) && (prompt2 = (apiServerException = (ApiServerException) th).getPrompt()) != null && (!StringsKt__StringsKt.isBlank(prompt2))) {
            prompt = apiServerException.getPrompt();
        } else {
            prompt = null;
        }
        ToastUtil.centerToast(prompt);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && prompt.length() != 0) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11b35d);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("req for thumb up error = ");
        sb.append(((Throwable) obj).getMessage());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("VSMsgBoard", msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestProcessor request error: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("LiteInteractionHelper", msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeDress fail,");
        sb.append(error.getMessage());
        ALogger.e("KtvDressViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPageHonorTagList fail,");
        sb.append(it.getMessage());
        ALogger.e("KtvDressViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPageMidiSkinList fail,");
        sb.append(error.getMessage());
        ALogger.e("KtvDressViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wearMidiSkin fail,");
        sb.append(error.getMessage());
        ALogger.e("KtvDressViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) it).getPrompt());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close guest camera failed ");
        sb.append(it);
        ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) it).getPrompt());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open guest camera failed ");
        sb.append(it);
        ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRealtimeChorusGuestStatus exception: ");
        sb.append(th.getMessage());
        ALogger.i("RealTimeChorusViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        ALogger.i("AudioLiveService", "notification closed, post to release av capture");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) roomContextLIZLLL.p1.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[48])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        InterfaceC912590ZkM featureManager;
        C04SF.LIZ(false);
        Disposable disposable = C04SF.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("player_stall_duration", 0, FeatureType.MONITOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        InterfaceC912590ZkM featureManager;
        Long lValueOf;
        Long l = (Long) obj;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            if (l != null) {
                lValueOf = Long.valueOf(l.longValue() + 1);
            } else {
                lValueOf = null;
            }
            featureManager.LJIILL("player_stall_duration", lValueOf, FeatureType.MONITOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        boolean z;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(LivePluginProperties.VS_SHOW_GESTURE_GUIDE.LIZ(), Boolean.TRUE) && !it.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        ImageView imageView = (ImageView) obj;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageResource(R.drawable.__res_0x7f082ae9);
        imageView.getDrawable().setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.__res_0x7f060156));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue && OfflineActiveDownloadManager.LJIIJJI == 1 && !OfflineActiveDownloadManager.LJIIL) {
            C1240950iHy.LIZIZ.debug("OfflineDownloadManager", "下载中心：app流量下进入后台");
            Task.callInBackground(new Callable() { // from class: X.05ox
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                    OfflineActiveDownloadManager.LJIJJLI(8);
                    EventBusWrapper.post(new C1510205ov(1));
                    return Unit.INSTANCE;
                }
            });
            OfflineActiveDownloadManager.LJIIL = true;
        } else if (OfflineActiveDownloadManager.LJIIL) {
            if (!zBooleanValue) {
                if (OfflineActiveDownloadManager.LJIIJJI == 1) {
                    C1240950iHy.LIZIZ.debug("OfflineDownloadManager", "下载中心：app有网下退出后台");
                    Task.callInBackground(new Callable() { // from class: X.05ou
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                            OfflineActiveDownloadManager.LJIIJ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 2, 4, 7}));
                            EventBusWrapper.post(new C1510205ov(1));
                            return Unit.INSTANCE;
                        }
                    });
                }
                OfflineActiveDownloadManager.LJIIL = false;
            }
        } else if (!zBooleanValue) {
            OfflineActiveDownloadManager.LJIIL = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            for (C1480405k7 c1480405k7 : (Iterable) ((Map.Entry) it.next()).getValue()) {
                IMModuleTag iMModuleTag = IMModuleTag.CLEAR_CHAT_STORAGE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("it.path ");
                sb.append(c1480405k7.LIZ.getAbsoluteFile());
                sb.append(" it.size ");
                sb.append(c1480405k7.LIZIZ);
                sb.append(" delete");
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c1480405k7.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() == 4014051) {
                ToastUtil.centerToast("数据异常，未产生报告");
            } else {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        } else {
            ToastUtil.centerToast("请求失败，可尝试在开发者平台停止");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/task/finish/ error: ");
        sb.append(th.getMessage());
        ALogger.d("OpenPlatformPerfReporter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            ((ApiException) th).getErrorCode();
        }
        HashMap map = new HashMap();
        map.put("error", String.valueOf(th));
        map.put("type", "sms");
        C936910aNa.LJII("ttlive_service_ds_limit", 1, map);
        C2359291HGy.LIZLLL().sendLog("livesdk_sms_verification_popup_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verification_result", "failed")), C274780Aj3.class, Room.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS354S0000000_2 aFLambdaS354S0000000_2, Object obj) {
        LiveCoreSDKData.Quality quality;
        Set set = (Set) obj;
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        Intrinsics.checkNotNull(set);
        audienceVideoResolutionManager.getClass();
        Iterator<LiveCoreSDKData.Quality> it = AudienceVideoResolutionManager.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            LiveCoreSDKData.Quality next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (set.contains(next.sdkKey)) {
                it.remove();
            }
        }
        if (AudienceVideoResolutionManager.LJ) {
            ArrayList<LiveCoreSDKData.Quality> arrayList = AudienceVideoResolutionManager.LIZJ;
            if (!CollectionsKt___CollectionsKt.contains(arrayList, AudienceVideoResolutionManager.LIZLLL) && (quality = (LiveCoreSDKData.Quality) CollectionsKt___CollectionsKt.lastOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS56S0000000_2(3)))) != null) {
                AudienceVideoResolutionManager.LIZLLL = quality;
            }
        }
        AudienceVideoResolutionManager.LJJII.invoke();
        AudienceVideoResolutionManager.LJJIII.invoke();
        return Unit.INSTANCE;
    }
}
