package kotlin.jvm.internal;

import X.C0FSQ;
import X.C0P0B;
import X.C1754050vdY;
import X.C1812130x9E;
import X.C1812490x9o;
import X.C1816960xH1;
import X.C1817110xHG;
import X.C1817510xHu;
import X.C1822620xQ9;
import X.C1824140xSb;
import X.C1824500xTB;
import X.C1848050y5A;
import X.C1857650yKe;
import X.C1860880yPr;
import X.C559630LqQ;
import X.InterfaceC1811550x8I;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC1822590xQ6;
import X.InterfaceC1857730yKm;
import Y.ACallableS21S1100000_36;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.ab.XrMirrorCameraTypeExp;
import com.bytedance.android.xr.business.manager.xr.XrBaseManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.newlivecore.XrCallingCoreImpl;
import com.bytedance.android.xr.fusion.AvCallPanelContainer;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.fusion.XrAvCallManager;
import com.bytedance.android.xr.fusion.business.XrGameSceneManager;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.fusion.view.XrFusionTextureViewController;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.utils.ICalleeBusyChecker;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.host.IXrtcHostService;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.dispatch.dialog.opt.GroupInvitePasswordV2Helper;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestSessionFoldExp;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.OtherPublicGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupActivity;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.search.ui.ImBaseSearchActivity;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.bytertc.engine.video.IVideoEffect;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class ALambdaS212S1100000_36 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(C1812490x9o c1812490x9o, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1812490x9o;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(C1848050y5A c1848050y5A, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1848050y5A;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(XrCallingCoreImpl xrCallingCoreImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrCallingCoreImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(AvCallPanelContainer avCallPanelContainer, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = avCallPanelContainer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(AvCallViewDelegate avCallViewDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = avCallViewDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(XrAvCallManager xrAvCallManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrAvCallManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(ICalleeBusyChecker.InFormatLiveRoom inFormatLiveRoom, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inFormatLiveRoom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(ICalleeBusyChecker.InFormatVoiceChatRoom inFormatVoiceChatRoom, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inFormatVoiceChatRoom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(ICalleeBusyChecker.InLivingRoom inLivingRoom, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = inLivingRoom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(ICalleeBusyChecker.OnVoipCall onVoipCall, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = onVoipCall;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(GroupInvitePasswordV2Helper groupInvitePasswordV2Helper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = groupInvitePasswordV2Helper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(OtherPublicGroupActivity otherPublicGroupActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = otherPublicGroupActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(String str, InterfaceC1817040xH9 interfaceC1817040xH9, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC1817040xH9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(String str, XrCallingCoreImpl xrCallingCoreImpl, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = xrCallingCoreImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS212S1100000_36(String str, String str2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS212S1100000_36(List list, List<C1857650yKe> list2, String str) {
        super(0);
        this.$t = str;
        this.l1 = list;
        this.s0 = list2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ((XrRoomInfo) aLambdaS212S1100000_36.l1).LJJIJLIJ(aLambdaS212S1100000_36.s0, VoipStatus.ACCEPTED);
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS212S1100000_36.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ((GroupInvitePasswordV2Helper) aLambdaS212S1100000_36.l1).LIZLLL(aLambdaS212S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        DuxToast.showText((Context) aLambdaS212S1100000_36.l1, aLambdaS212S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        DuxToast.showText((Context) aLambdaS212S1100000_36.l1, aLambdaS212S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$26(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS212S1100000_36.s0);
    }

    public static final Object invoke$27(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS212S1100000_36.s0);
    }

    public static final Object invoke$30(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        return super/*android.app.Activity*/.getSystemService(aLambdaS212S1100000_36.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ((XrRoomInfo) aLambdaS212S1100000_36.l1).LJJIJLIJ(aLambdaS212S1100000_36.s0, VoipStatus.ACCEPTED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        C1822620xQ9.LJFF(300L, new ALambdaS212S1100000_36((AvCallViewDelegate) aLambdaS212S1100000_36.l1, aLambdaS212S1100000_36.s0, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        IXrFeedShareEventCallback iXrFeedShareEventCallbackLJJ;
        InterfaceC1822590xQ6 interfaceC1822590xQ6 = ((XrAvCallActivity) aLambdaS212S1100000_36.l1).a;
        if (interfaceC1822590xQ6 != null && (iXrFeedShareEventCallbackLJJ = interfaceC1822590xQ6.LJJ()) != null) {
            iXrFeedShareEventCallbackLJJ.onFeedShareDebugInfoShow(aLambdaS212S1100000_36.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        String strLIZ;
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            strLIZ = interfaceC1817040xH9LJ.LIZ();
        } else {
            strLIZ = null;
        }
        if (!Intrinsics.areEqual(strLIZ, aLambdaS212S1100000_36.s0)) {
            ((Function0) aLambdaS212S1100000_36.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ICalleeBusyChecker.OnVoipCall onVoipCall = (ICalleeBusyChecker.OnVoipCall) aLambdaS212S1100000_36.l1;
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        onVoipCall.getClass();
        C1824500xTB.LIZ("busy_answer_double_confirm_popup_show", xrRoomInfoLIZJ, C1817110xHG.LIZJ(aLambdaS212S1100000_36.s0), new Pair[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        C1848050y5A c1848050y5A = (C1848050y5A) aLambdaS212S1100000_36.l1;
        String str = aLambdaS212S1100000_36.s0;
        c1848050y5A.getClass();
        Intrinsics.checkNotNullExpressionValue(Task.call(new ACallableS21S1100000_36(c1848050y5A, str, 4)), "call(...)");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        C0P0B c0p0b;
        IVideoEffect iVideoEffectLIZJ;
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS212S1100000_36.l1).f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null && (iVideoEffectLIZJ = c0p0b.LIZJ()) != null) {
            iVideoEffectLIZJ.setColorFilter(aLambdaS212S1100000_36.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        TextView textView = ((AvCallPanelContainer) aLambdaS212S1100000_36.l1).LJJI;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoStatusTextView");
            textView = null;
        }
        textView.setText(aLambdaS212S1100000_36.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        C1812490x9o c1812490x9o = (C1812490x9o) aLambdaS212S1100000_36.l1;
        String effectId = aLambdaS212S1100000_36.s0;
        c1812490x9o.getClass();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        C1812130x9E.LIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        InterfaceC1811550x8I interfaceC1811550x8ILJJJ = ((AvCallViewDelegate) aLambdaS212S1100000_36.l1).LJJJ();
        if (interfaceC1811550x8ILJJJ != null) {
            interfaceC1811550x8ILJJJ.onFeedShareDebugInfoShow(aLambdaS212S1100000_36.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        XrtcImProxyImpl xrtcImProxyImplLJIIIZ;
        IXrtcHostService iXrtcHostServiceLJIJJLI = XrtcHostServiceImpl.LJIJJLI();
        if (iXrtcHostServiceLJIJJLI != null && (xrtcImProxyImplLJIIIZ = iXrtcHostServiceLJIJJLI.LJIIIZ()) != null) {
            xrtcImProxyImplLJIIIZ.LJIIIIZZ(((AvCallViewDelegate) aLambdaS212S1100000_36.l1).a, 0, null, aLambdaS212S1100000_36.s0, "feed_share_back_flow_follow_action", "feed_share_back_flow_follow_action");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        String strLJIIZILJ;
        XrFusionTextureViewController xrFusionTextureViewController;
        XrRoomInfo xrRoomInfo;
        XrFusionTextureViewController xrFusionTextureViewController2 = (XrFusionTextureViewController) aLambdaS212S1100000_36.l1;
        if (xrFusionTextureViewController2 != null && (xrRoomInfo = xrFusionTextureViewController2.LIZ) != null) {
            strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        if (TextUtils.equals(strLJIIZILJ, aLambdaS212S1100000_36.s0) && (xrFusionTextureViewController = (XrFusionTextureViewController) aLambdaS212S1100000_36.l1) != null) {
            xrFusionTextureViewController.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        String strLJIIZILJ;
        XrFusionTextureViewController xrFusionTextureViewControllerLJIILL;
        XrRoomInfo xrRoomInfo;
        XrFusionTextureViewController xrFusionTextureViewControllerLJIILL2 = ((XrBaseManager) aLambdaS212S1100000_36.l1).LJIILL();
        if (xrFusionTextureViewControllerLJIILL2 != null && (xrRoomInfo = xrFusionTextureViewControllerLJIILL2.LIZ) != null) {
            strLJIIZILJ = xrRoomInfo.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        if (TextUtils.equals(strLJIIZILJ, aLambdaS212S1100000_36.s0) && (xrFusionTextureViewControllerLJIILL = ((XrBaseManager) aLambdaS212S1100000_36.l1).LJIILL()) != null) {
            xrFusionTextureViewControllerLJIILL.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        C1816960xH1 c1816960xH1LJIJ;
        XrRoomInfo xrRoomInfo = ((XrAvCallManager) aLambdaS212S1100000_36.l1).c;
        if (xrRoomInfo != null && (c1816960xH1LJIJ = xrRoomInfo.LJIJ()) != null) {
            C1816960xH1.LIZLLL(c1816960xH1LJIJ, new ALambdaS161S1100000_36((XrAvCallManager) aLambdaS212S1100000_36.l1, aLambdaS212S1100000_36.s0, 1), 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        int iLJJIJIL;
        IXRLiveCore iXRLiveCore = ((XrAvCallManager) aLambdaS212S1100000_36.l1).e;
        if (iXRLiveCore != null) {
            String str = aLambdaS212S1100000_36.s0;
            XrFeedShareSceneManager.a.getClass();
            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
            if (xrFeedShareLocalInfo != null) {
                iLJJIJIL = xrFeedShareLocalInfo.LJIIJJI;
            } else {
                iLJJIJIL = ((IXrConfigFetchApi) ((XrAvCallManager) aLambdaS212S1100000_36.l1).n.getValue()).LJJIJIL();
            }
            iXRLiveCore.setRemoteAudioPlaybackVolume(str, iLJJIJIL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        int iLJJIJIL;
        XrGameSceneManager xrGameSceneManagerLJIJJLI;
        XrAvCallManager xrAvCallManager = (XrAvCallManager) aLambdaS212S1100000_36.l1;
        IXRLiveCore iXRLiveCore = xrAvCallManager.e;
        if (iXRLiveCore != null) {
            String str = aLambdaS212S1100000_36.s0;
            XrRoomInfo xrRoomInfo = xrAvCallManager.c;
            if (xrRoomInfo != null && (xrGameSceneManagerLJIJJLI = xrRoomInfo.LJIJJLI()) != null) {
                iLJJIJIL = xrGameSceneManagerLJIJJLI.LJIIJJI;
            } else {
                iLJJIJIL = ((IXrConfigFetchApi) ((XrAvCallManager) aLambdaS212S1100000_36.l1).n.getValue()).LJJIJIL();
            }
            iXRLiveCore.setRemoteAudioPlaybackVolume(str, iLJJIJIL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        if (XrFeedShareSceneManager.i != null && (xrRoomInfo = XrFeedShareSceneManager.b) != null && (xrEvnModel = xrRoomInfo.LJI) != null && !xrEvnModel.isFeedShareFloatWindow()) {
            IXrFeedShareEventCallback iXrFeedShareEventCallback = XrFeedShareSceneManager.i;
            if (iXrFeedShareEventCallback != null) {
                iXrFeedShareEventCallback.switchToFloat(aLambdaS212S1100000_36.s0);
            }
        } else {
            ((InterfaceC1817040xH9) aLambdaS212S1100000_36.l1).LJIIIIZZ(XQContextImpl.LJIIIIZZ().LJ(), 0, null, aLambdaS212S1100000_36.s0, "feed_share_back_flow_follow_action", "feed_share_back_flow_follow_action");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ICalleeBusyChecker.InFormatLiveRoom inFormatLiveRoom = (ICalleeBusyChecker.InFormatLiveRoom) aLambdaS212S1100000_36.l1;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inFormatLiveRoom.LIZIZ("busy_answer_double_confirm_popup_show", null, C1817110xHG.LIZJ(aLambdaS212S1100000_36.s0), TuplesKt.to("before_media_type", "format_live"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ICalleeBusyChecker.InFormatVoiceChatRoom inFormatVoiceChatRoom = (ICalleeBusyChecker.InFormatVoiceChatRoom) aLambdaS212S1100000_36.l1;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inFormatVoiceChatRoom.LIZIZ("busy_answer_double_confirm_popup_show", null, C1817110xHG.LIZJ(aLambdaS212S1100000_36.s0), TuplesKt.to("before_media_type", "format_voice_chat"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        ICalleeBusyChecker.InLivingRoom inLivingRoom = (ICalleeBusyChecker.InLivingRoom) aLambdaS212S1100000_36.l1;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        inLivingRoom.LIZIZ("busy_answer_double_confirm_popup_show", null, C1817110xHG.LIZJ(aLambdaS212S1100000_36.s0), TuplesKt.to("before_media_type", "living"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        if (C1860880yPr.LIZ[((FastMediaState) aLambdaS212S1100000_36.l1).LIZ().ordinal()] == 1) {
            C0FSQ.LIZIZ(aLambdaS212S1100000_36.s0);
        } else {
            C0FSQ.LIZJ(aLambdaS212S1100000_36.s0, ((FastMediaState) aLambdaS212S1100000_36.l1).LIZ().toString());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS212S1100000_36 aLambdaS212S1100000_36) {
        C0P0B c0p0b;
        IVideoEffect iVideoEffectLIZJ;
        C1824140xSb c1824140xSb = ((XrCallingCoreImpl) aLambdaS212S1100000_36.l1).f7374m;
        if (c1824140xSb != null && (c0p0b = c1824140xSb.LIZ) != null && (iVideoEffectLIZJ = c0p0b.LIZJ()) != null) {
            iVideoEffectLIZJ.applyStickerEffect(aLambdaS212S1100000_36.s0);
        }
        ((XrCallingCoreImpl) aLambdaS212S1100000_36.l1).G = aLambdaS212S1100000_36.s0;
        if (((Boolean) XrMirrorCameraTypeExp.LIZ.getValue()).booleanValue()) {
            XrCallingCoreImpl xrCallingCoreImpl = (XrCallingCoreImpl) aLambdaS212S1100000_36.l1;
            xrCallingCoreImpl.LJJIIJ("setSticker", xrCallingCoreImpl.isFrontCamera());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS212S1100000_36 aLambdaS212S1100000_36) throws JSONException {
        SessionCacheManager sessionCacheManager = SessionCacheManager.LIZ;
        List listSubList = (List) aLambdaS212S1100000_36.l1;
        String str = aLambdaS212S1100000_36.s0;
        sessionCacheManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveSpSessionRips with item size = ");
        sb.append(listSubList.size());
        IMLog.i("ripsSession/snapshot", StringBuilderCache.release(sb));
        if (!listSubList.isEmpty()) {
            int i = AbTestSessionFoldExp.LIZJ;
            if (listSubList.size() > i) {
                listSubList = listSubList.subList(0, i);
            }
            int size = listSubList.size();
            String[] strArr = new String[size];
            int size2 = listSubList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C1857650yKe c1857650yKe = (C1857650yKe) listSubList.get(i2);
                String str2 = c1857650yKe.LIZ;
                int i3 = c1857650yKe.LIZIZ;
                InterfaceC1857730yKm interfaceC1857730yKm = c1857650yKe.LIZLLL;
                long j = c1857650yKe.LIZJ;
                try {
                    String strLJIIJJI = GsonUtil.LJIIJJI(interfaceC1857730yKm);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("session_id", str2);
                    jSONObject.put("session_type", i3);
                    jSONObject.put("session_order", j);
                    jSONObject.put("session_content", strLJIIJJI);
                    strArr[i2] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.co.ses1", "saspsesrip", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("rips saveSession Exception = ");
                    sb2.append(e.getMessage());
                    sb2.append(" hint = ");
                    sb2.append(interfaceC1857730yKm.getContent());
                    IMLog.LIZJ(StringBuilderCache.release(sb2));
                    C559630LqQ.LJI(e, false, false, 10);
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("rips addCache one cost ");
                sb3.append(jElapsedRealtime2);
                sb3.append("ms sessionType:");
                sb3.append(i3);
                IMLog.LIZ(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("rips saveSession size = ");
            sb4.append(size);
            sb4.append(", key is ");
            sb4.append(str);
            IMLog.i("ripsSession/snapshot", StringBuilderCache.release(sb4));
            C1754050vdY.LJ().LIZ.storeStringArray(str, strArr);
        } else {
            C1754050vdY.LJ().LIZ.storeStringArray(str, new String[]{""});
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(XrFusionTextureViewController xrFusionTextureViewController, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrFusionTextureViewController;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(XrAvCallActivity xrAvCallActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrAvCallActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(SelfFansGroupActivity selfFansGroupActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = selfFansGroupActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(FastMediaState fastMediaState, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = fastMediaState;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(PublicGroupCreateActivity publicGroupCreateActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = publicGroupCreateActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(XrRoomInfo xrRoomInfo, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrRoomInfo;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(XrBaseManager xrBaseManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = xrBaseManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS212S1100000_36(ImBaseSearchActivity imBaseSearchActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = imBaseSearchActivity;
        this.s0 = str;
    }
}
