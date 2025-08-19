package com.ss.android.ugc.aweme.tools.mvtemplate.localalgorithm;

import X.C1097230eYA;
import X.C1097250eYC;
import X.C1097260eYD;
import X.C1097270eYE;
import X.C1097280eYF;
import X.C1097290eYG;
import X.C1098990eb0;
import X.C1113830eyw;
import X.C1766520vxf;
import X.C704590Rde;
import X.InterfaceC1098770eae;
import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.nle.editor_jni.DLWCallback;
import com.bytedance.ies.nle.editor_jni.DynamicLightWaveUtil;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.SpeedConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DynamicLightWaveHandler implements InterfaceC1098770eae {
    public final Context LIZ;
    public final String LIZIZ;
    public final C1097250eYC LIZJ;
    public final String LIZLLL;
    public final Lazy LJ;
    public C1097230eYA LJFF;

    @Override // X.InterfaceC1098770eae
    public String getAlgorithmName() {
        return this.LIZLLL;
    }

    static {
        C1766520vxf.LIZ.LIZ();
    }

    @Override // X.InterfaceC1098770eae
    public final void destroy() {
        ((DynamicLightWaveUtil) this.LJ.getValue()).LIZJ();
    }

    @Override // X.InterfaceC1098770eae
    public final void cancel() {
        C1113830eyw.LIZLLL("DynamicLightWaveHandler", "cancel");
        ((DynamicLightWaveUtil) this.LJ.getValue()).LIZ();
    }

    public DynamicLightWaveHandler(Context context, String savePath, C1097250eYC algorithmParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(algorithmParam, "algorithmParam");
        this.LIZ = context;
        this.LIZIZ = savePath;
        this.LIZJ = algorithmParam;
        this.LIZLLL = "dynamic_light_wave";
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 378));
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0eYA] */
    @Override // X.InterfaceC1098770eae
    public final void LIZ(final Function0 onSuccess, final Function1 function1, Function2 function2) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (C1098990eb0.LIZ.LIZJ(this.LIZIZ)) {
            onSuccess.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess, exist cache video ,path = ");
            sb.append(this.LIZIZ);
            C1113830eyw.LIZLLL("DynamicLightWaveHandler", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start handle DynamicLightWave，savePath = ");
        sb2.append(this.LIZIZ);
        sb2.append(", algorithmParam = ");
        sb2.append(this.LIZJ);
        C1113830eyw.LIZLLL("DynamicLightWaveHandler", StringBuilderCache.release(sb2));
        ArrayList<NLEPoint> arrayList = new ArrayList<>();
        C1097270eYE c1097270eYE = C1097260eYD.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1097270eYE c1097270eYE2 = C1097260eYD.LIZ;
        C1097270eYE c1097270eYE3 = (C1097270eYE) settingsManager.getValueSafely("cutsame_gameplay_config", C1097270eYE.class, c1097270eYE2);
        if (c1097270eYE3 != null) {
            c1097270eYE2 = c1097270eYE3;
        }
        C1097280eYF c1097280eYFLIZ = c1097270eYE2.LIZ();
        if (c1097280eYFLIZ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("speed config = ");
            sb3.append(c1097280eYFLIZ);
            C1113830eyw.LIZLLL("DynamicLightWaveHandler", StringBuilderCache.release(sb3));
            List<C1097290eYG> listLIZ = c1097280eYFLIZ.LIZ();
            if (listLIZ != null) {
                for (C1097290eYG c1097290eYG : listLIZ) {
                    NLEPoint nLEPoint = new NLEPoint();
                    nLEPoint.LIZLLL(c1097290eYG.LIZ());
                    nLEPoint.LJ(c1097290eYG.LIZIZ());
                    arrayList.add(nLEPoint);
                }
            }
            long jLIZIZ = c1097280eYFLIZ.LIZIZ() * 1000;
            SpeedConfig speedConfig = new SpeedConfig();
            speedConfig.LIZJ(arrayList);
            speedConfig.LIZIZ();
            speedConfig.LIZLLL(jLIZIZ);
            int iLIZLLL = ((DynamicLightWaveUtil) this.LJ.getValue()).LIZLLL(speedConfig, TemplateFilesManager.LIZIZ(this.LIZ, TemplateFilesManager.Directory.LOCAL_ALGORITHM_CACHE));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("retInsert = ");
            sb4.append(iLIZLLL);
            C1113830eyw.LIZLLL("DynamicLightWaveHandler", StringBuilderCache.release(sb4));
            if (iLIZLLL != 0) {
                function2.invoke(Integer.valueOf(iLIZLLL), "insertClipAndFilter error");
                destroy();
                return;
            }
            boolean zLIZJ = C704590Rde.LIZJ();
            this.LJFF = new DLWCallback() { // from class: X.0eYA
                @Override // com.bytedance.ies.nle.editor_jni.DLWCallback
                public final void compileDone() {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("compile success ,path = ");
                    sb5.append(this.LIZIZ);
                    C1113830eyw.LIZLLL("DynamicLightWaveHandler", StringBuilderCache.release(sb5));
                    C1098990eb0.LIZ.LIZ(this.LIZIZ);
                    onSuccess.invoke();
                    this.destroy();
                }

                @Override // com.bytedance.ies.nle.editor_jni.DLWCallback
                public final void onProgress(float f) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onProgress progress = ");
                    sb5.append(f);
                    C1113830eyw.LIZ("DynamicLightWaveHandler", StringBuilderCache.release(sb5));
                    Function1<Float, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Float.valueOf(f));
                    }
                }
            };
            int iLIZIZ = ((DynamicLightWaveUtil) this.LJ.getValue()).LIZIZ(this.LIZIZ, zLIZJ, this.LJFF);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("retCompile = ");
            sb5.append(iLIZIZ);
            C1113830eyw.LIZLLL("DynamicLightWaveHandler", StringBuilderCache.release(sb5));
            return;
        }
        function2.invoke(-1, "speed config == null");
    }
}
