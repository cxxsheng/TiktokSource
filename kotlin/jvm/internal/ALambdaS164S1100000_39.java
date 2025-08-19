package kotlin.jvm.internal;

import X.C0E48;
import X.C0E49;
import X.C0OY9;
import X.C0OYD;
import X.C124M;
import X.C12A0;
import X.C12CK;
import X.C19599911fW;
import X.C19600011fX;
import X.C19610911hI;
import X.C19676411rr;
import X.C19679511sM;
import X.C19713611xr;
import X.C19720011yt;
import X.C197320121z;
import X.C197347123a;
import X.C197348123b;
import X.C197407125i;
import X.C197514129l;
import X.C197524129v;
import X.C19759412Cn;
import X.C19776212Iz;
import X.C19886912ki;
import X.C19887812kr;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC19608711gw;
import X.InterfaceC19642211mL;
import X.InterfaceC197421125w;
import X.InterfaceC19884712kM;
import Y.AFunctionS471S0100000_39;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.exception.ApiException;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.interactionplay.InteractionPlayEntranceLayerWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.mapplay.MapPlayEntranceEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.mapplay.MapPlayEntranceLayerWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget;
import com.bytedance.android.gamecp.business.monitorlink.MonitorData;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.user.IUser;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.api.LoginStatus;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.gamecp.cloudgame_impl.download.RequestStage;
import com.bytedance.gamecp.cloudgame_impl.helper.GamePackageScriptHelper;
import com.bytedance.gamecp.cloudgame_impl.provider.LiveEnvProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.RtcConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import io.reactivex.ObservableSource;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS164S1100000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(C197320121z c197320121z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c197320121z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(C19887812kr c19887812kr, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c19887812kr;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(CommentReplyListView commentReplyListView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentReplyListView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(InteractionPlayEntranceLayerWidget interactionPlayEntranceLayerWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactionPlayEntranceLayerWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(MapPlayEntranceEffect mapPlayEntranceEffect, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mapPlayEntranceEffect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(MonitorData monitorData, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = monitorData;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = sCXRenderProcessIpcProviderImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(String str, LiveEnvProvider liveEnvProvider, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = liveEnvProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(String str, CGCoreMonitor cGCoreMonitor, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = cGCoreMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS164S1100000_39(String str, String str2, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        ((OtherAnchor) aLambdaS164S1100000_39.l1).LJJJJI(aLambdaS164S1100000_39.s0, "promote_icon");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        InteractionPlayEntranceEffect interactionPlayEntranceEffect = (InteractionPlayEntranceEffect) aLambdaS164S1100000_39.l1;
        String str = aLambdaS164S1100000_39.s0;
        interactionPlayEntranceEffect.getClass();
        HostProxy.getHostService().getHostAction().smartRouterJump(interactionPlayEntranceEffect.e, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) throws JSONException {
        JSONObject JSONObjectEnvPair = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(JSONObjectEnvPair, "$this$JSONObjectEnvPair");
        JSONObjectEnvPair.putOpt(aLambdaS164S1100000_39.s0, (JSONObject) aLambdaS164S1100000_39.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        LoginType loginType = (LoginType) obj;
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        ((Function1) aLambdaS164S1100000_39.l1).invoke(loginType);
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS164S1100000_39.s0);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("end_login", null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((SCXRenderProcessIpcProviderImpl) aLambdaS164S1100000_39.l1).LJIIL.LIZIZ(new JSONObject(aLambdaS164S1100000_39.s0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        MapPlayEntranceEffect mapPlayEntranceEffect = (MapPlayEntranceEffect) aLambdaS164S1100000_39.l1;
        String str = aLambdaS164S1100000_39.s0;
        mapPlayEntranceEffect.getClass();
        HostProxy.getHostService().getHostAction().smartRouterJump(mapPlayEntranceEffect.e, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((TeamPlayEntranceLayerWidget) aLambdaS164S1100000_39.l1).Lh(aLambdaS164S1100000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        C0E48 ecUploadImageResponse = (C0E48) obj;
        Intrinsics.checkNotNullParameter(ecUploadImageResponse, "ecUploadImageResponse");
        final String str = null;
        if (ecUploadImageResponse.statusCode != 0) {
            return null;
        }
        final String str2 = ((C19887812kr) aLambdaS164S1100000_39.l1).LJFF;
        C0E49 c0e49 = ecUploadImageResponse.a;
        if (c0e49 != null) {
            str = c0e49.LIZ;
        }
        final String str3 = aLambdaS164S1100000_39.s0;
        String str4 = C0OY9.LIZ;
        final String strLIZ = C0OY9.LIZ(C0OYD.LJJII);
        return C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C19886912ki>() { // from class: X.12kh
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C19886912ki> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("op_type", "2"));
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str2));
                filterNullArrayList.add(C19884912kO.LIZ("screenshot", str));
                filterNullArrayList.add(C19884912kO.LIZ("timestamp", str3));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(strLIZ, filterNullArrayList), C19886912ki.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        String str;
        C19759412Cn c19759412Cn = (C19759412Cn) obj;
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS164S1100000_39.s0);
        if (c124mLIZJ != null) {
            Integer numValueOf = Integer.valueOf(c19759412Cn.LIZ);
            RequestError requestError = c19759412Cn.LJ;
            if (requestError != null) {
                str = requestError.message;
            } else {
                str = null;
            }
            c124mLIZJ.LJJIII("login_tencent_cg_game", null, str, numValueOf);
        }
        ((Function2) aLambdaS164S1100000_39.l1).invoke(Boolean.TRUE, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        String str = ((GamePackageScriptHelper) aLambdaS164S1100000_39.l1).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchGameScriptConfig error, gameid: ");
        sb.append(aLambdaS164S1100000_39.s0);
        sb.append(", cause: ");
        sb.append((Throwable) obj);
        C197347123a.LIZ(str, StringBuilderCache.release(sb));
        ((GamePackageScriptHelper) aLambdaS164S1100000_39.l1).f.onNext(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        if (Intrinsics.areEqual(aLambdaS164S1100000_39.s0, String.valueOf(((C19600011fX) obj).LIZ))) {
            InterfaceC197421125w interfaceC197421125w = ((LiveEnvProvider) aLambdaS164S1100000_39.l1).a;
            if (interfaceC197421125w != null) {
                interfaceC197421125w.LJIJ(RtcConfigProvider.class);
            }
            ((LiveEnvProvider) aLambdaS164S1100000_39.l1).c = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((InteractionPlayEntranceLayerWidget) aLambdaS164S1100000_39.l1).sendIntent(new C19676411rr(aLambdaS164S1100000_39.s0));
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        if (Intrinsics.areEqual(aLambdaS164S1100000_39.s0, String.valueOf(((C19599911fW) obj).LIZ))) {
            InterfaceC197421125w interfaceC197421125w = ((LiveEnvProvider) aLambdaS164S1100000_39.l1).a;
            if (interfaceC197421125w != null) {
                interfaceC197421125w.LJII(RtcConfigProvider.class);
            }
            ((LiveEnvProvider) aLambdaS164S1100000_39.l1).c = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        ((InteractionPlayEntranceLayerWidget) aLambdaS164S1100000_39.l1).sendIntent(new C19676411rr(aLambdaS164S1100000_39.s0));
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        String strAppendOrReplaceData;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        MapPlayEntranceLayerWidget mapPlayEntranceLayerWidget = (MapPlayEntranceLayerWidget) aLambdaS164S1100000_39.l1;
        String str = aLambdaS164S1100000_39.s0;
        mapPlayEntranceLayerWidget.getClass();
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null && (strAppendOrReplaceData = iGameCpCloudGameService.appendOrReplaceData(str, "enter_method", "promote_detail")) != null) {
            str = strAppendOrReplaceData;
        }
        mapPlayEntranceLayerWidget.sendIntent(new C19679511sM(str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        String strAppendOrReplaceData;
        View throttleClick = (View) obj;
        Intrinsics.checkNotNullParameter(throttleClick, "$this$throttleClick");
        MapPlayEntranceLayerWidget mapPlayEntranceLayerWidget = (MapPlayEntranceLayerWidget) aLambdaS164S1100000_39.l1;
        String str = aLambdaS164S1100000_39.s0;
        mapPlayEntranceLayerWidget.getClass();
        IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
        if (iGameCpCloudGameService != null && (strAppendOrReplaceData = iGameCpCloudGameService.appendOrReplaceData(str, "enter_method", "promote_detail")) != null) {
            str = strAppendOrReplaceData;
        }
        mapPlayEntranceLayerWidget.sendIntent(new C19679511sM(str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        Throwable th = (Throwable) obj;
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS164S1100000_39.s0);
        if (c124mLIZJ != null) {
            Intrinsics.checkNotNull(th);
            c124mLIZJ.LJJIII("login_tencent_cg_game", null, C19713611xr.LIZIZ(th), Integer.valueOf(C19713611xr.LIZ(th)));
        }
        Function2 function2 = (Function2) aLambdaS164S1100000_39.l1;
        Boolean bool = Boolean.FALSE;
        StringBuilder sb = StringBuilderCache.get();
        Intrinsics.checkNotNull(th);
        sb.append(C19713611xr.LIZ(th));
        sb.append(" -> ");
        sb.append(C19713611xr.LIZIZ(th));
        function2.invoke(bool, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        Throwable th = (Throwable) obj;
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS164S1100000_39.s0);
        if (c124mLIZJ != null) {
            Intrinsics.checkNotNull(th);
            c124mLIZJ.LJJIII("request_login_info_result", MapsKt__MapsKt.mutableMapOf(new Pair("login_status", String.valueOf(LoginStatus.UNKNOWN.getStatus())), new Pair("is_auth", "false"), new Pair("log_id", C19713611xr.LIZJ(th))), C19713611xr.LIZIZ(th), Integer.valueOf(C19713611xr.LIZ(th)));
        }
        Function2 function2 = (Function2) aLambdaS164S1100000_39.l1;
        LoginFailErrorType loginFailErrorType = LoginFailErrorType.LOGIN_STATUS_REQ_FAIL;
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134c6);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        function2.invoke(loginFailErrorType, strLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C197320121z c197320121z = (C197320121z) aLambdaS164S1100000_39.l1;
        c197320121z.LIZ();
        c197320121z.LIZJ.postValue(null);
        c197320121z.LIZIZ.postValue(null);
        if (c197320121z.LIZLLL.getValue() != null) {
            c197320121z.LIZLLL.onComplete();
            BehaviorSubject<C19720011yt> behaviorSubjectCreate = BehaviorSubject.create();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
            c197320121z.LIZLLL = behaviorSubjectCreate;
        }
        C197320121z c197320121z2 = (C197320121z) aLambdaS164S1100000_39.l1;
        RequestStage requestStage = RequestStage.REQUESTING;
        c197320121z2.getClass();
        Intrinsics.checkNotNullParameter(requestStage, "<set-?>");
        c197320121z2.LJ = requestStage;
        C197320121z c197320121z3 = (C197320121z) aLambdaS164S1100000_39.l1;
        String gameId = aLambdaS164S1100000_39.s0;
        c197320121z3.getClass();
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        ObservableSource map = ((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).getUnifiedGameId(gameId).map(new AFunctionS471S0100000_39((Function1) new ALambdaS923S0100000_39(c197320121z3, 383), 14));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        Integer num;
        C197514129l rsp = (C197514129l) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        GamePackageScriptHelper gamePackageScriptHelper = (GamePackageScriptHelper) aLambdaS164S1100000_39.l1;
        String str = aLambdaS164S1100000_39.s0;
        List<C197524129v> list = rsp.LIZ;
        if (list == null) {
            gamePackageScriptHelper.getClass();
            return null;
        }
        gamePackageScriptHelper.e.onNext(list);
        C12A0 c12a0 = new C12A0();
        for (C197524129v c197524129v : list) {
            String str2 = c197524129v.LIZIZ;
            if (str2 != null && (num = c197524129v.LIZ) != null && num.intValue() == 1) {
                try {
                    c12a0.LIZ = (List) C19776212Iz.LIZJ.fromJson(str2, new TypeToken<List<Object>>() { // from class: X.089V
                    }.getType());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.g.cl.h.gam170", "pascr2rul1", "java/lang/Exception", ProfileManager.VERSION);
                    String str3 = gamePackageScriptHelper.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download show script, parse json error, gameid: ");
                    sb.append(str);
                    sb.append(", cause: ");
                    sb.append(e);
                    C197347123a.LIZ(str3, StringBuilderCache.release(sb));
                }
            }
        }
        return c12a0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) throws JSONException {
        JSONObject category = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(category, "category");
        category.put("status", 0);
        category.put("error_code", 0);
        category.put("error_msg", aLambdaS164S1100000_39.s0);
        category.put("relaunch_reason", aLambdaS164S1100000_39.s0);
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitor.LIZ("ttlive_cg_relaunch_v2", C197407125i.f4001m, C197407125i.n, category, jSONObject, new JSONObject());
        C197407125i c197407125i = ((CGCoreMonitor) aLambdaS164S1100000_39.l1).a;
        String str = aLambdaS164S1100000_39.s0;
        JSONObject jSONObject2 = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject2.put("relaunch_reason", aLambdaS164S1100000_39.s0));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.CGCoreMonitor$monitorReLaunchAfterXplayInjected$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("boot", "relaunch_v2", null, str, jSONObject, jSONObject2);
        C197347123a.LIZLLL("CGCoreMonitor", "ttlive_cg_relaunch_v2: " + category);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        if ((th instanceof CustomApiServerException) && ((ApiException) th).getErrorCode() == 4014034) {
            ToastUtil.LIZ(R.string.__res_0x7f1198bc);
        } else {
            ToastUtil.LIZ(R.string.__res_0x7f1198bb);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(th);
        GameCPLogger.LIZIZ("queryGameAccountInfo", StringBuilderCache.release(sb));
        JSONObject jSONObjectLIZLLL = ((PropDetailPresenter) aLambdaS164S1100000_39.l1).LIZLLL();
        Intrinsics.checkNotNull(th);
        jSONObjectLIZLLL.put("error_code", C19713611xr.LIZ(th));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("guid", aLambdaS164S1100000_39.s0);
        C19610911hI.LIZJ(1323, jSONObjectLIZLLL, jSONObject);
        InterfaceC19608711gw interfaceC19608711gw = ((PropDetailPresenter) aLambdaS164S1100000_39.l1).LIZIZ;
        if (interfaceC19608711gw != null) {
            interfaceC19608711gw.onGameAccountInfoGet(null, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS164S1100000_39 aLambdaS164S1100000_39, Object obj) {
        boolean z;
        TextView textView;
        CommentReplyDetail commentReplyDetailLLLLIL;
        ArrayList<CommentReplyDetail> arrayList;
        IUser currentUser;
        User user;
        InterfaceC19642211mL interfaceC19642211mLUser;
        String replyId = (String) obj;
        Intrinsics.checkNotNullParameter(replyId, "replyId");
        if (!TextUtils.isEmpty(replyId)) {
            CommentReplyDetail commentReplyDetail = new CommentReplyDetail();
            commentReplyDetail.a = 1;
            ReplyInfo replyInfo = new ReplyInfo();
            commentReplyDetail.k = replyInfo;
            replyInfo.a = replyId;
            replyInfo.d = 1L;
            replyInfo.c = ((CommentReplyListView) aLambdaS164S1100000_39.l1).h;
            replyInfo.i = aLambdaS164S1100000_39.s0;
            replyInfo.p = Boolean.TRUE;
            replyInfo.j = System.currentTimeMillis() / 1000;
            ReplyInfo replyInfo2 = commentReplyDetail.k;
            if (replyInfo2 != null) {
                IHostUserService userService = HostProxy.getHostService().getUserService();
                if (userService != null && (interfaceC19642211mLUser = userService.user()) != null) {
                    currentUser = interfaceC19642211mLUser.getCurrentUser();
                } else {
                    currentUser = null;
                }
                if (currentUser instanceof User) {
                    user = (User) currentUser;
                } else {
                    user = null;
                }
                replyInfo2.e = user;
            }
            ReplyInfo replyInfo3 = commentReplyDetail.k;
            if (replyInfo3 != null) {
                replyInfo3.b = ((CommentReplyListView) aLambdaS164S1100000_39.l1).g;
            }
            ArrayList arrayList2 = new ArrayList();
            CommentReplyListAdapter commentReplyListAdapter = ((CommentReplyListView) aLambdaS164S1100000_39.l1).d;
            if (commentReplyListAdapter != null && (arrayList = commentReplyListAdapter.c) != null && (!arrayList.isEmpty())) {
                arrayList2.addAll(arrayList);
            }
            if (((CommentReplyDetail) arrayList2.get(1)).a == 3) {
                z = true;
            } else {
                z = false;
            }
            CommentReplyDetail commentReplyDetail2 = new CommentReplyDetail();
            commentReplyDetail2.a = 3;
            CommentReplyListView commentReplyListView = (CommentReplyListView) aLambdaS164S1100000_39.l1;
            long j = commentReplyListView.o + 1;
            commentReplyListView.o = j;
            commentReplyDetail2.c = j;
            if (!z) {
                int size = arrayList2.size() - 1;
                CommentReplyListAdapter commentReplyListAdapter2 = ((CommentReplyListView) aLambdaS164S1100000_39.l1).d;
                if (commentReplyListAdapter2 != null && (commentReplyDetailLLLLIL = commentReplyListAdapter2.LLLLIL(size)) != null) {
                    commentReplyDetailLLLLIL.i = true;
                    arrayList2.remove(size);
                    arrayList2.add(size, commentReplyDetailLLLLIL);
                }
                arrayList2.add(1, commentReplyDetail2);
            } else {
                arrayList2.set(1, commentReplyDetail2);
            }
            View view = ((CommentReplyListView) aLambdaS164S1100000_39.l1).e;
            if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1zo_res_0x7f0ab5cb)) != null) {
                textView.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f11984b, Long.valueOf(commentReplyDetail2.c)));
            }
            arrayList2.add(2, commentReplyDetail);
            CommentReplyListAdapter commentReplyListAdapter3 = ((CommentReplyListView) aLambdaS164S1100000_39.l1).d;
            if (commentReplyListAdapter3 != null) {
                commentReplyListAdapter3.LLLLLJIL(arrayList2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, android.app.Dialog] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$21(kotlin.jvm.internal.ALambdaS164S1100000_39 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS164S1100000_39.invoke$21(kotlin.jvm.internal.ALambdaS164S1100000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS164S1100000_39 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS164S1100000_39.invoke$8(kotlin.jvm.internal.ALambdaS164S1100000_39, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS164S1100000_39(Function1 function1, Function1<? super LoginType, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(GamePackageScriptHelper gamePackageScriptHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = gamePackageScriptHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(CGEnjoyPlayProvider cGEnjoyPlayProvider, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = cGEnjoyPlayProvider;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(MapPlayEntranceLayerWidget mapPlayEntranceLayerWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mapPlayEntranceLayerWidget;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(InteractionPlayEntranceEffect interactionPlayEntranceEffect, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactionPlayEntranceEffect;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(PropDetailPresenter propDetailPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = propDetailPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(OtherAnchor otherAnchor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = otherAnchor;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S1100000_39(TeamPlayEntranceLayerWidget teamPlayEntranceLayerWidget, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = teamPlayEntranceLayerWidget;
        this.s0 = str;
    }
}
