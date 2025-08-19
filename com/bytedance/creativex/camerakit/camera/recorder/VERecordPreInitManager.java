package com.bytedance.creativex.camerakit.camera.recorder;

import X.C1762250vqm;
import X.C1763100vs9;
import X.C1764360vuB;
import X.C1764370vuC;
import X.C1764480vuN;
import X.C1764490vuO;
import X.C1764500vuP;
import X.C1766180vx7;
import X.C515460K3h;
import X.C705580RfF;
import X.InterfaceC1761530vpc;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$getRecordInitBack$1;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.entities.VERecorderContext;
import com.ss.android.vesdk.internal.apiimpl.VERecorderFactory;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VERecordPreInitManager {
    public static volatile C1764490vuO LIZIZ;
    public static volatile C1764480vuN LIZJ;
    public static final VERecordPreInitManager LIZ = new VERecordPreInitManager();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static volatile Step LJ = Step.STEP_IDLE;
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes9.dex */
    public static final class Step {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Step[] $VALUES;
        public static final Step STEP_IDLE;
        public static final Step STEP_INIT;
        public static final Step STEP_POP;

        public static EnumEntries<Step> getEntries() {
            return $ENTRIES;
        }

        public static Step[] values() {
            return (Step[]) $VALUES.clone();
        }

        static {
            Step step = new Step("STEP_IDLE", 0);
            STEP_IDLE = step;
            Step step2 = new Step("STEP_INIT", 1);
            STEP_INIT = step2;
            Step step3 = new Step("STEP_POP", 2);
            STEP_POP = step3;
            Step[] stepArr = {step, step2, step3};
            $VALUES = stepArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stepArr);
        }

        public static Step valueOf(String str) {
            return (Step) Enum.valueOf(Step.class, str);
        }

        public Step(String str, int i) {
        }
    }

    public static boolean LIZJ() {
        VERecorder vERecorder;
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager  check::isInit =");
        AtomicBoolean atomicBoolean = LIZLLL;
        sb.append(atomicBoolean.get());
        sb.append("，veRecorder=");
        C1764480vuN c1764480vuN = LIZJ;
        IVERecorderBusiness iVERecorderBusiness = null;
        if (c1764480vuN != null) {
            vERecorder = c1764480vuN.LJIIIIZZ;
        } else {
            vERecorder = null;
        }
        sb.append(vERecorder);
        sb.append(", recBizApi=");
        C1764490vuO c1764490vuO = LIZIZ;
        if (c1764490vuO != null) {
            iVERecorderBusiness = c1764490vuO.LJ;
        }
        sb.append(iVERecorderBusiness);
        sb.append(",  isStartCameraPreview=");
        sb.append(LJFF);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        return atomicBoolean.get();
    }

    public final synchronized void LIZLLL(boolean z) {
        if (LJ.compareTo(Step.STEP_POP) < 0 && !z) {
            return;
        }
        LIZIZ = null;
        LIZJ = null;
        LIZLLL.set(false);
        LJFF.set(false);
        LJ = Step.STEP_IDLE;
    }

    public static void LJ(VECameraCapture vECameraCapture, boolean z) {
        C1764480vuN c1764480vuN = LIZJ;
        if (c1764480vuN != null) {
            c1764480vuN.LIZIZ(vECameraCapture, z, true);
        }
        C1764490vuO c1764490vuO = LIZIZ;
        if (c1764490vuO != null && !LJFF.get()) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VERecordPreInitManager  currEnvIsGLAndReady=");
            sb.append(z);
            sb.append(", isPreInit=");
            sb.append(true);
            sb.append(", cameraState=");
            sb.append(C1766180vx7.LIZIZ());
            sb.append(", glready=");
            sb.append(((C1764370vuC) c1764490vuO.LJFF.getValue()).c);
            c705580RfF.LIZ(StringBuilderCache.release(sb));
            if (z) {
                if (C1766180vx7.LIZIZ()) {
                    c1764490vuO.LIZ(vECameraCapture, z);
                }
            } else {
                if (!((C1764370vuC) c1764490vuO.LJFF.getValue()).c) {
                    return;
                }
                c1764490vuO.LIZ(vECameraCapture, z);
            }
        }
    }

    public static void LIZ(Context context, RecorderContext recorderContext) {
        IVERecorderBusiness iVERecorderBusiness;
        LIZIZ = new C1764490vuO(context, recorderContext);
        C1764490vuO c1764490vuO = LIZIZ;
        if (c1764490vuO != null) {
            InterfaceC1761530vpc interfaceC1761530vpc = c1764490vuO.LIZLLL;
            String[] strArr = {"ve_recorder_create"};
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZ((String[]) Arrays.copyOf(strArr, 1));
            }
            VESDK.enableAudioCapture(true);
            C705580RfF.LIZ.LIZ("VERecordPreInitManager createVERecorderBusiness");
            IVERecorderBusiness iVERecorderBusinessCreateVERecorderInstance = VERecorderFactory.createVERecorderInstance();
            if (interfaceC1761530vpc != null) {
                interfaceC1761530vpc.LIZIZ((String[]) Arrays.copyOf(strArr, 1));
            }
            c1764490vuO.LJ = iVERecorderBusinessCreateVERecorderInstance;
            Intrinsics.checkNotNullExpressionValue(iVERecorderBusinessCreateVERecorderInstance, "apply(...)");
        }
        C1764490vuO c1764490vuO2 = LIZIZ;
        if (c1764490vuO2 != null) {
            VEPreviewSettings previewSettings = C1762250vqm.LIZ(recorderContext);
            synchronized (c1764490vuO2) {
                Intrinsics.checkNotNullParameter(previewSettings, "previewSettings");
                if (LIZJ()) {
                    C705580RfF.LIZ.LIZ("VERecordPreInitManager  Biz initRecorder interceptor due to isPreInit=true");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                VESDK.enableAudioCapture(true);
                IVERecorderBusiness iVERecorderBusiness2 = c1764490vuO2.LJ;
                if (iVERecorderBusiness2 != null) {
                    iVERecorderBusiness2.addCommonCallBack((C1764370vuC) c1764490vuO2.LJFF.getValue());
                }
                InterfaceC1761530vpc interfaceC1761530vpc2 = c1764490vuO2.LIZLLL;
                String[] strArr2 = {"ve_recorder_context"};
                if (interfaceC1761530vpc2 != null) {
                    interfaceC1761530vpc2.LIZ((String[]) Arrays.copyOf(strArr2, 1));
                }
                VERecorderContext vERecorderContextLIZIZ = C1762250vqm.LIZIZ(c1764490vuO2.LIZ, c1764490vuO2.LIZIZ, previewSettings);
                if (interfaceC1761530vpc2 != null) {
                    interfaceC1761530vpc2.LIZIZ((String[]) Arrays.copyOf(strArr2, 1));
                }
                IVERecorderBusiness iVERecorderBusiness3 = c1764490vuO2.LJ;
                if (iVERecorderBusiness3 != null) {
                    iVERecorderBusiness3.init(vERecorderContextLIZIZ);
                }
                if (c1764490vuO2.LIZJ && (iVERecorderBusiness = c1764490vuO2.LJ) != null) {
                    iVERecorderBusiness.start();
                }
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VERecordPreInitManager Biz initRecorder end. time=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                c705580RfF.LIZ(StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZIZ(Context context, RecorderContext recorderContext, long j, Function4 function4, RecordInitUtilsKt$getRecordInitBack$1 recordInitUtilsKt$getRecordInitBack$1) {
        C1764480vuN c1764480vuN = new C1764480vuN(context, recorderContext, j, function4, recordInitUtilsKt$getRecordInitBack$1);
        VESDK.enableRefactorRecorder(true);
        VESDK.enableAudioCapture(true);
        VERecorder vERecorder = new VERecorder(new C1764500vuP(c1764480vuN.LIZIZ.LJIIIZ()), c1764480vuN.LIZ);
        c1764480vuN.LJIIIIZZ = vERecorder;
        c1764480vuN.LJI.LIZJ(vERecorder);
        LIZJ = c1764480vuN;
        if (LIZJ()) {
            C705580RfF.LIZ.LIZ("VERecordPreInitManager  initRecorder interceptor due to isPreInit=true");
            return;
        }
        VESDK.enableRefactorRecorder(true);
        VESDK.enableAudioCapture(true);
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VERecordPreInitManager  verecord isInit start verecord=");
        sb.append(c1764480vuN.LJIIIIZZ);
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        VERecorder vERecorder2 = c1764480vuN.LJIIIIZZ;
        if (vERecorder2 == null) {
            return;
        }
        vERecorder2.LIZIZ.addRecorderStateListener((C1764360vuB) c1764480vuN.LJII.getValue());
        Function4<Integer, Integer, Float, Long, Unit> function42 = c1764480vuN.LJFF;
        if (function42 != null) {
            vERecorder2.LIZIZ.addCommonCallback(new C515460K3h(function42));
        }
        vERecorder2.LIZIZ.enableEffectAmazing(c1764480vuN.LIZIZ.LJ());
        vERecorder2.LIZIZ.enableNewAudioCapture(false);
        VEVideoEncodeSettings vEVideoEncodeSettingsLIZIZ = C1763100vs9.LIZIZ(c1764480vuN.LIZIZ, c1764480vuN.LJIIIIZZ);
        VEAudioEncodeSettings vEAudioEncodeSettingsBuild = new VEAudioEncodeSettings.Builder().Build();
        Intrinsics.checkNotNullExpressionValue(vEAudioEncodeSettingsBuild, "Build(...)");
        vERecorder2.init(null, vEVideoEncodeSettingsLIZIZ, vEAudioEncodeSettingsBuild, C1763100vs9.LIZ(c1764480vuN.LIZIZ));
        c1764480vuN.LJI.LIZIZ(vERecorder2);
        if (c1764480vuN.LIZLLL) {
            vERecorder2.startPreviewAsync(null, null);
            c1764480vuN.LJI.LIZ(vERecorder2);
        }
        Function4<Integer, Integer, Float, Long, Unit> function43 = c1764480vuN.LJFF;
        if (function43 != null) {
            function43.invoke(2147473563, 1, Float.valueOf(0.0f), Long.valueOf(System.currentTimeMillis()));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VERecordPreInitManager verecord isInit end. time=");
        sb2.append(System.currentTimeMillis() - c1764480vuN.LIZJ);
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
    }
}
