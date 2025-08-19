package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0CH5;
import X.C0CH6;
import X.C12M5;
import X.InterfaceC1485280oe3;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS14S0000100_6 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS14S0000100_6(long j, int i) {
        super(1);
        this.$t = i;
        this.j0 = j;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS14S0000100_6.j0;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJZLJL(j, th);
        ALogger.w("video_talk", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS14S0000100_6.j0;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJZLJL(j, th);
        if (!LinkPanelUtilKt.LJIIJJI()) {
            str = "video_talk";
        } else {
            str = "voice_chat";
        }
        ALogger.w(str, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        System.currentTimeMillis();
        String logId = ((C12M5) obj).logId;
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        Intrinsics.checkNotNullParameter(logId, "logId");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJI(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "rtc_callback", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS14S0000100_6.j0;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJZLJL(j, th);
        ALogger.w("video_talk", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "apply_stash_failed", ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "apply_stash_failed", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS14S0000100_6.j0;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJZLJL(j, th);
        ALogger.w("video_talk", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "live_end", ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "live_end", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        String str;
        C12M5 c12m5 = (C12M5) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS14S0000100_6.j0;
        if (c12m5 == null || (str = c12m5.logId) == null) {
            str = "";
        }
        InteractLinkFullLinkMonitor.LJIL(jCurrentTimeMillis, "optimize_first_enter_in_list", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "video_guest_widget_destroy", ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "video_guest_widget_destroy", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "voice_guest_widget_destroy", ((C12M5) obj).logId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - aLambdaS14S0000100_6.j0, "voice_guest_widget_destroy", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guestLinkSendSignal success duration: ");
        sb.append(SystemClock.elapsedRealtime() - aLambdaS14S0000100_6.j0);
        sb.append(", logId: ");
        sb.append(((AbstractC19783912Ly) obj).logId);
        ALogger.i("GuestLinkApiManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        String currentUserIdStr;
        String currentFunctionType;
        UserType userTypeTryGetTargetUserType;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (userTypeTryGetTargetUserType = iInteractService.tryGetTargetUserType(currentUserIdStr)) != null) {
            int i = C0CH5.LIZ[userTypeTryGetTargetUserType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            str = "audience";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = "guest";
                    }
                } else {
                    str = "anchor";
                }
            } else {
                str = "unknow";
            }
            sendEvent.put("user_type", str);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (currentFunctionType = iInteractService2.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        sendEvent.put("action_type", "view_video");
        sendEvent.put("video_id", String.valueOf(aLambdaS14S0000100_6.j0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS14S0000100_6 aLambdaS14S0000100_6, Object obj) {
        String currentUserIdStr;
        String currentFunctionType;
        UserType userTypeTryGetTargetUserType;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (userTypeTryGetTargetUserType = iInteractService.tryGetTargetUserType(currentUserIdStr)) != null) {
            int i = C0CH6.LIZ[userTypeTryGetTargetUserType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            str = "audience";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = "guest";
                    }
                } else {
                    str = "anchor";
                }
            } else {
                str = "unknow";
            }
            sendEvent.put("user_type", str);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (currentFunctionType = iInteractService2.getCurrentFunctionType()) != null) {
            sendEvent.put("function_type", currentFunctionType);
        }
        sendEvent.put("action_type", "view_video");
        sendEvent.put("video_id", String.valueOf(aLambdaS14S0000100_6.j0));
        return Unit.INSTANCE;
    }
}
