package kotlin.jvm.internal;

import X.C0ISZ;
import X.C0PBD;
import X.C12M5;
import X.C1428350nAE;
import X.C1465310o7q;
import X.C1468430oCs;
import X.C2526409oR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1462520o3L;
import X.InterfaceC1478430oT0;
import X.InterfaceC644650PAe;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS29S0000100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0000100_30(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS29S0000100_30.j0;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJL(j, th);
        ALogger.e(" PreviewVideoTalkRoom", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) throws JSONException {
        JSONObject metric = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metric, "$this$metric");
        metric.put("duration", aLambdaS29S0000100_30.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) throws JSONException {
        JSONObject metric = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metric, "$this$metric");
        metric.put("duration", aLambdaS29S0000100_30.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) throws JSONException {
        JSONObject metric = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metric, "$this$metric");
        metric.put("duration", aLambdaS29S0000100_30.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZJ(new ALambdaS29S0000100_30(aLambdaS29S0000100_30.j0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) throws JSONException {
        JSONObject metric = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(metric, "$this$metric");
        metric.put("game_duration_for_black_screen", aLambdaS29S0000100_30.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) throws JSONException {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LJ.put("launch_time_for_audience_perceived", aLambdaS29S0000100_30.j0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) {
        String str;
        InterfaceC1478430oT0 size = (InterfaceC1478430oT0) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        if (aLambdaS29S0000100_30.j0 > 99999999) {
            str = "亿";
        } else {
            str = "万";
        }
        size.append(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) {
        C0PBD linkMicGameFullLinkMonitor;
        InterfaceC644650PAe linkMicGameTraceUtils;
        InterfaceC1462520o3L linkMicGameLogUtils;
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C1465310o7q.LJIIIIZZ("XplayGamePlugin", "on game_start fail", th);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicGameLogUtils = iInteractService.getLinkMicGameLogUtils()) != null) {
            linkMicGameLogUtils.LIZLLL("game_start_failed", Integer.valueOf(C1428350nAE.LIZ(th)).toString(), ErrorUtilsKt.errorMsg(th), false);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (linkMicGameTraceUtils = iInteractService2.getLinkMicGameTraceUtils()) != null) {
            int iLIZ = C1428350nAE.LIZ(th);
            String strErrorMsg = ErrorUtilsKt.errorMsg(th);
            if (strErrorMsg == null) {
                strErrorMsg = "";
            }
            linkMicGameTraceUtils.LIZ(iLIZ, "game_start_api", strErrorMsg, true);
        }
        IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService3 != null && (linkMicGameFullLinkMonitor = iInteractService3.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZJ(LinkMonitorData.StartDanmuGameApi, System.currentTimeMillis() - aLambdaS29S0000100_30.j0, th, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS29S0000100_30 aLambdaS29S0000100_30, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        C0PBD linkMicGameFullLinkMonitor;
        InterfaceC644650PAe linkMicGameTraceUtils;
        C12M5 c12m5 = (C12M5) obj;
        C1465310o7q.LJFF("XplayGamePlugin", "on game_start success");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicGameTraceUtils = iInteractService.getLinkMicGameTraceUtils()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logId: ");
            sb.append(c12m5.logId);
            sb.append(", response: ");
            sb.append(c12m5.LIZJ);
            linkMicGameTraceUtils.LIZ(0, "game_start_api", StringBuilderCache.release(sb), true);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (linkMicGameFullLinkMonitor = iInteractService2.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZIZ(LinkMonitorData.StartDanmuGameApi, System.currentTimeMillis() - aLambdaS29S0000100_30.j0, c12m5.logId, null);
        }
        RxBus.LIZJ().LIZ(new C0ISZ(((C2526409oR) c12m5.LIZJ).b));
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtHl1 = interactGameContextLIZJ.hl1()) != null) {
            interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }
}
