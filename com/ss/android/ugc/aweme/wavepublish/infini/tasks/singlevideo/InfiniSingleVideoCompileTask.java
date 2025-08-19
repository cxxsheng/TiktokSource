package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0GHI;
import X.C0R93;
import X.C0T40;
import X.C0T50;
import X.C0TGL;
import X.C0TYX;
import X.C1FEY;
import X.C1G59;
import X.C21448618q1;
import X.C429050GlI;
import X.C545560LLb;
import X.C679860Qer;
import X.C732740Shx;
import X.C744950T3y;
import X.C745140T4r;
import X.C745930T7s;
import X.C752800TYd;
import X.C752880TYl;
import X.C754240TbX;
import Y.ACallableS405S0100000_18;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.InfiniPublishTimeOptWatermark;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class InfiniSingleVideoCompileTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int s = 0;
    public C21448618q1 b;
    public CreationData c;
    public InfiniPackData d;
    public C745140T4r e;
    public C744950T3y f;
    public C0T50 g;
    public C0T40 h;
    public C0TYX i;
    public VEWatermarkParam j;
    public PublishConfigModel k;
    public C679860Qer l;

    /* renamed from: m, reason: collision with root package name */
    public Long f13708m;
    public NLEVideoEncodeSettings o;
    public C752880TYl p;
    public volatile boolean q;
    public volatile boolean r;
    public final SynthetiseResult a = new SynthetiseResult();
    public final C754240TbX n = new C754240TbX(1000, true);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x079f  */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r30, X.C0R93 r31) {
        /*
            Method dump skipped, instructions count: 2290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask.LIZJ(X.0T42, X.0R93):void");
    }

    public final String LJI() {
        InfiniPackData infiniPackData = this.d;
        if (infiniPackData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("packData");
            infiniPackData = null;
        }
        return C0TGL.LIZJ(infiniPackData).getOutputPath();
    }

    public final boolean LJIIIIZZ() {
        CreationData creationData = this.c;
        if (creationData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationData");
            creationData = null;
        }
        UploadSaveModel saveModel = creationData.getPublishModel().getSaveModel();
        if (saveModel == null || saveModel.getWatermarkStrategy() != 1) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        Task.callInBackground(new ACallableS405S0100000_18(this, 18));
        if (this.a.outputFile != null) {
            File file = new File(this.a.outputFile);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("incompleteFile delete incompleteFile : ");
                sb.append(file);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            }
            VEWatermarkParam vEWatermarkParam = this.j;
            if (vEWatermarkParam != null) {
                Intrinsics.checkNotNull(vEWatermarkParam);
                if (!TextUtils.isEmpty(vEWatermarkParam.extFile)) {
                    VEWatermarkParam vEWatermarkParam2 = this.j;
                    Intrinsics.checkNotNull(vEWatermarkParam2);
                    File file2 = new File(vEWatermarkParam2.extFile);
                    if (file2.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("incompleteWatermarkFile delete incompleteWatermarkFile : ");
                        sb2.append(file2);
                        c545560LLb2.LJIIJ(StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public final void LJIIJ() {
        C752800TYd c752800TYd = new C752800TYd();
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 926);
        InfiniPackData packData = this.d;
        if (packData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("packData");
            packData = null;
        }
        Intrinsics.checkNotNullParameter(packData, "packData");
        if (C732740Shx.LJFF((CreationData) aLambdaS849S0100000_18.invoke(), packData)) {
            new File(C1FEY.LJIIJ).mkdirs();
            String strLIZ = C752800TYd.LIZ();
            if (VolumeAdjustmentOpt.LIZ() && CreationReviewerExtKt.LLIILII((CreationData) aLambdaS849S0100000_18.invoke())) {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "OriginalSoundSeparator hasTemplateOfGeneric");
                c752800TYd.LIZ = C732740Shx.LIZJ(strLIZ, (CreationData) aLambdaS849S0100000_18.invoke(), packData);
            } else {
                c752800TYd.LIZ = C732740Shx.LIZIZ(strLIZ, (CreationData) aLambdaS849S0100000_18.invoke(), packData);
            }
            if (InfiniPackDataReviewerExtKt.LJJI(packData) || CreationReviewerExtKt.LL((CreationData) aLambdaS849S0100000_18.invoke())) {
                c752800TYd.LIZ = C732740Shx.LJ(strLIZ, (CreationData) aLambdaS849S0100000_18.invoke(), packData);
            }
            ((CreationData) aLambdaS849S0100000_18.invoke()).getSafeData().setEncodedAudioOutputFile(strLIZ);
            int iCheckAudioFile = VEUtils.checkAudioFile(((CreationData) aLambdaS849S0100000_18.invoke()).getSafeData().getEncodedAudioOutputFile());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encodeResult = ");
            sb.append(c752800TYd.LIZ);
            sb.append(" checkResult = ");
            sb.append(iCheckAudioFile);
            sb.append(" path = ");
            sb.append(((CreationData) aLambdaS849S0100000_18.invoke()).getSafeData().getEncodedAudioOutputFile());
            String strRelease = StringBuilderCache.release(sb);
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("OriginalSoundSeparator errorDesc=");
            sb2.append(strRelease);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", iCheckAudioFile + 10000);
                jSONObject.put("errorDesc", strRelease);
                TerminalMonitor.monitorDuration("encode_audio_file", new JSONObject().put("duration", 0), jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ext10.voi.inf59", "sepori1souvesdk", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            UploadFrameMonitorHelper.LJIILLIIL((CreationData) aLambdaS849S0100000_18.invoke(), c752800TYd.LIZ, strRelease);
        }
    }

    public final long LJII(InfiniPackData infiniPackData) {
        Long l = this.f13708m;
        if (l != null) {
            return l.longValue();
        }
        C429050GlI.LIZ.getClass();
        long jLIZ = C429050GlI.LIZ(infiniPackData);
        if (jLIZ > 0) {
            this.f13708m = Long.valueOf(jLIZ);
        }
        return jLIZ;
    }

    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C21448618q1 c21448618q1 = this.b;
        if (c21448618q1 != null) {
            c21448618q1.cancelUpload();
        }
        LJIIIZ();
        callback.LIZ(null);
        return true;
    }

    public final boolean LIZLLL(long j, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkDiskAlmostFull videoSize:");
        long j3 = 1024;
        sb.append((j / j3) / j3);
        sb.append("M sdAvailableSize:");
        sb.append((j2 / j3) / j3);
        sb.append("M isEnough:");
        sb.append(z);
        C745930T7s.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[Catch: Exception -> 0x006d, TryCatch #0 {Exception -> 0x006d, blocks: (B:3:0x000b, B:5:0x0015, B:6:0x001b, B:8:0x002a, B:11:0x0032, B:13:0x0036, B:14:0x003a, B:16:0x0049, B:18:0x0052, B:19:0x0055, B:21:0x005f, B:24:0x0067), top: B:30:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C0R93 r6, java.util.ArrayList<java.lang.String> r7, java.lang.String r8) {
        /*
            r5 = this;
            r0 = 1
            r5.q = r0
            com.ss.android.ugc.aweme.shortvideo.SynthetiseResult r1 = r5.a
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r0 = X.C0T4B.LIZ(r8)
            r1.outputVideoFileInfo = r0
            r5.LJIIJ()     // Catch: java.lang.Exception -> L6d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.wavepublish.infini.experiments.InfiniPublishTimeOptWatermark.LIZ     // Catch: java.lang.Exception -> L6d
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r5.d     // Catch: java.lang.Exception -> L6d
            r3 = 0
            if (r0 != 0) goto L1b
            java.lang.String r0 = "packData"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Exception -> L6d
            r0 = r3
        L1b:
            int r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LIZJ(r0)     // Catch: java.lang.Exception -> L6d
            long r0 = (long) r0     // Catch: java.lang.Exception -> L6d
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L6d
            boolean r0 = com.ss.android.ugc.aweme.wavepublish.infini.experiments.InfiniPublishTimeOptWatermark.LIZIZ(r0)     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L80
            boolean r0 = r5.LJIIIIZZ()     // Catch: java.lang.Exception -> L6d
            java.lang.String r2 = "creationData"
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.c     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L3a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)     // Catch: java.lang.Exception -> L6d
            r0 = r3
        L3a:
            com.ss.ugc.aweme.creative.PublishModel r1 = r0.getPublishModel()     // Catch: java.lang.Exception -> L6d
            java.lang.String r0 = "getPublishModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L6d
            boolean r0 = X.C749420TLd.LIZJ(r1)     // Catch: java.lang.Exception -> L6d
            if (r0 == 0) goto L80
        L49:
            java.lang.String r0 = X.C1FEY.LJIIJJI     // Catch: java.lang.Exception -> L6d
            com.ss.android.ugc.tools.utils.FileUtils.LJIJ(r0)     // Catch: java.lang.Exception -> L6d
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.c     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L6b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)     // Catch: java.lang.Exception -> L6d
        L55:
            com.ss.ugc.aweme.creative.PublishModel r0 = r3.getPublishModel()     // Catch: java.lang.Exception -> L6d
            com.ss.ugc.aweme.creative.UploadSaveModel r0 = r0.getSaveModel()     // Catch: java.lang.Exception -> L6d
            if (r0 == 0) goto L65
            java.lang.String r0 = r0.getLocalTempPath()     // Catch: java.lang.Exception -> L6d
            if (r0 != 0) goto L67
        L65:
            java.lang.String r0 = ""
        L67:
            com.ss.android.ugc.tools.utils.FileUtils.LJFF(r8, r0)     // Catch: java.lang.Exception -> L6d
            goto L80
        L6b:
            r3 = r0
            goto L55
        L6d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.wa.inf.tas.sin3.inf30"
            java.lang.String r2 = "deacom4su"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment r0 = com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LIZ
            java.lang.String r0 = "CompileSeparatorSoundFailed"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
        L80:
            com.ss.android.ugc.aweme.shortvideo.SynthetiseResult r0 = r5.a
            r0.setSkipFrameLogList(r7)
            com.ss.android.ugc.aweme.shortvideo.SynthetiseResult r2 = r5.a
            long r0 = java.lang.System.currentTimeMillis()
            r2.setSyntheticEndMs(r0)
            kotlin.jvm.internal.ALambdaS849S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS849S0100000_18
            r0 = 925(0x39d, float:1.296E-42)
            r1.<init>(r5, r0)
            X.C0T5T.LJ(r1)
            java.lang.String r0 = "end"
            X.C745770T7c.LIZ(r0)
            com.ss.android.ugc.aweme.shortvideo.SynthetiseResult r1 = r5.a
            r0 = 0
            r6.LIZIZ(r1, r0)
            java.lang.String r0 = "VideoCompilePure totalDone"
            X.C745770T7c.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCompileTask.LJ(X.0R93, java.util.ArrayList, java.lang.String):void");
    }

    public final void LJFF(C0R93 c0r93, SynthetiseException synthetiseException, int i, boolean z) {
        Lazy lazy = InfiniPublishTimeOptWatermark.LIZ;
        InfiniPackData infiniPackData = this.d;
        CreationData creationData = null;
        if (infiniPackData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("packData");
            infiniPackData = null;
        }
        if (!InfiniPublishTimeOptWatermark.LIZIZ(Long.valueOf(InfiniPackDataReviewerExtKt.LIZJ(infiniPackData)))) {
            CreationData creationData2 = this.c;
            if (creationData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creationData");
            } else {
                creationData = creationData2;
            }
            String creationId = creationData.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId);
            AsyncCompileController asyncCompileController = AsyncCompileController.LIZ;
            if (creationId == null) {
                creationId = "";
            }
            asyncCompileController.LJIIJ(i, creationId, synthetiseException);
        }
        if (!z) {
            c0r93.LIZJ(i, synthetiseException);
            C21448618q1 c21448618q1 = this.b;
            if (c21448618q1 != null) {
                c21448618q1.LJ(false);
            }
        }
        LJIIIZ();
    }
}
