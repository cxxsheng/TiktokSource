package com.ss.android.ugc.aweme.property;

import X.AbstractC704760Rdv;
import X.C1787420wVN;
import X.C704480RdT;
import X.C704800Rdz;
import X.InterfaceC1778310wGg;
import X.InterfaceC699930RQu;
import com.bytedance.creativex.camerakit.camera.bytebench.impl.DefaultBTCSessionServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.bytebench.ByteBenchStrategyRecordVideoSizeConfiguration;
import com.ss.android.ugc.aweme.property.bytebench.RecordVideoOutputSizeHelper;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordVideoSizeManager {
    public static String LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static AbstractC704760Rdv LJ;
    public static boolean LJFF;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(228));

    public static boolean LJ() {
        if (!Intrinsics.areEqual(LIZ, "prop_page") && !Intrinsics.areEqual(LIZ, "direct_shoot") && !Intrinsics.areEqual(LIZ, "single_song")) {
            return false;
        }
        return true;
    }

    public static int LIZIZ() {
        int iIntValue;
        if (EnableCameraKitByteBenchOptimize.LIZ()) {
            DefaultBTCSessionServiceImpl defaultBTCSessionServiceImpl = C704480RdT.LIZIZ.LIZ;
            if (defaultBTCSessionServiceImpl.LIZ.LJFF() && !Intrinsics.areEqual(defaultBTCSessionServiceImpl.LJIIIZ.getValue(), defaultBTCSessionServiceImpl.LJIIJ.getValue())) {
                iIntValue = 1;
                LJ = new AbstractC704760Rdv() { // from class: X.0Re3
                };
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = ((Number) RecordVideoOutputSizeHelper.LIZIZ.getValue()).intValue();
            if (iIntValue == 1) {
                LJ = new AbstractC704760Rdv() { // from class: X.0Re1
                };
            }
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolutionUni step getRecordOutputSizeDowngradeType:");
        sb.append(iIntValue);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return iIntValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZJ() {
        ByteBenchStrategyRecordVideoSizeConfiguration byteBenchStrategyRecordVideoSizeConfiguration;
        T recordPreviewSize;
        InterfaceC1778310wGg interfaceC1778310wGgLIZ;
        if (EnableCameraKitByteBenchOptimize.LIZ()) {
            DefaultBTCSessionServiceImpl defaultBTCSessionServiceImpl = C704480RdT.LIZIZ.LIZ;
            if (defaultBTCSessionServiceImpl.LIZ.LJFF() && !Intrinsics.areEqual(defaultBTCSessionServiceImpl.LJII.getValue(), defaultBTCSessionServiceImpl.LJIIIIZZ.getValue())) {
                return 1;
            }
        } else if (RecordVideoSizeByBytebench.LIZ()) {
            C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
            T staticRecordPreviewSize = 0;
            if (c1787420wVNLIZJ != null && (interfaceC1778310wGgLIZ = c1787420wVNLIZJ.LIZ()) != null) {
                byteBenchStrategyRecordVideoSizeConfiguration = (ByteBenchStrategyRecordVideoSizeConfiguration) interfaceC1778310wGgLIZ.LIZLLL(ByteBenchStrategyRecordVideoSizeConfiguration.class);
            } else {
                byteBenchStrategyRecordVideoSizeConfiguration = null;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (byteBenchStrategyRecordVideoSizeConfiguration != null) {
                    recordPreviewSize = byteBenchStrategyRecordVideoSizeConfiguration.getRecordPreviewSize();
                } else {
                    recordPreviewSize = 0;
                }
                callResult.value = recordPreviewSize;
            }
            T t2 = callScope.getCallResult().value;
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                CallResult callResult2 = callScope2.getCallResult();
                if (byteBenchStrategyRecordVideoSizeConfiguration != null) {
                    staticRecordPreviewSize = byteBenchStrategyRecordVideoSizeConfiguration.getStaticRecordPreviewSize();
                }
                callResult2.value = staticRecordPreviewSize;
            }
            T t3 = callScope2.getCallResult().value;
            if (t2 != 0 && t3 != 0 && !Intrinsics.areEqual(t2, t3)) {
                return 1;
            }
        }
        return 0;
    }

    public static void LJFF(boolean z) {
        LIZIZ = z;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder) {
        int i;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        int i2 = 0;
        if (LIZIZ() != 1 && !LIZLLL) {
            i = 0;
        } else {
            i = 1;
        }
        eventMapBuilder.appendParam("is_resolution_down", i);
        if (i != 0) {
            AbstractC704760Rdv c704800Rdz = LJ;
            if (c704800Rdz == null) {
                c704800Rdz = new C704800Rdz();
            }
            eventMapBuilder.appendParam("resolution_down_reason", c704800Rdz.LIZ);
        }
        if (LIZJ() == 1 || LIZJ) {
            i2 = 1;
        }
        eventMapBuilder.appendParam("is_preview_resolution_down", i2);
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) LJI.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.asve.context.PreviewSize LIZLLL(com.google.gson.Gson r14) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.property.RecordVideoSizeManager.LIZLLL(com.google.gson.Gson):com.ss.android.ugc.asve.context.PreviewSize");
    }
}
