package com.bytedance.timon.log;

import O.O;
import X.C1243720iMR;
import X.C1249250iVM;
import X.C1249500iVl;
import X.C1249520iVn;
import X.C1249580iVt;
import X.C1249610iVw;
import X.C408401bb;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.log.codec.ApiCallGroupCodec;
import com.bytedance.timon.log.model.TimonLog;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.TMInjection;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes21.dex */
public final class TMLogCollector$logApiCall$2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ int $appMode;
    public final /* synthetic */ int $hashToken;
    public final /* synthetic */ int $id;
    public final /* synthetic */ boolean $isDowngrade;
    public final /* synthetic */ Map $params;
    public final /* synthetic */ long $timestamp;
    public final /* synthetic */ String $token;
    public final /* synthetic */ String $topPage;
    public final /* synthetic */ TMLogCollector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMLogCollector$logApiCall$2(TMLogCollector tMLogCollector, int i, String str, Map map, String str2, boolean z, long j, int i2, int i3) {
        super(0);
        this.this$0 = tMLogCollector;
        this.$id = i;
        this.$token = str;
        this.$params = map;
        this.$topPage = str2;
        this.$isDowngrade = z;
        this.$timestamp = j;
        this.$appMode = i2;
        this.$hashToken = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        int iLIZLLL;
        int iLIZLLL2;
        int iLIZLLL3;
        int i;
        long j;
        boolean z;
        long j2;
        boolean z2;
        ApiCallGroupCodec.Action action;
        TMLogCollector tMLogCollector = this.this$0;
        tMLogCollector.LJII++;
        int iLIZJ = tMLogCollector.LJ.LIZJ(this.$id);
        String str = this.$token;
        if (str != null) {
            iLIZLLL = this.this$0.LJ.LIZLLL("bpea_token", str);
        } else {
            iLIZLLL = -1;
        }
        if (!this.$params.isEmpty()) {
            C1249250iVM c1249250iVM = this.this$0.LJ;
            Type type = C1249520iVn.LIZ;
            String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), this.$params);
            Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(params)");
            iLIZLLL2 = c1249250iVM.LIZLLL("api_params", json);
        } else {
            iLIZLLL2 = -1;
        }
        String str2 = this.$topPage;
        if (str2 != null) {
            iLIZLLL3 = this.this$0.LJ.LIZLLL("top_page", str2);
        } else {
            iLIZLLL3 = -1;
        }
        C1249520iVn c1249520iVn = C1249610iVw.LIZ;
        TMLogCollector tMLogCollector2 = this.this$0;
        byte[] bArr = tMLogCollector2.LJIIIZ;
        boolean z3 = this.$isDowngrade;
        long j3 = this.$timestamp;
        if (tMLogCollector2.LIZJ.contains("app_mode")) {
            i = this.$appMode;
        } else {
            i = 0;
        }
        int i2 = this.$hashToken;
        ByteBuffer buffer = ByteBuffer.wrap(bArr);
        Intrinsics.checkExpressionValueIsNotNull(buffer, "buffer");
        long j4 = buffer.getLong();
        long j5 = buffer.getLong() | 1 | (j3 << 4);
        if (z3) {
            j = 1;
        } else {
            j = 0;
        }
        long j6 = j5 | (j << 47);
        if (iLIZJ != -1) {
            j6 |= (iLIZJ + 1) << 48;
        }
        if (iLIZLLL != -1) {
            long j7 = iLIZLLL + 1;
            j6 |= j7 << 58;
            j4 |= j7 >> 6;
        }
        if (iLIZLLL2 != -1) {
            j4 |= (iLIZLLL2 + 1) << 5;
        }
        if (iLIZLLL3 != -1) {
            j4 |= (iLIZLLL3 + 1) << 15;
        }
        if (i != -1) {
            j4 |= i << 22;
        }
        if (i2 != -1) {
            j4 |= i2 << 29;
        }
        buffer.rewind();
        buffer.putLong(j4);
        buffer.putLong(j6);
        TimonLog timonLog = new TimonLog(TimonLog.LogType.ApiCall, 0L, this.$id, this.$isDowngrade, this.$params, 0, this.$appMode, this.$hashToken, 458);
        String str3 = this.$token;
        if (str3 != null && str3.length() > 0) {
            timonLog.LJFF = this.$token;
        }
        String str4 = this.$topPage;
        if (str4 != null && str4.length() > 0) {
            timonLog.LJIIJ = this.$topPage;
        }
        if (TMEnv.LIZ) {
            C1243720iMR.LIZ("TMLogCollector", O.C("write: ", ArraysKt___ArraysKt.joinToString$default(this.this$0.LJIIIZ, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) AFLambdaS363S0000000_10.get$arr$(20), 31, (Object) null)));
        }
        TMLogCollector tMLogCollector3 = this.this$0;
        ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(this, 88);
        byte[] bArr2 = tMLogCollector3.LJIIJ;
        TimonLog timonLog2 = ApiCallGroupCodec.LIZ;
        if (timonLog2 == null) {
            ApiCallGroupCodec.LIZ = timonLog;
            action = ApiCallGroupCodec.Action.Initial;
        } else {
            if (timonLog2.LIZJ == timonLog.LIZJ && timonLog2.LJ == timonLog.LJ && Intrinsics.areEqual(timonLog2.LJIIJ, timonLog.LJIIJ) && timonLog2.LJI == timonLog.LJI && C408401bb.LIZIZ(timonLog2.LJII, timonLog.LJII) && timonLog2.LJIIJJI == timonLog.LJIIJJI && Intrinsics.areEqual(timonLog2.LJFF, timonLog.LJFF) && timonLog2.LJIIL == timonLog.LJIIL) {
                z = true;
            } else {
                z = false;
            }
            TimonLog timonLog3 = ApiCallGroupCodec.LIZ;
            if (timonLog3 != null) {
                j2 = timonLog3.LIZLLL;
            } else {
                j2 = 0;
            }
            if (j2 > timonLog.LIZLLL - 1000) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && z2) {
                ApiCallGroupCodec.LIZIZ++;
                action = ApiCallGroupCodec.Action.Append;
            } else {
                ApiCallGroupCodec.LIZ = timonLog;
                long j8 = ApiCallGroupCodec.LIZIZ;
                if (j8 > 0) {
                    ByteBuffer.wrap(bArr2, 8, 8).putLong((j8 << 4) | 4);
                    ApiCallGroupCodec.LIZIZ = 0L;
                    action = ApiCallGroupCodec.Action.Report;
                } else {
                    action = ApiCallGroupCodec.Action.Initial;
                }
            }
        }
        int i3 = C1249580iVt.LIZ[action.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                aLambdaS858S0100000_27.invoke();
                C1249500iVl.LIZ(tMLogCollector3.LJFF, tMLogCollector3.LJIIJ);
                C408401bb.LIZ(tMLogCollector3.LJIIJ);
            }
        } else {
            aLambdaS858S0100000_27.invoke();
        }
        C408401bb.LIZ(this.this$0.LJIIIZ);
        this.this$0.LIZIZ();
        return Unit.INSTANCE;
    }
}
