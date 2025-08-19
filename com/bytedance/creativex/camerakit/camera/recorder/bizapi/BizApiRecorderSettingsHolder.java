package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C1762120vqZ;
import X.C1762250vqm;
import X.C1762420vr3;
import X.C1762890vro;
import X.C1763080vs7;
import X.C1763090vs8;
import X.C1765780vwT;
import X.C705420Rez;
import X.C705580RfF;
import X.C705720RfT;
import X.InterfaceC1764460vuL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BizApiRecorderSettingsHolder {
    public final IVERecorderBusiness LIZ;
    public final InterfaceC1764460vuL LIZIZ;
    public VEVideoEncodeSettings LIZJ;
    public final VEAudioEncodeSettings LIZLLL;
    public VEPreviewSettings LJ;
    public C1762420vr3 LJFF;
    public VECameraSettings LJI;
    public C1762890vro LJII;

    public final void LIZ(Function1<? super VECameraSettings.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        VECameraSettings.Builder builder = new VECameraSettings.Builder(this.LJI);
        block.invoke(builder);
        VECameraSettings vECameraSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vECameraSettingsBuild, "build(...)");
        this.LJI = vECameraSettingsBuild;
    }

    public final void LIZIZ(Function1<? super VEDisplaySettings.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        VEDisplaySettings.Builder builder = new VEDisplaySettings.Builder(C1762120vqZ.LIZIZ(this.LJ));
        block.invoke(builder);
        VEDisplaySettings vEDisplaySettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEDisplaySettingsBuild, "build(...)");
        this.LJ = C1762120vqZ.LIZ(vEDisplaySettingsBuild);
        this.LIZ.getPreviewControl().LJJJI(this.LJ);
    }

    public final void LIZJ(Function1<? super C1763080vs7, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1763080vs7 c1763080vs7 = new C1763080vs7(this.LJFF);
        block.invoke(c1763080vs7);
        C1762420vr3 c1762420vr3 = c1763080vs7.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1762420vr3, "build(...)");
        this.LJFF = c1762420vr3;
        this.LIZ.getEffectControl().LJFF(c1762420vr3);
    }

    public final synchronized int LIZLLL(Function1<? super C1763090vs8, Unit> block) {
        C1762890vro c1762890vro;
        Intrinsics.checkNotNullParameter(block, "block");
        c1762890vro = this.LJII;
        block.invoke(new C1763090vs8(c1762890vro));
        Intrinsics.checkNotNullExpressionValue(c1762890vro, "build(...)");
        this.LJII = c1762890vro;
        return this.LIZ.getMicControl().LJJJLL(c1762890vro);
    }

    public BizApiRecorderSettingsHolder(IVERecorderBusiness recBizApi, InterfaceC1764460vuL recorderContext) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        this.LIZ = recBizApi;
        this.LIZIZ = recorderContext;
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1);
        builder.setHwEnc(recorderContext.LJIIJJI().LJ());
        builder.setRotate(recorderContext.getRotation());
        Pair<Integer, Integer> outputSize = recorderContext.getOutputSize();
        float f = 1024;
        builder.setBps((int) (recorderContext.LJIIJJI().LIZ() * f * f));
        C705580RfF c705580RfF = C705580RfF.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downgrade_sticker_preview_resolution_tag -> setBps: bitrate = ");
        sb.append(recorderContext.LJIIJJI().LIZ());
        c705580RfF.LIZ(StringBuilderCache.release(sb));
        builder.setEncodeProfile(C1765780vwT.LIZ(recorderContext.LJIIJJI().LIZJ()));
        builder.setQP(recorderContext.LJIIJJI().LIZLLL());
        int iIntValue = outputSize.getFirst().intValue();
        int iIntValue2 = outputSize.getSecond().intValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setVideoRes:  width = ");
        sb2.append(iIntValue);
        sb2.append("  height = ");
        sb2.append(iIntValue2);
        sb2.append(' ');
        c705580RfF.LIZ(StringBuilderCache.release(sb2));
        builder.setVideoRes(iIntValue, iIntValue2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(iIntValue);
        sb3.append('x');
        sb3.append(iIntValue2);
        C705720RfT.LIZIZ("record_output_size", StringBuilderCache.release(sb3));
        builder.opRemuxWithCopying(recorderContext.LJIIJJI().LIZIZ());
        builder.setMetaDescription(recorderContext.LJIIJJI().LJFF());
        builder.enableRecordingMp4(recorderContext.LJFF());
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        this.LIZJ = vEVideoEncodeSettingsBuild;
        VEAudioEncodeSettings vEAudioEncodeSettingsBuild = new VEAudioEncodeSettings.Builder().Build();
        Intrinsics.checkNotNullExpressionValue(vEAudioEncodeSettingsBuild, "Build(...)");
        this.LIZLLL = vEAudioEncodeSettingsBuild;
        this.LJ = C1762250vqm.LIZ(recorderContext);
        this.LJFF = new C1763080vs7().LIZ;
        this.LJI = C705420Rez.LIZ(recorderContext.getCameraContext(), new ALambdaS919S0100000_35(this, 107));
        C1762890vro c1762890vro = new C1763090vs8().LIZ;
        Intrinsics.checkNotNullExpressionValue(c1762890vro, "build(...)");
        this.LJII = c1762890vro;
    }
}
