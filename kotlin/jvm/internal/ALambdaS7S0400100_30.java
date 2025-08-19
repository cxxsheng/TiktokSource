package kotlin.jvm.internal;

import X.C12M5;
import X.C1465310o7q;
import X.C1465830o8g;
import X.C1468480oCx;
import X.C1621630sBy;
import X.C1888507Lc;
import X.InterfaceC1162304Zu;
import X.InterfaceC1447010neK;
import X.InterfaceC1460300nzl;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModelHelper;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ButtonReplaceDialogManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ALambdaS7S0400100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0400100_30 aLambdaS7S0400100_30, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ALogger.e("StartLiveViewModelHelper", th);
        if (th instanceof ApiServerException) {
            StartLiveViewModel startLiveViewModel = ((StartLiveViewModelHelper) aLambdaS7S0400100_30.l3).e;
            ((InterfaceC1162304Zu) startLiveViewModel.L0.LIZ(startLiveViewModel, StartLiveViewModel.B4[48])).setValue(th);
        }
        InteractLinkFullLinkMonitor.LJIIIZ(((Ref.IntRef) aLambdaS7S0400100_30.l2).element, System.currentTimeMillis() - aLambdaS7S0400100_30.j4, String.valueOf(((Ref.IntRef) aLambdaS7S0400100_30.l2).element), (String) ((Ref.ObjectRef) aLambdaS7S0400100_30.l1).element, th);
        InterfaceC1447010neK interfaceC1447010neK = (InterfaceC1447010neK) aLambdaS7S0400100_30.l0;
        if (interfaceC1447010neK != null) {
            interfaceC1447010neK.process();
        }
        ((StartLiveViewModelHelper) aLambdaS7S0400100_30.l3).e.lm1().setValue(Boolean.FALSE);
        ((StartLiveViewModelHelper) aLambdaS7S0400100_30.l3).h = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0400100_30 aLambdaS7S0400100_30, Object obj) {
        String prompt;
        ApiServerException apiServerException;
        ApiServerException apiServerException2;
        Throwable th = (Throwable) obj;
        InterfaceC1460300nzl interfaceC1460300nzl = (InterfaceC1460300nzl) aLambdaS7S0400100_30.l0;
        if (interfaceC1460300nzl != null) {
            interfaceC1460300nzl.LIZIZ((C1888507Lc) aLambdaS7S0400100_30.l1, (C1888507Lc) aLambdaS7S0400100_30.l2, false);
        }
        String str = String.format("%d change %s to %s", Arrays.copyOf(new Object[]{Long.valueOf(aLambdaS7S0400100_30.j4), ((C1888507Lc) aLambdaS7S0400100_30.l1).LIZIZ, ((C1888507Lc) aLambdaS7S0400100_30.l2).LIZIZ}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.e("NewToolbarLog", str, th);
        boolean z = th instanceof CustomApiServerException;
        String prompt2 = null;
        if (z && (apiServerException2 = (ApiServerException) th) != null) {
            prompt = apiServerException2.getPrompt();
        } else {
            prompt = null;
        }
        if (TextUtils.isEmpty(prompt)) {
            prompt2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b083);
        } else if (z && (apiServerException = (ApiServerException) th) != null) {
            prompt2 = apiServerException.getPrompt();
        }
        ToastUtil.centerToast(prompt2, 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0400100_30 aLambdaS7S0400100_30, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check entrance visible success, disableEntrance: ");
        sb.append(((C1468480oCx) c12m5.LIZJ).LIZ);
        sb.append(", startType: ");
        sb.append(((C1468480oCx) c12m5.LIZJ).LIZIZ);
        C1465310o7q.LJFF("MagicBoxBehavior", StringBuilderCache.release(sb));
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS7S0400100_30.j4;
        C1468480oCx c1468480oCx = (C1468480oCx) c12m5.LIZJ;
        if (!c1468480oCx.LIZ) {
            ((C1465830o8g) aLambdaS7S0400100_30.l0).LJJ = Boolean.valueOf(true ^ "lynx".equals(c1468480oCx.LIZIZ));
            C1465830o8g c1465830o8g = (C1465830o8g) aLambdaS7S0400100_30.l0;
            c1465830o8g.LJJII = ((C1468480oCx) c12m5.LIZJ).LIZJ;
            OpenPlatformMonitorUtils.LJFF(((AudienceMagicBoxBehavior) aLambdaS7S0400100_30.l3).LIZIZ(c1465830o8g), ((AudienceMagicBoxBehavior) aLambdaS7S0400100_30.l3).LIZJ(), 0, false, false, jElapsedRealtime, null, null, c12m5.logId, 208);
            ((Function0) aLambdaS7S0400100_30.l2).invoke();
        } else {
            OpenPlatformMonitorUtils.LJFF(((AudienceMagicBoxBehavior) aLambdaS7S0400100_30.l3).LIZIZ((C1465830o8g) aLambdaS7S0400100_30.l0), ((AudienceMagicBoxBehavior) aLambdaS7S0400100_30.l3).LIZJ(), 1, true, false, jElapsedRealtime, null, "入口可见性请求成功，不展示入口", c12m5.logId, 80);
            ((Function0) aLambdaS7S0400100_30.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS7S0400100_30) (LINE:100859913) kotlin.jvm.internal.ALambdaS7S0400100_30.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS7S0400100_30(StartLiveViewModelHelper startLiveViewModelHelper, StartLiveViewModelHelper startLiveViewModelHelper2, Ref.IntRef intRef, long j, Ref.ObjectRef<String> objectRef, InterfaceC1447010neK interfaceC1447010neK) {
        Object obj;
        super(1);
        this.$t = interfaceC1447010neK;
        this.l3 = startLiveViewModelHelper;
        this.l2 = startLiveViewModelHelper2;
        this.j4 = intRef;
        this.l1 = obj;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0400100_30(ButtonReplaceDialogManager buttonReplaceDialogManager, C1888507Lc c1888507Lc, C1888507Lc c1888507Lc2, InterfaceC1460300nzl interfaceC1460300nzl, long j, int i) {
        super(1);
        this.$t = i;
        this.l3 = buttonReplaceDialogManager;
        this.l1 = c1888507Lc;
        this.l2 = c1888507Lc2;
        this.l0 = interfaceC1460300nzl;
        this.j4 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS7S0400100_30) (LINE:100990979) kotlin.jvm.internal.ALambdaS7S0400100_30.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS7S0400100_30) (LINE:100990981) kotlin.jvm.internal.ALambdaS7S0400100_30.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS7S0400100_30, kotlin.jvm.internal.Lambda] */
    public ALambdaS7S0400100_30(long j, long j2, C1465830o8g c1465830o8g, AudienceMagicBoxBehavior audienceMagicBoxBehavior, Function0<Unit> function0, Function0<Unit> function02) {
        long j3;
        Object obj;
        lambda.$t = function02;
        lambda.j4 = j3;
        lambda.l0 = obj;
        lambda.l3 = c1465830o8g;
        lambda.l2 = audienceMagicBoxBehavior;
        lambda.l1 = function0;
        ?? lambda = new Lambda(1);
    }
}
