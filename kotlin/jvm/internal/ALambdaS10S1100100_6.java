package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.AbstractC311190C1q;
import X.C0AZ5;
import X.C0BBN;
import X.C0BBP;
import X.C0BBQ;
import X.C0BBR;
import X.C0BYX;
import X.C0C2K;
import X.C0C2L;
import X.C0C9D;
import X.C0C9I;
import X.C0CAA;
import X.C0CB7;
import X.C0CF5;
import X.C0CGE;
import X.C0CKL;
import X.C0CKM;
import X.C0CKR;
import X.C0CMN;
import X.C12M5;
import X.C1428350nAE;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2520809nX;
import X.C274780Aj3;
import X.C309430Bxq;
import X.C316620CMn;
import X.C945080aal;
import X.InterfaceC299660Bi5;
import X.InterfaceC313220C9l;
import X.InterfaceC313470CAk;
import X.InterfaceC316060CKj;
import Y.AConsumerS94S0100000_6;
import android.os.SystemClock;
import android.util.Pair;
import android.widget.EditText;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.InputPositionNameDialog;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.manager.MultiLinkGuestManager;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter;
import com.bytedance.android.live.liveinteract.videotalk.presenter.VideoRoomPreApplyPresenter;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager;
import com.bytedance.android.live.search.impl.search.LiveSearchPresenter;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.LeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.android.livesdk.live.feedpersonalized.DrawRoomPersonalizedContext;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.live.listprovider.FeedCacheListProvider;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.feed.ILoadMore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS10S1100100_6 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(long j, InterfaceC299660Bi5 interfaceC299660Bi5, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = interfaceC299660Bi5;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(long j, LiveSearchPresenter liveSearchPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = liveSearchPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(long j, DrawRoomListProvider drawRoomListProvider, String str, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = drawRoomListProvider;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(long j, String str, VoiceChatMuteManager voiceChatMuteManager, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = voiceChatMuteManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(long j, String str, PkGuestLinkManager pkGuestLinkManager, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.s0 = str;
        this.l1 = pkGuestLinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(AbstractC311190C1q abstractC311190C1q, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC311190C1q;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(C0CGE c0cge, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0cge;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(InputPositionNameDialog inputPositionNameDialog, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = inputPositionNameDialog;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(MultiLinkGuestManager multiLinkGuestManager, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiLinkGuestManager;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(AdminLinkManager adminLinkManager, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = adminLinkManager;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(CheckLinkIdUtils checkLinkIdUtils, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = checkLinkIdUtils;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(AudioManagerPresenter audioManagerPresenter, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = audioManagerPresenter;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(VideoRoomPreApplyPresenter videoRoomPreApplyPresenter, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoRoomPreApplyPresenter;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(PkGuestLinkManager pkGuestLinkManager, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = pkGuestLinkManager;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(PkGuestLinkManager pkGuestLinkManager, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = pkGuestLinkManager;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, AbstractC311190C1q abstractC311190C1q, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = abstractC311190C1q;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, Ref.IntRef intRef, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = intRef;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(Ref.IntRef intRef, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.s0 = str;
        this.j2 = j;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        ((C0CGE) aLambdaS10S1100100_6.l1).onSuccess();
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        C0BYX c0byx = (C0BYX) ((VideoRoomPreApplyPresenter) aLambdaS10S1100100_6.l1).LIZIZ;
        if (c0byx != null) {
            c0byx.FV(aLambdaS10S1100100_6.s0);
        }
        C0CKR.LJIJ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        ((C0CGE) aLambdaS10S1100100_6.l1).onSuccess();
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long position = ((InputPositionNameDialog) aLambdaS10S1100100_6.l1).getPosition();
        String str = aLambdaS10S1100100_6.s0;
        long j = aLambdaS10S1100100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLL(position, j, str, th);
        ExceptionUtils.handleException(((InputPositionNameDialog) aLambdaS10S1100100_6.l1).getContext(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(prompt)) {
            ToastUtil.centerToast(apiServerException.getPrompt());
        }
        C0BYX c0byx = (C0BYX) ((VideoRoomPreApplyPresenter) aLambdaS10S1100100_6.l1).LIZIZ;
        if (c0byx != null) {
            c0byx.EV();
        }
        C0CKR.LJIJI(aLambdaS10S1100100_6.s0, th, System.currentTimeMillis() - aLambdaS10S1100100_6.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, C309430Bxq.LJJJJZI(), th);
        C0CB7.LJLL(C309430Bxq.LJJJJZI(), aLambdaS10S1100100_6.s0, th);
        ((VoiceChatMuteManager) aLambdaS10S1100100_6.l1).g = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        C12M5<? extends C2520809nX> c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishChannel success duration: ");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2);
        sb.append(", logId: ");
        sb.append(c12m5.logId);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        InterfaceC299660Bi5 interfaceC299660Bi5 = (InterfaceC299660Bi5) aLambdaS10S1100100_6.l1;
        if (interfaceC299660Bi5 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2;
            String str = aLambdaS10S1100100_6.s0;
            Intrinsics.checkNotNull(c12m5);
            interfaceC299660Bi5.LJII(jElapsedRealtime, str, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        C12M5<? extends ILeaveChannelResponse> c12m5 = (C12M5) obj;
        LinkMonitor.LIZ("LinkApiM", "leaveChannel success", null, null, null, false, 124);
        InteractLinkFullLinkMonitor.LJIL(SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, c12m5.logId);
        InterfaceC316060CKj interfaceC316060CKj = (InterfaceC316060CKj) aLambdaS10S1100100_6.l1;
        if (interfaceC316060CKj != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2;
            Intrinsics.checkNotNull(c12m5);
            interfaceC316060CKj.e5(jElapsedRealtime, c12m5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel failed ");
        sb.append(th);
        LinkMonitor.LIZ("LinkApiM", StringBuilderCache.release(sb), null, null, null, false, 124);
        InteractLinkFullLinkMonitor.LJIJJLI(SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        InterfaceC316060CKj interfaceC316060CKj = (InterfaceC316060CKj) aLambdaS10S1100100_6.l1;
        if (interfaceC316060CKj != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2;
            Intrinsics.checkNotNull(th);
            interfaceC316060CKj.C2(jElapsedRealtime, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        LinkMonitor.LIZ("LinkApiM", "notifyJoinRtc success", null, null, null, false, 124);
        C0CF5 c0cf5 = (C0CF5) aLambdaS10S1100100_6.l1;
        if (c0cf5 != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2;
            Intrinsics.checkNotNull(abstractC19783912Ly);
            c0cf5.LIZIZ(jElapsedRealtime, abstractC19783912Ly);
        }
        String str = aLambdaS10S1100100_6.s0;
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("token", str);
        C0CB7.LJLJJL("notify_join_rtc_success", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((C0CGE) aLambdaS10S1100100_6.l1).onFailure();
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        Intrinsics.checkNotNull(th);
        String strLIZIZ = C1428350nAE.LIZIZ(th);
        if (strLIZIZ != null && strLIZIZ.length() > 0) {
            ToastUtil.centerToast(strLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((PkGuestLinkManager) aLambdaS10S1100100_6.l1).h = false;
        C316620CMn.LJJII(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS10S1100100_6.l1).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJLIIL(aLambdaS10S1100100_6.s0, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        Throwable th = (Throwable) obj;
        C316620CMn.LJJII(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS10S1100100_6.l1).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJLJI(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        String toUserId = aLambdaS10S1100100_6.s0;
        int i = ((Ref.IntRef) aLambdaS10S1100100_6.l1).element;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        String logId = ((C12M5) obj).logId;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "target_link_type", i);
        toUserId.toString();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
        BaseMonitor.LJIILJJIL(jSONObject, "api_log_id", logId);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_update_link_type_apply", "", jSONObject, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((C0CGE) aLambdaS10S1100100_6.l1).onFailure();
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        Intrinsics.checkNotNull(th);
        String strLIZIZ = C1428350nAE.LIZIZ(th);
        if (strLIZIZ != null && strLIZIZ.length() > 0) {
            ToastUtil.centerToast(strLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, c12m5.logId);
        IRoom iRoom = ((LinkmicOnlineFloatWindowManager) aLambdaS10S1100100_6.l1).f5866m;
        if (iRoom != null && !iRoom.isLiveTypeAudio() && C309430Bxq.LJIJJLI()) {
            ((LinkmicOnlineFloatWindowManager) aLambdaS10S1100100_6.l1).f5867t.LJJIJIIJIL = (ILeaveChannelResponse) c12m5.LIZJ;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((MultiLinkGuestManager) aLambdaS10S1100100_6.l1).d = false;
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        C0CB7.LJ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        List<InterfaceC313220C9l> list = ((MultiLinkGuestManager) aLambdaS10S1100100_6.l1).o;
        String str = aLambdaS10S1100100_6.s0;
        Iterator<InterfaceC313220C9l> it = list.iterator();
        while (it.hasNext()) {
            it.next().LJLIIL(str, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        LinkSecurityManager.LIZIZ(aLambdaS10S1100100_6.s0, ((UpdateLinkTypeApplyResponse) c12m5.LIZJ).ackMessage, LinkSecurityManager.AckFromSource.TALK_ROOM_CAMERA_API);
        InteractLinkFullLinkMonitor.LJJLIL(((Ref.IntRef) aLambdaS10S1100100_6.l1).element, System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, c12m5.logId);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS10S1100100_6.s0;
        int i = ((Ref.IntRef) aLambdaS10S1100100_6.l1).element;
        long j = aLambdaS10S1100100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZ(i, j, c12m5, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        InteractLinkFullLinkMonitor.LJJLIIJ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, ((Ref.IntRef) aLambdaS10S1100100_6.l1).element, aLambdaS10S1100100_6.s0, th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = aLambdaS10S1100100_6.s0;
        int i = ((Ref.IntRef) aLambdaS10S1100100_6.l1).element;
        long j = aLambdaS10S1100100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLZ(j, i, str, th);
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        ((AdminLinkManager) aLambdaS10S1100100_6.l1).j = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS10S1100100_6.j2;
        String str = aLambdaS10S1100100_6.s0;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJ(j, str, c12m5);
        C0CB7.LJIILL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0);
        ((AdminLinkManager) aLambdaS10S1100100_6.l1).a.lambda$put$1("data_interact_link_close_request_from", aLambdaS10S1100100_6.s0);
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS10S1100100_6.l1).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJZ();
        }
        LinkFinishResult linkFinishResult = (LinkFinishResult) c12m5.LIZJ;
        TalkRoomLogUtils.LJJJJL(0, linkFinishResult.getTotalApplyNum(), linkFinishResult.getTotalLinkedNum());
        ((AdminLinkManager) aLambdaS10S1100100_6.l1).a.lambda$put$1("cmd_finish_video_talk_room_result", Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((AdminLinkManager) aLambdaS10S1100100_6.l1).j = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS10S1100100_6.j2;
        String str = aLambdaS10S1100100_6.s0;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIZI(j, str, th);
        C0CB7.LJIILJJIL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        Iterator<C0C9I> it = ((AdminLinkManager) aLambdaS10S1100100_6.l1).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9I next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJJ(th);
        }
        ((AdminLinkManager) aLambdaS10S1100100_6.l1).a.lambda$put$1("cmd_finish_video_talk_room_result", Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        String str;
        ILeaveChannelResponse iLeaveChannelResponse;
        C12M5 c12m5 = (C12M5) obj;
        String str2 = aLambdaS10S1100100_6.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        if (c12m5 == null || (str = c12m5.logId) == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJIL(jCurrentTimeMillis, str2, str);
        C0CB7.LJJIIZ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0);
        Iterator<C0C9D> it = ((GuestLinkManager) aLambdaS10S1100100_6.l1).e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9D next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0C9D c0c9d = next;
            if (c12m5 != null) {
                iLeaveChannelResponse = (ILeaveChannelResponse) c12m5.LIZJ;
            } else {
                iLeaveChannelResponse = null;
            }
            c0c9d.LLLLLJIL(iLeaveChannelResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        C0CB7.LJJIIJZLJL(th, System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, Boolean.FALSE);
        Iterator<C0C9D> it = ((GuestLinkManager) aLambdaS10S1100100_6.l1).e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9D next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJLJI(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null) {
            if (((ICheckLinkersResult) c12m5.LIZJ).getSleepTime() > 1) {
                ((CheckLinkIdUtils) aLambdaS10S1100100_6.l1).LIZJ = ((ICheckLinkersResult) c12m5.LIZJ).getSleepTime();
            }
            System.currentTimeMillis();
            String logId = c12m5.logId;
            Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
            Intrinsics.checkNotNullParameter(logId, "logId");
            Observable<Long> observableTimer = Observable.timer(((CheckLinkIdUtils) aLambdaS10S1100100_6.l1).LIZJ, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((CheckLinkIdUtils) aLambdaS10S1100100_6.l1).LIZ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6((CheckLinkIdUtils) aLambdaS10S1100100_6.l1, 351), 172)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        String str = aLambdaS10S1100100_6.s0;
        InteractLinkFullLinkMonitor.LJI(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, str, (Throwable) obj);
        Observable<Long> observableTimer = Observable.timer(((CheckLinkIdUtils) aLambdaS10S1100100_6.l1).LIZJ, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((CheckLinkIdUtils) aLambdaS10S1100100_6.l1).LIZ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6((CheckLinkIdUtils) aLambdaS10S1100100_6.l1, 352), 172)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).c = false;
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        C0CB7.LJLL(aLambdaS10S1100100_6.s0, "self_panel", th);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).getViewInterface();
        if (viewInterface != null) {
            String str = aLambdaS10S1100100_6.s0;
            Intrinsics.checkNotNull(th);
            viewInterface.onSilenceFailed(str, th);
        }
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).getClass();
        VoiceChatMuteManager voiceChatMuteManagerLJJJJL = AbstractC311190C1q.LJJJJL();
        if (voiceChatMuteManagerLJJJJL != null) {
            Intrinsics.checkNotNull(th);
            voiceChatMuteManagerLJJJJL.LJIIL(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        String strLJJLI;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).d = false;
        InteractLinkFullLinkMonitor.LJJLIIIJLJLI(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, c12m5.logId);
        String str = aLambdaS10S1100100_6.s0;
        IUnSilenceResponseBridge iUnSilenceResponseBridge = (IUnSilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iUnSilenceResponseBridge != null && (linkedUsers = iUnSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI = null;
        }
        IUnSilenceResponseBridge iUnSilenceResponseBridge2 = (IUnSilenceResponseBridge) c12m5.LIZJ;
        if (iUnSilenceResponseBridge2 != null && (linkerContentMap = iUnSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLLLLLL(str, "self_panel", strLJJLI, string);
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).LJJJJLL((IUnSilenceResponseBridge) c12m5.LIZJ);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onUnSilenceSuccess(aLambdaS10S1100100_6.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).d = false;
        InteractLinkFullLinkMonitor.LJJLIIIJL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, th);
        C0CB7.LJLZ(aLambdaS10S1100100_6.s0, "self_panel", th);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).getViewInterface();
        if (viewInterface != null) {
            String str = aLambdaS10S1100100_6.s0;
            Intrinsics.checkNotNull(th);
            viewInterface.onUnSilenceFailed(str, th);
        }
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).getClass();
        VoiceChatMuteManager voiceChatMuteManagerLJJJJL = AbstractC311190C1q.LJJJJL();
        if (voiceChatMuteManagerLJJJJL != null) {
            Intrinsics.checkNotNull(th);
            voiceChatMuteManagerLJJJJL.LJIIL(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.stacktrace(6, ((AudioManagerPresenter) aLambdaS10S1100100_6.l1).k, throwable.getStackTrace());
        InteractLinkFullLinkMonitor.LJJJJJ(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, throwable);
        ALogger.i("video_talk", "video ktv resetSilenceStatus failed");
        String targetId = aLambdaS10S1100100_6.s0;
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        C0CB7.LJJLI(throwable, linkedHashMap);
        C0CB7.LJLJJL("resume_last_silence_failed", linkedHashMap);
        InterfaceC313470CAk viewInterface = ((AudioManagerPresenter) aLambdaS10S1100100_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onSilenceFailed(aLambdaS10S1100100_6.s0, throwable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        ((PkAdminLinkManager) aLambdaS10S1100100_6.l1).i = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        String reqFrom = aLambdaS10S1100100_6.s0;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_finish", "", jSONObject, 0);
        Iterator<C0CAA> it = ((PkAdminLinkManager) aLambdaS10S1100100_6.l1).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CAA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJZ();
        }
        ((PkAdminLinkManager) aLambdaS10S1100100_6.l1).a.lambda$put$1("cmd_finish_video_talk_room_result", Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((PkAdminLinkManager) aLambdaS10S1100100_6.l1).i = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        String reqFrom = aLambdaS10S1100100_6.s0;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_finish", errorMsg, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_finish", th.toString(), jSONObject, 1);
            }
        }
        Iterator<C0CAA> it = ((PkAdminLinkManager) aLambdaS10S1100100_6.l1).f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CAA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJJJJ(th);
        }
        ((PkAdminLinkManager) aLambdaS10S1100100_6.l1).a.lambda$put$1("cmd_finish_video_talk_room_result", Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        ((PkGuestLinkManager) aLambdaS10S1100100_6.l1).h = false;
        String reqFrom = aLambdaS10S1100100_6.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_leave", "", jSONObject, 0);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS10S1100100_6.l1).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.ga(aLambdaS10S1100100_6.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Object obj2;
        C12M5 c12m5 = (C12M5) obj;
        String reqFrom = aLambdaS10S1100100_6.s0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_leave", "", jSONObject, 0);
        Iterator<C0CMN> it = ((PkGuestLinkManager) aLambdaS10S1100100_6.l1).d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0CMN next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0CMN c0cmn = next;
            LeaveChannelResponse leaveChannelResponse = null;
            if (c12m5 != null) {
                obj2 = (ILeaveChannelResponse) c12m5.LIZJ;
            } else {
                obj2 = null;
            }
            if (obj2 instanceof LeaveChannelResponse) {
                leaveChannelResponse = (LeaveChannelResponse) obj2;
            }
            c0cmn.P7(leaveChannelResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        String toUserId = aLambdaS10S1100100_6.s0;
        int i = ((Ref.IntRef) aLambdaS10S1100100_6.l1).element;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS10S1100100_6.j2;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIIL(jSONObject, "target_link_type", i);
        toUserId.toString();
        BaseMonitor.LJIILJJIL(jSONObject, "to_user_id", toUserId);
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_update_link_type_apply", errorMsg, jSONObject, errorCode);
            } else {
                C316620CMn.LJJIIZI(jCurrentTimeMillis, "audience_update_link_type_apply", th.toString(), jSONObject, 1);
            }
        }
        ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        Pair<List<FeedItem>, FeedExtra> pair = (Pair) obj;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS10S1100100_6.j2;
        String strValueOf = String.valueOf(((DrawRoomListProvider) aLambdaS10S1100100_6.l1).f6813t);
        String strLJJJJIZL = ((DrawRoomListProvider) aLambdaS10S1100100_6.l1).LJJJJIZL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadPersonalizedRoomList,costTime=");
        sb.append(jElapsedRealtime);
        LiveFeedMainMonitor.printFeedLog("inder_draw", "preloadPersonalizedRoomList", strValueOf, "", strLJJJJIZL, StringBuilderCache.release(sb));
        if (pair == null) {
            DrawRoomListProvider drawRoomListProvider = (DrawRoomListProvider) aLambdaS10S1100100_6.l1;
            ILoadMore.ILoadMoreCallback iLoadMoreCallback = drawRoomListProvider.v1;
            if (iLoadMoreCallback != null) {
                iLoadMoreCallback.LIZ(0, drawRoomListProvider.LJJJI(drawRoomListProvider.r), true);
            }
        } else {
            ((DrawRoomListProvider) aLambdaS10S1100100_6.l1).LJJJLZIJ(pair);
            FeedCacheListProvider.LIZIZ(((DrawRoomListProvider) aLambdaS10S1100100_6.l1).f6813t, aLambdaS10S1100100_6.s0);
            DrawRoomPersonalizedContext drawRoomPersonalizedContext = ((DrawRoomListProvider) aLambdaS10S1100100_6.l1).P;
            if (drawRoomPersonalizedContext != null) {
                drawRoomPersonalizedContext.LJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        Object obj2;
        String str;
        InputMethodUtil.hideImm((EditText) ((InputPositionNameDialog) aLambdaS10S1100100_6.l1).findViewById(R.id.hjc));
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long position = ((InputPositionNameDialog) aLambdaS10S1100100_6.l1).getPosition();
        String str2 = aLambdaS10S1100100_6.s0;
        long j = aLambdaS10S1100100_6.j2;
        String str3 = ((AbstractC19783912Ly) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLI(position, j, str2, str3);
        ToastUtil.centerToast(R.string.__res_0x7f11a0e5);
        ((InputPositionNameDialog) aLambdaS10S1100100_6.l1).dismiss();
        String seatName = aLambdaS10S1100100_6.s0;
        int position2 = ((InputPositionNameDialog) aLambdaS10S1100100_6.l1).getPosition();
        InputPositionNameDialog inputPositionNameDialog = (InputPositionNameDialog) aLambdaS10S1100100_6.l1;
        boolean z = inputPositionNameDialog.isGuest;
        boolean z2 = inputPositionNameDialog.isFirstEdit;
        boolean z3 = inputPositionNameDialog.isAdmin;
        Intrinsics.checkNotNullParameter(seatName, "seatName");
        HashMap map = new HashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, map);
        map.put("seat_name", seatName);
        map.put("seat_num", String.valueOf(position2));
        String str4 = ProfileManager.VERSION;
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_guest", obj2);
        if (!z2) {
            str4 = "0";
        }
        map.put("is_first_edit", str4);
        if (z3) {
            str = "administrator";
        } else {
            str = "anchor";
        }
        map.put("user_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_name_submit_success", map, IRoom.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) throws JSONException {
        String strLJJLI;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap;
        List<IAnchorLinkUserBridge> linkedUsers;
        C12M5 c12m5 = (C12M5) obj;
        if (Intrinsics.areEqual(((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr(), aLambdaS10S1100100_6.s0)) {
            AbstractC311190C1q abstractC311190C1q = (AbstractC311190C1q) aLambdaS10S1100100_6.l1;
            if (abstractC311190C1q instanceof C0C2L) {
                C0CKL.LJIILJJIL(C0CKL.LJFF);
            } else if (abstractC311190C1q instanceof C0C2K) {
                C0CKM.LJIILJJIL(C0CKM.LJFF);
            }
        }
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).c = false;
        InteractLinkFullLinkMonitor.LJJJJJL(System.currentTimeMillis() - aLambdaS10S1100100_6.j2, aLambdaS10S1100100_6.s0, c12m5.logId);
        LinkSecurityManager.LIZIZ(aLambdaS10S1100100_6.s0, ((ISilenceResponseBridge) c12m5.LIZJ).getAckMessage(), LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_API);
        String str = aLambdaS10S1100100_6.s0;
        ISilenceResponseBridge iSilenceResponseBridge = (ISilenceResponseBridge) c12m5.LIZJ;
        String string = null;
        if (iSilenceResponseBridge != null && (linkedUsers = iSilenceResponseBridge.getLinkedUsers()) != null) {
            strLJJLI = C309430Bxq.LJJLI(linkedUsers);
        } else {
            strLJJLI = null;
        }
        ISilenceResponseBridge iSilenceResponseBridge2 = (ISilenceResponseBridge) c12m5.LIZJ;
        if (iSilenceResponseBridge2 != null && (linkerContentMap = iSilenceResponseBridge2.getLinkerContentMap()) != null) {
            string = linkerContentMap.toString();
        }
        C0CB7.LJLJLLL(str, "self_panel", strLJJLI, string);
        ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).LJJJJLI((ISilenceResponseBridge) c12m5.LIZJ);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS10S1100100_6.l1).getViewInterface();
        if (viewInterface != null) {
            viewInterface.onSilenceSuccess(aLambdaS10S1100100_6.s0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS10S1100100_6 r6, java.lang.Object r7) throws org.json.JSONException {
        /*
            X.12M5 r7 = (X.C12M5) r7
            DATA r0 = r7.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge) r0
            if (r0 == 0) goto L13
            java.lang.String r2 = r6.s0
            java.lang.String r1 = r0.getAckMessage()
            com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager$AckFromSource r0 = com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_API
            com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager.LIZIZ(r2, r1, r0)
        L13:
            java.lang.String r5 = r6.s0
            long r3 = r6.j2
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r3
            java.lang.String r0 = r7.logId
            com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor.LJJJJJL(r1, r5, r0)
            DATA r0 = r7.LIZJ
            com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge) r0
            r5 = 0
            java.lang.String r2 = "video_talk"
            if (r0 == 0) goto L71
            java.util.List r0 = r0.getLinkedUsers()
            if (r0 == 0) goto L71
            java.util.Iterator r4 = r0.iterator()
        L34:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L6d
            java.lang.String r1 = r0.getIdString()
        L4b:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L34
        L55:
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r3 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r3
            if (r3 == 0) goto L71
            java.lang.String r1 = r6.s0
            int r0 = r3.getSilenceStatus()
            if (r0 != 0) goto L71
            r0 = 1
            X.C0CB7.LJJLIIIJJIZ(r1, r5, r0)
            java.lang.String r0 = "video ktv resetSilenceStatus success but unSilence"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
        L6a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6d:
            r1 = r5
            goto L4b
        L6f:
            r3 = r5
            goto L55
        L71:
            java.lang.String r1 = r6.s0
            r0 = 0
            X.C0CB7.LJJLIIIJJIZ(r1, r5, r0)
            java.lang.Object r0 = r6.l1
            com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter r0 = (com.bytedance.android.live.liveinteract.videotalk.presenter.AudioManagerPresenter) r0
            X.05sE r1 = r0.getViewInterface()
            X.0CAk r1 = (X.InterfaceC313470CAk) r1
            if (r1 == 0) goto L88
            java.lang.String r0 = r6.s0
            r1.onSilenceSuccess(r0)
        L88:
            java.lang.String r0 = "video ktv resetSilenceStatus success"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            r0 = 2131862059(0x7f11a22b, float:1.9358008E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS10S1100100_6.invoke$20(kotlin.jvm.internal.ALambdaS10S1100100_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS10S1100100_6 aLambdaS10S1100100_6, Object obj) {
        C0BBN c0bbn = (C0BBN) obj;
        long j = aLambdaS10S1100100_6.j2;
        LiveSearchPresenter liveSearchPresenter = (LiveSearchPresenter) aLambdaS10S1100100_6.l1;
        if (j == liveSearchPresenter.LJFF) {
            liveSearchPresenter.LJII = c0bbn.LIZ();
            LiveSearchPresenter liveSearchPresenter2 = (LiveSearchPresenter) aLambdaS10S1100100_6.l1;
            boolean z = false;
            liveSearchPresenter2.LIZIZ = false;
            liveSearchPresenter2.LJ = c0bbn.LIZLLL();
            ((LiveSearchPresenter) aLambdaS10S1100100_6.l1).LIZJ = c0bbn.LIZJ();
            ((LiveSearchPresenter) aLambdaS10S1100100_6.l1).LIZLLL = c0bbn.LJ();
            if (c0bbn.LJIIIIZZ() != 2483 && !"hit_limit".equals(c0bbn.LJIIIZ())) {
                ((LiveSearchPresenter) aLambdaS10S1100100_6.l1).LIZ.fw(c0bbn.LJI(), c0bbn.LJ());
                List<C0BBR> listLJFF = c0bbn.LJFF();
                if (listLJFF != null && (!listLJFF.isEmpty())) {
                    LiveSearchPresenter liveSearchPresenter3 = (LiveSearchPresenter) aLambdaS10S1100100_6.l1;
                    String str = aLambdaS10S1100100_6.s0;
                    for (C0BBR c0bbr : listLJFF) {
                        C0BBP c0bbpLIZ = c0bbr.LIZ();
                        if (c0bbpLIZ != null) {
                            String strLJ = c0bbn.LJ();
                            Intrinsics.checkNotNullParameter(strLJ, "<set-?>");
                            c0bbpLIZ.LIZJ = strLJ;
                        }
                        C0BBP c0bbpLIZ2 = c0bbr.LIZ();
                        if (c0bbpLIZ2 != null) {
                            JsonObject jsonObjectLJI = c0bbn.LJI();
                            if (jsonObjectLJI == null) {
                                jsonObjectLJI = new JsonObject();
                            }
                            c0bbpLIZ2.LIZLLL = jsonObjectLJI;
                        }
                    }
                    liveSearchPresenter3.LIZ.GA(listLJFF, liveSearchPresenter3.LJ, str, false);
                } else {
                    LiveSearchPresenter liveSearchPresenter4 = (LiveSearchPresenter) aLambdaS10S1100100_6.l1;
                    String str2 = aLambdaS10S1100100_6.s0;
                    Integer value = new SSettingKey<Integer>() { // from class: X.0BBS
                    }.getValue();
                    if (value != null && value.intValue() == 1 && c0bbn.LJII()) {
                        liveSearchPresenter4.LJIIIZ.LIZIZ(str2, false);
                        liveSearchPresenter4.LIZIZ = true;
                    } else {
                        liveSearchPresenter4.LIZ.JS();
                    }
                }
            } else {
                C0BBQ<C0BBR> c0bbq = ((LiveSearchPresenter) aLambdaS10S1100100_6.l1).LIZ;
                if (c0bbn.LJIIIIZZ() == 2483) {
                    z = true;
                }
                c0bbq.Oi(z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, long j, AudioManagerPresenter audioManagerPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = audioManagerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, long j, GuestLinkManager guestLinkManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = guestLinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, long j, LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = linkmicOnlineFloatWindowManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, long j, PkGuestLinkManager pkGuestLinkManager, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = pkGuestLinkManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, long j, CheckLinkIdUtils checkLinkIdUtils, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = checkLinkIdUtils;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(String str, long j, InterfaceC316060CKj interfaceC316060CKj, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = interfaceC316060CKj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(C0CF5 c0cf5, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0cf5;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1100100_6(PkAdminLinkManager pkAdminLinkManager, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = pkAdminLinkManager;
        this.j2 = j;
        this.s0 = str;
    }
}
