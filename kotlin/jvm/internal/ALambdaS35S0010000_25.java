package kotlin.jvm.internal;

import X.C1127440fKt;
import X.C1128360fMN;
import X.C1130120fPD;
import X.C1132990fTq;
import X.C1133730fV2;
import X.C1133770fV6;
import X.C1139610feW;
import X.C1139620feX;
import X.C1139710feg;
import X.InterfaceC1131890fS4;
import X.InterfaceC1132230fSc;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.keva.Keva;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageOptimize;
import com.ss.android.ugc.aweme.task.tribute.api.IPayTributeRequest;
import com.ss.android.ugc.aweme.task.tribute.api.PayTributeApi$getRequestTag$buildBDNetworkTag$1;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes19.dex */
public class ALambdaS35S0010000_25 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0010000_25(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS35S0010000_25 aLambdaS35S0010000_25, Object obj) {
        C1128360fMN send = (C1128360fMN) obj;
        Intrinsics.checkNotNullParameter(send, "$this$send");
        send.LJI = aLambdaS35S0010000_25.z0;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS35S0010000_25 r3, java.lang.Object r4) {
        /*
            X.0g5m r4 = (X.C1156510g5m) r4
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r0 = r3.z0
            java.lang.String r1 = "all"
            if (r0 == 0) goto L15
            java.lang.String r0 = "settings_update"
            r2.add(r0)
            r2.add(r1)
        L15:
            boolean r0 = X.C1156450g5g.LIZ
            boolean r0 = X.C1156450g5g.LIZ
            if (r0 == 0) goto L23
            java.lang.String r0 = "feed"
            r2.add(r0)
            r2.add(r1)
        L23:
            if (r4 == 0) goto L4f
            java.lang.String r0 = r4.LJFF()
            if (r0 == 0) goto L4f
        L2b:
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L4d
            java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r1 = X.C1156450g5g.LIZJ
            if (r4 == 0) goto L4b
            X.0g5o r0 = r4.LIZLLL()
            if (r0 == 0) goto L4b
            java.lang.String r0 = r0.LIZIZ()
        L3f:
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L4d
            r0 = 1
        L46:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L4b:
            r0 = 0
            goto L3f
        L4d:
            r0 = 0
            goto L46
        L4f:
            java.lang.String r0 = ""
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS35S0010000_25.invoke$0(kotlin.jvm.internal.ALambdaS35S0010000_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0010000_25 aLambdaS35S0010000_25, Object obj) {
        C1133770fV6 c1133770fV6LIZLLL;
        C1132990fTq c1132990fTqLIZ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg.LIZLLL()) {
            TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
            int iLIZIZ = 0;
            ((Keva) TaskPageOptimize.c.getValue()).storeBoolean("unlogin_opt_status", false);
            if (c1139710feg.LIZ() != null) {
                GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
                InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) goldPendantService.query(InterfaceC1132230fSc.class);
                C1130120fPD c1130120fPDLIZJ = null;
                if (interfaceC1132230fSc != null) {
                    C1133730fV2 c1133730fV2 = (C1133730fV2) c1139710feg.LIZ();
                    if (c1133730fV2 != null) {
                        c1132990fTqLIZ = c1133730fV2.LIZ();
                    } else {
                        c1132990fTqLIZ = null;
                    }
                    interfaceC1132230fSc.LJJJJJL(c1132990fTqLIZ, null);
                }
                InterfaceC1131890fS4 interfaceC1131890fS4 = (InterfaceC1131890fS4) goldPendantService.query(InterfaceC1131890fS4.class);
                if (interfaceC1131890fS4 != null) {
                    C1133730fV2 c1133730fV22 = (C1133730fV2) c1139710feg.LIZ();
                    if (c1133730fV22 != null) {
                        c1133770fV6LIZLLL = c1133730fV22.LIZLLL();
                    } else {
                        c1133770fV6LIZLLL = null;
                    }
                    C1133730fV2 c1133730fV23 = (C1133730fV2) c1139710feg.LIZ();
                    if (c1133730fV23 != null) {
                        c1130120fPDLIZJ = c1133730fV23.LIZJ();
                    }
                    interfaceC1131890fS4.LLZL(c1133770fV6LIZLLL, c1130120fPDLIZJ);
                }
                C1133730fV2 c1133730fV24 = (C1133730fV2) c1139710feg.LIZ();
                if (c1133730fV24 != null && c1133730fV24.LIZIZ() > 0) {
                    FloatViewActiveStatusManager floatViewActiveStatusManager = FloatViewActiveStatusManager.a;
                    C1133730fV2 c1133730fV25 = (C1133730fV2) c1139710feg.LIZ();
                    if (c1133730fV25 != null) {
                        iLIZIZ = c1133730fV25.LIZIZ();
                    }
                    FloatViewActiveStatusManager.LJJJZ(iLIZIZ);
                }
                FloatViewActiveStatusManager floatViewActiveStatusManager2 = FloatViewActiveStatusManager.a;
                FloatViewActiveStatusManager.LIZLLL(true, true);
            }
        } else {
            int i = BigRedPacketDialogTask.g + 1;
            BigRedPacketDialogTask.g = i;
            if (i < 3) {
                BigRedPacketDialogTask.Companion.LIZ(aLambdaS35S0010000_25.z0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0010000_25 aLambdaS35S0010000_25, Object obj) {
        PayTributeTokenData it = (PayTributeTokenData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1139610feW.LJFF(it);
        List<String> crossTokens = it.getCrossTokens();
        if (crossTokens != null) {
            boolean z = aLambdaS35S0010000_25.z0;
            for (String token : crossTokens) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                IPayTributeRequest iPayTributeRequest = C1139620feX.LIZ;
                Intrinsics.checkNotNullParameter(token, "token");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("token", token);
                IPayTributeRequest iPayTributeRequest2 = C1139620feX.LIZ;
                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), jsonObject.toString());
                Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new PayTributeApi$getRequestTag$buildBDNetworkTag$1(z)).second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                Observable<R> observableFlatMap = iPayTributeRequest2.getTimerTaskConf(requestBodyCreate, (String) second).flatMap(new AFunctionS458S0100000_25(new ALambdaS76S1000000_25(token, 8), 16));
                Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
                RxExtKt.LIZ(observableFlatMap).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS26S0000100_25(jCurrentTimeMillis, 1), 118), new AConsumerS112S0100000_25((Function1) new ALambdaS9S1000100_25(token, jCurrentTimeMillis, 1), 118));
            }
        } else {
            C1127440fKt.LIZ.LIZ("PayTributeTaskManager", "actualGetTaskConf-getDataTokens e:null");
        }
        return Unit.INSTANCE;
    }
}
