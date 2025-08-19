package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0BVP;
import X.C0C62;
import X.C0CB7;
import X.C0CF7;
import X.C0CJZ;
import X.C0CKT;
import X.C0CNF;
import X.C0CNL;
import X.C12M5;
import X.C1428350nAE;
import X.C1621630sBy;
import X.C1645230so2;
import X.C294740Ba9;
import X.C294960BaV;
import X.C308930Bx2;
import X.C309160BxP;
import X.C309360Bxj;
import X.C309420Bxp;
import X.C312290C5w;
import X.C312410C6i;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC314210CDg;
import X.InterfaceC315710CJa;
import X.InterfaceC639450Ovs;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.ConnectSubDevicePresenter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.model.GetInfoBeforeAddPriceResponse;
import com.bytedance.android.live.liveinteract.plantform.permission.checker.KtvCameraServerChecker;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IUpdateLinkTypeResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class ALambdaS8S0101100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(int i, GuestBattleWidget guestBattleWidget, long j, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = guestBattleWidget;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(long j, MultiLinkVoiceChatRoomAnchorWidget multiLinkVoiceChatRoomAnchorWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.l0 = multiLinkVoiceChatRoomAnchorWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(long j, DrawRoomListProvider drawRoomListProvider, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.l0 = drawRoomListProvider;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(InterfaceC314210CDg interfaceC314210CDg, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = interfaceC314210CDg;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(ConnectSubDevicePresenter connectSubDevicePresenter, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = connectSubDevicePresenter;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(VoiceCommonMultiLinkWindowManager voiceCommonMultiLinkWindowManager, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = voiceCommonMultiLinkWindowManager;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(KtvCameraServerChecker ktvCameraServerChecker, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ktvCameraServerChecker;
        this.i1 = i;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((Function0) aLambdaS8S0101100_6.l0).invoke();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(i, j, abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((InterfaceC314210CDg) aLambdaS8S0101100_6.l0).onSuccess();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(i, j, abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((InterfaceC314210CDg) aLambdaS8S0101100_6.l0).onSuccess();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(i, j, abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((InterfaceC314210CDg) aLambdaS8S0101100_6.l0).onSuccess();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(i, j, abstractC19783912Ly);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        Function1 function1 = (Function1) aLambdaS8S0101100_6.l0;
        Intrinsics.checkNotNull(th);
        function1.invoke(th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(i, j, th);
        if (th instanceof ApiServerException) {
            String strLIZIZ = C1428350nAE.LIZIZ(th);
            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                ToastUtil.centerToast(strLIZIZ);
            }
        } else if (aLambdaS8S0101100_6.i1 == 0) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJ(8, 1, i, j, c12m5);
        C0CNL viewInterface = ((C0CNF) aLambdaS8S0101100_6.l0).getViewInterface();
        if (viewInterface != null) {
            DATA data = c12m5.LIZJ;
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse");
            viewInterface.onGetDynamicEmojiListSuccess((TalkRoomEmojiListResponse) data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIII(8, 1, i, j, th);
        C0CNL viewInterface = ((C0CNF) aLambdaS8S0101100_6.l0).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onGetDynamicEmojiListFailure(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((InterfaceC314210CDg) aLambdaS8S0101100_6.l0).onFailure();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(i, j, th);
        if (th instanceof CustomApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt != null && !Intrinsics.areEqual("", prompt)) {
                ToastUtil.centerToast(prompt);
            }
        } else if (aLambdaS8S0101100_6.i1 == 0) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String ownerUserIdString = ((KtvVideoManager) aLambdaS8S0101100_6.l0).b.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZL(i, j, c12m5, ownerUserIdString);
        C0CB7.LJZI(null, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String ownerUserIdString = ((KtvVideoManager) aLambdaS8S0101100_6.l0).b.getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZI(j, i, ownerUserIdString, th);
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        C0CB7.LJZI(th, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((InterfaceC314210CDg) aLambdaS8S0101100_6.l0).onFailure();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(i, j, th);
        if (th instanceof CustomApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt != null && !Intrinsics.areEqual("", prompt)) {
                ToastUtil.centerToast(prompt);
            }
        } else if (aLambdaS8S0101100_6.i1 == 0) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((InterfaceC314210CDg) aLambdaS8S0101100_6.l0).onFailure();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(i, j, th);
        if (th instanceof CustomApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt != null && !Intrinsics.areEqual("", prompt)) {
                ToastUtil.centerToast(prompt);
            }
        } else if (aLambdaS8S0101100_6.i1 == 0) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) {
        Throwable th = (Throwable) obj;
        ALogger.e("GuestApplyViewModel", th.getMessage());
        Function0 function0 = (Function0) aLambdaS8S0101100_6.l0;
        if (function0 != null) {
            function0.invoke();
        }
        if (aLambdaS8S0101100_6.i1 == 1) {
            long j = aLambdaS8S0101100_6.j2;
            JSONObject jSONObject = new JSONObject();
            C0CKT.LIZ.LJJ(LinkMonitorData.GetInfoBeforeAddPrice, C294960BaV.LIZ, C294960BaV.LIZIZ(j), th, jSONObject, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        ((VoiceCommonMultiLinkWindowManager) aLambdaS8S0101100_6.l0).Q = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS8S0101100_6.i1;
        long j2 = aLambdaS8S0101100_6.j2;
        String str = ((C12M5) obj).logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLD(j, j2, str);
        C0CB7.LJJJJJL(aLambdaS8S0101100_6.i1, System.currentTimeMillis() - aLambdaS8S0101100_6.j2, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        VoiceCommonMultiLinkWindowManager voiceCommonMultiLinkWindowManager = (VoiceCommonMultiLinkWindowManager) aLambdaS8S0101100_6.l0;
        voiceCommonMultiLinkWindowManager.Q = false;
        ExceptionUtils.handleException(voiceCommonMultiLinkWindowManager.a, th);
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS8S0101100_6.i1;
        long j2 = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LL(j, th, j2);
        C0CB7.LJJJJJL(aLambdaS8S0101100_6.i1, System.currentTimeMillis() - aLambdaS8S0101100_6.j2, th, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        KtvCameraServerChecker ktvCameraServerChecker = (KtvCameraServerChecker) aLambdaS8S0101100_6.l0;
        ktvCameraServerChecker.LIZLLL = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = ktvCameraServerChecker.LIZ.LJ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZL(i, j, c12m5, str);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = null;
        C0CB7.LJZI(null, true);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = ((KtvCameraServerChecker) aLambdaS8S0101100_6.l0).LIZJ;
        if (interfaceC315710CJa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            interfaceC315710CJa = interfaceC315710CJa2;
        }
        interfaceC315710CJa.onResult(new LinkCheckResult((IUpdateLinkTypeResponse) c12m5.LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String strLIZIZ = C1428350nAE.LIZIZ(throwable);
        if (strLIZIZ != null) {
            ToastUtil.centerToast(strLIZIZ);
        }
        ConnectSubDevicePresenter connectSubDevicePresenter = (ConnectSubDevicePresenter) aLambdaS8S0101100_6.l0;
        long j = aLambdaS8S0101100_6.j2;
        int i = aLambdaS8S0101100_6.i1;
        List<C0BVP> value = connectSubDevicePresenter.LIZIZ.LIZ.getValue();
        if (value != null) {
            for (C0BVP c0bvp : value) {
                Long lLIZ = c0bvp.LIZ();
                if (lLIZ != null && lLIZ.longValue() == j) {
                    c0bvp.LJFF(Integer.valueOf(i));
                }
            }
        }
        connectSubDevicePresenter.LIZIZ.LIZ.setValue(value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int iIntValue = numLIZ.intValue();
        String str = C312410C6i.LIZ.LIZ;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLF(i, iIntValue, j, str, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && (!StringsKt__StringsKt.isBlank(prompt))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((SelfDisciplineWidget) aLambdaS8S0101100_6.l0).context, apiServerException.getPrompt(), 0));
        } else {
            ExceptionUtils.handleException(((SelfDisciplineWidget) aLambdaS8S0101100_6.l0).context, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String prompt;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aLambdaS8S0101100_6.i1;
        Integer numLIZ = LiveInfraPluginProperties.SELF_DISCIPLINE_SETTING_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        int iIntValue = numLIZ.intValue();
        String str = C312410C6i.LIZ.LIZ;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LLF(i, iIntValue, j, str, th);
        if ((th instanceof ApiServerException) && (prompt = (apiServerException = (ApiServerException) th).getPrompt()) != null && (!StringsKt__StringsKt.isBlank(prompt))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(((SelfDisciplineWidget) aLambdaS8S0101100_6.l0).context, apiServerException.getPrompt(), 0));
        } else {
            ExceptionUtils.handleException(((SelfDisciplineWidget) aLambdaS8S0101100_6.l0).context, th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        long addPriceValue;
        C12M5 c12m5 = (C12M5) obj;
        ((C294740Ba9) aLambdaS8S0101100_6.l0).n.setValue(c12m5.LIZJ);
        if (aLambdaS8S0101100_6.i1 == 1) {
            long j = aLambdaS8S0101100_6.j2;
            String logId = c12m5.logId;
            GetInfoBeforeAddPriceResponse getInfoBeforeAddPriceResponse = (GetInfoBeforeAddPriceResponse) c12m5.LIZJ;
            long rankAfterAddPrice = 0;
            if (getInfoBeforeAddPriceResponse != null) {
                addPriceValue = getInfoBeforeAddPriceResponse.getAddPriceValue();
            } else {
                addPriceValue = 0;
            }
            GetInfoBeforeAddPriceResponse getInfoBeforeAddPriceResponse2 = (GetInfoBeforeAddPriceResponse) c12m5.LIZJ;
            if (getInfoBeforeAddPriceResponse2 != null) {
                rankAfterAddPrice = getInfoBeforeAddPriceResponse2.getRankAfterAddPrice();
            }
            Intrinsics.checkNotNullParameter(logId, "logId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("add_price", addPriceValue);
            jSONObject.put("rank", rankAfterAddPrice);
            C0CKT.LJJIFFI(LinkMonitorData.GetInfoBeforeAddPrice, C294960BaV.LIZ, C294960BaV.LIZIZ(j), logId, jSONObject, 96);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        KtvCameraServerChecker ktvCameraServerChecker = (KtvCameraServerChecker) aLambdaS8S0101100_6.l0;
        ktvCameraServerChecker.LIZLLL = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = ktvCameraServerChecker.LIZ.LJ;
        int i = aLambdaS8S0101100_6.i1;
        long j = aLambdaS8S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJZI(j, i, str, th);
        C0CB7.LJZI(th, true);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = ((KtvCameraServerChecker) aLambdaS8S0101100_6.l0).LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        C0CJZ c0cjz = ((KtvCameraServerChecker) aLambdaS8S0101100_6.l0).LIZ;
        int i2 = c0cjz.LIZJ;
        OperateType operateType = c0cjz.LIZIZ;
        BaseCheckException.CheckType checkType = BaseCheckException.CheckType.ServerPermission;
        Intrinsics.checkNotNull(th);
        interfaceC315710CJa.LIZ(new BaseCheckException(i2, operateType, checkType, "updateLinkTypeReply failed.", th));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        Throwable e = (Throwable) obj;
        ALogger.e("[GuestBattle]GuestBattleWidget", "GuestBattle.Request.Finish.Failed", e);
        ExceptionUtils.handleException(((GuestBattleWidget) aLambdaS8S0101100_6.l0).context, e);
        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
        Intrinsics.checkNotNull(e);
        int i = aLambdaS8S0101100_6.i1;
        String currentState = ((GuestBattleWidget) aLambdaS8S0101100_6.l0).vh().LIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishBattle failed ");
        sb.append(e);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("current_state", currentState);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, i);
        C309420Bxp.LJIJ(e, jSONObject);
        c309420Bxp.LJIJJ("finish_battle_failed", jSONObject);
        C0CB7.LJLJJL("finish_battle_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
        LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
        IGuestBattleInfo iGuestBattleInfoUh = ((GuestBattleWidget) aLambdaS8S0101100_6.l0).uh();
        long j = aLambdaS8S0101100_6.j2;
        int i2 = aLambdaS8S0101100_6.i1;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(MiPushCommandMessage.KEY_REASON, i2);
        C308930Bx2.LIZJ(iGuestBattleInfoUh, jSONObject2);
        C0CKT.LIZ.LJJ(LinkMonitorData.FinishGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, e, jSONObject2, false);
        String str = String.format("finishGuestBattleApiFailed, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.d("GuestBattleFullLinkMonitor", str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba A[PHI: r4
      0x00ba: PHI (r4v1 boolean) = (r4v0 boolean), (r4v5 boolean) binds: [B:29:0x00b6, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf A[PHI: r3 r4
      0x00bf: PHI (r3v2 boolean) = (r3v1 boolean), (r3v4 boolean) binds: [B:32:0x00bb, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r4v2 boolean) = (r4v1 boolean), (r4v4 boolean) binds: [B:32:0x00bb, B:15:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS8S0101100_6 r5, java.lang.Object r6) {
        /*
            java.lang.Long r6 = (java.lang.Long) r6
            long r3 = r5.j2
            if (r6 == 0) goto La8
            long r1 = r6.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto La8
            java.lang.Object r0 = r5.l0
            com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget r0 = (com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget) r0
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.dataCenter
            if (r2 == 0) goto Lb5
            java.lang.String r1 = "data_multi_link_setting_dialog_show"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lb5
            boolean r4 = r0.booleanValue()
        L26:
            java.lang.String r1 = "data_multi_link_interaction_dialog_show"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lba
            boolean r3 = r0.booleanValue()
        L36:
            java.lang.String r1 = "data_anchor_more_dialog_show"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lbf
            boolean r2 = r0.booleanValue()
        L46:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stageEnlargeGuideDialogExclusion settingDialogShow="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", interactionDialogShow="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", moreDialogShow="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AudioChatStage"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            if (r4 != 0) goto Lab
            if (r3 != 0) goto Lab
            if (r2 != 0) goto Lab
            java.lang.Object r0 = r5.l0
            com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget r0 = (com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget) r0
            android.content.Context r2 = r0.context
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.bytedance.android.live.core.setting.LIVE_AUDIO_SUBTITLE_SETTING r0 = com.bytedance.android.live.core.setting.LIVE_AUDIO_SUBTITLE_SETTING.INSTANCE
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.model.LiveAudioSubtitleSetting r0 = (com.bytedance.android.livesdkapi.model.LiveAudioSubtitleSetting) r0
            java.lang.String r1 = r0.getEnlargeStageGuideDialogSchema()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r1 = X.C1472005il.LIZIZ(r1, r0)
            java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r0 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r0
            if (r0 == 0) goto L9e
            r0.handle(r2, r1)
        L9e:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r1 = X.C0C07.LJZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.getClass()
            X.C289910BHu.LJ(r1, r0)
        La8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lab:
            java.lang.Object r1 = r5.l0
            com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget r1 = (com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomAnchorWidget) r1
            int r0 = r5.i1
            r1.wj(r0)
            goto La8
        Lb5:
            r4 = 0
            if (r2 == 0) goto Lba
            goto L26
        Lba:
            r3 = 0
            if (r2 == 0) goto Lbf
            goto L36
        Lbf:
            r2 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS8S0101100_6.invoke$17(kotlin.jvm.internal.ALambdaS8S0101100_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (apiServerException.getErrorCode() == 40001) {
                ToastUtil.centerToast(apiServerException.getPrompt());
                RxBus.LIZJ().LIZ(new C1645230so2(1, "live_detail", "", ""));
            } else if (apiServerException.getErrorCode() == 4004243) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b353));
            } else if (apiServerException.getErrorCode() == 4004403) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119a71));
            }
        }
        ((C294740Ba9) aLambdaS8S0101100_6.l0).o.setValue(Boolean.FALSE);
        if (aLambdaS8S0101100_6.i1 == 1) {
            long j = aLambdaS8S0101100_6.j2;
            JSONObject jSONObject = new JSONObject();
            C0CKT.LIZ.LJJ(LinkMonitorData.NormalPaidLinkMicAddPrice, C294960BaV.LIZ, C294960BaV.LIZIZ(j), th, jSONObject, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        int i;
        int i2;
        LiveCore liveCore;
        LiveCore liveCore2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value3;
        ((C0CF7) aLambdaS8S0101100_6.l0).getClass();
        int i3 = 0;
        if (C309360Bxj.LJFF() != null && (interfaceC1702406epLJJ2 = C309360Bxj.LJFF().LJJ()) != null && interfaceC1702406epLJJ2.getValue() != null) {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ3 = C309360Bxj.LJFF().LJJ();
            if (interfaceC1702406epLJJ3 != null) {
                value3 = interfaceC1702406epLJJ3.getValue();
            } else {
                value3 = null;
            }
            Intrinsics.checkNotNull(value3);
            i = value3.LJJIII().LIZ;
        } else {
            i = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MicroConstants.Key.VERSION, aLambdaS8S0101100_6.i1);
        ((C0CF7) aLambdaS8S0101100_6.l0).getClass();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ4 = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ4 != null && (value2 = interfaceC1702406epLJJ4.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
            i2 = c312290C5wLJJIII2.LIZIZ;
        } else {
            i2 = 0;
        }
        jSONObject.put("ui_layout", i2);
        jSONObject.put("vendor", Config.Vendor.BYTE.getName());
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONObject.put("channel_id", String.valueOf(aLambdaS8S0101100_6.j2));
        jSONObject.put("sub_scene", i);
        ((C0CF7) aLambdaS8S0101100_6.l0).getClass();
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i3 = c312290C5wLJJIII.LIZIZ;
        }
        jSONObject.put("ui_layout", i3);
        jSONObject.put("grids", new JSONArray());
        InterfaceC639450Ovs interfaceC639450Ovs = ((C0CF7) aLambdaS8S0101100_6.l0).LIZ;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.addSeiField("app_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), -1, true, true);
        }
        if (i == 0) {
            InterfaceC639450Ovs interfaceC639450Ovs2 = ((C0CF7) aLambdaS8S0101100_6.l0).LIZ;
            if (interfaceC639450Ovs2 != null && (liveCore2 = interfaceC639450Ovs2.getLiveCore()) != null) {
                liveCore2.addSeiField("source", null, -1);
            }
        } else {
            InterfaceC639450Ovs interfaceC639450Ovs3 = ((C0CF7) aLambdaS8S0101100_6.l0).LIZ;
            if (interfaceC639450Ovs3 != null && (liveCore = interfaceC639450Ovs3.getLiveCore()) != null) {
                liveCore.addSeiField("source", "LiveCore_Android_MixStream_byte", -1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS8S0101100_6 aLambdaS8S0101100_6, Object obj) throws JSONException {
        IGuestBattleInfo iGuestBattleInfo;
        String strLJJIII;
        List<? extends IGuestBattleInfo.IBattleResult> arrayList;
        IGuestBattleInfo battleInfo;
        C12M5 c12m5 = (C12M5) obj;
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            ((GuestBattleWidget) aLambdaS8S0101100_6.l0).Eh(GsonProtectorUtils.toJsonTree(new Gson(), data).getAsJsonObject(), "playmode_api_end");
        }
        IGuestBattleInfoResponse iGuestBattleInfoResponse = (IGuestBattleInfoResponse) c12m5.LIZJ;
        FlexModel flexOriginInstance = null;
        if (iGuestBattleInfoResponse != null && (battleInfo = iGuestBattleInfoResponse.getBattleInfo()) != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(battleInfo);
        }
        if ((flexOriginInstance instanceof IGuestBattleInfo) && (iGuestBattleInfo = (IGuestBattleInfo) flexOriginInstance) != null) {
            iGuestBattleInfo.setSourceFrom("finish_api");
            iGuestBattleInfo.setFinishReason(aLambdaS8S0101100_6.i1);
            String str = "";
            if (aLambdaS8S0101100_6.i1 != 2) {
                strLJJIII = "";
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199ba);
            }
            iGuestBattleInfo.setFinishToast(strLJJIII);
            List<IGuestBattleInfo.IBattleResult> rawResults = iGuestBattleInfo.getRawResults();
            if (rawResults == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) rawResults)) == null) {
                arrayList = new ArrayList<>();
            }
            iGuestBattleInfo.setResults(arrayList);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish guest battle success ");
            sb.append(iGuestBattleInfo);
            ALogger.i("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
            GuestBattleWidget guestBattleWidget = (GuestBattleWidget) aLambdaS8S0101100_6.l0;
            if (guestBattleWidget.isViewValid) {
                guestBattleWidget.n.LIZIZ(new C309160BxP(iGuestBattleInfo));
            }
            C309420Bxp c309420Bxp = C309420Bxp.LIZ;
            int i = aLambdaS8S0101100_6.i1;
            String currentState = ((GuestBattleWidget) aLambdaS8S0101100_6.l0).vh().LIZIZ;
            Intrinsics.checkNotNullParameter(currentState, "currentState");
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            str = "switch_scene";
                        }
                    } else {
                        str = "fallback";
                    }
                } else {
                    str = "end_early";
                }
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("battle_info", iGuestBattleInfo);
            jSONObject.put("current_state", currentState);
            c309420Bxp.LJIJJ("finish_battle_success", jSONObject);
            C0CB7.LJLJJL("finish_battle_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
            LiveTracingMonitor.EventModule eventModule = C308930Bx2.LIZ;
            long j = aLambdaS8S0101100_6.j2;
            String logId = c12m5.logId;
            int i2 = aLambdaS8S0101100_6.i1;
            Intrinsics.checkNotNullParameter(logId, "logId");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(MiPushCommandMessage.KEY_REASON, i2);
            C308930Bx2.LIZJ(iGuestBattleInfo, jSONObject2);
            C0CKT.LJJIFFI(LinkMonitorData.FinishGuestBattleRequest, C308930Bx2.LIZ, System.currentTimeMillis() - j, logId, jSONObject2, 96);
            String str2 = String.format("finishGuestBattleApiSuccess, extra: %s", Arrays.copyOf(new Object[]{jSONObject2}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            ALogger.d("GuestBattleFullLinkMonitor", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$26(kotlin.jvm.internal.ALambdaS8S0101100_6 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS8S0101100_6.invoke$26(kotlin.jvm.internal.ALambdaS8S0101100_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(int i, long j, C0CNF c0cnf, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = c0cnf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(int i, long j, SelfDisciplineWidget selfDisciplineWidget, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = selfDisciplineWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(C0CF7 c0cf7, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0cf7;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(GuestBattleWidget guestBattleWidget, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = guestBattleWidget;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(KtvVideoManager ktvVideoManager, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = ktvVideoManager;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS8S0101100_6) (LINE:67567616) kotlin.jvm.internal.ALambdaS8S0101100_6.$t int, block:B:2:0x0000 */
    public ALambdaS8S0101100_6(Function1 function1, Function1<? super Throwable, Unit> function12, int i, long j) {
        int i2;
        super(1);
        this.$t = i2;
        this.l0 = function1;
        this.i1 = function12;
        this.j2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0101100_6(C294740Ba9 c294740Ba9, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c294740Ba9;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS8S0101100_6) (LINE:67698688) kotlin.jvm.internal.ALambdaS8S0101100_6.$t int, block:B:2:0x0000 */
    public ALambdaS8S0101100_6(Function0 function0, Function0<Unit> function02, int i, long j) {
        int i2;
        super(1);
        this.$t = i2;
        this.l0 = function0;
        this.i1 = function02;
        this.j2 = i;
    }
}
