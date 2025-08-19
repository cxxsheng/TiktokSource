package com.ss.android.ugc.aweme.external.ability;

import X.C02SC;
import X.C0SH0;
import X.C0SH1;
import X.C0SH4;
import X.C1765150vvS;
import X.C1FEY;
import X.InterfaceC1765250vvc;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.ss.android.ugc.aweme.external.ability.AbilityServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.external.ability.IAVTransformService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.vesdk.VEUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AVTransformServiceImpl implements IAVTransformService {
    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVTransformService
    public final void audio2wavebean(String audioPath, IAVTransformService.ITransformCallback<MusicWaveBean> callback) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new ALambdaS211S1100000_35(audioPath, (String) callback, (IAVTransformService.ITransformCallback<MusicWaveBean>) 9);
        internalTask.LIZ = new ALambdaS866S0100000_35(callback, (IAVTransformService.ITransformCallback<MusicWaveBean>) 256);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVTransformService
    public final void audio2wavebean(final String audioPath, final int i, final Context context, final IAVTransformService.ITransformCallback<MusicWaveBean> callback) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVTransformServiceImpl.audio2wavebean.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (!TextUtils.isEmpty(audioPath)) {
                    C0SH0.LJI.LIZLLL = i;
                    C0SH0 c0sh0 = C0SH0.LJI;
                    Context context2 = context;
                    c0sh0.LJFF((int) UIUtils.dip2Px(context2, 36.0f), context2);
                    String str = audioPath;
                    final IAVTransformService.ITransformCallback<MusicWaveBean> iTransformCallback = callback;
                    C0SH1.LIZ(str, false, new C0SH4() { // from class: com.ss.android.ugc.aweme.external.ability.AVTransformServiceImpl.audio2wavebean.3.1
                        @Override // X.C0SH4
                        public final void LIZ(Object obj) {
                            C02SC.LIZ(new ALambdaS560S0200000_35(obj, iTransformCallback, (IAVTransformService.ITransformCallback<MusicWaveBean>) 47));
                        }
                    });
                } else {
                    callback.finish(null);
                }
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ = new ALambdaS866S0100000_35(callback, (IAVTransformService.ITransformCallback<MusicWaveBean>) 257);
        internalTask.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ability.IAVTransformService
    public final void video2webp(final String inputPath, final String outputPath, final int i, final int i2, final IAVTransformService.ITransformCallback<Integer> iTransformCallback, final IAVTransformService.ITransformProgress iTransformProgress) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        AbilityServiceImpl.InternalTask internalTask = new AbilityServiceImpl.InternalTask();
        internalTask.LIZIZ = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.AVTransformServiceImpl.video2webp.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IOUtils.mkdir(C1FEY.LIZ);
                IOUtils.mkdir(C1FEY.LJIILJJIL);
                IOUtils.mkdir(C1FEY.LIZIZ);
                C1765150vvS c1765150vvS = new C1765150vvS();
                c1765150vvS.LIZ = inputPath;
                c1765150vvS.LIZIZ = outputPath;
                c1765150vvS.LJFF = i;
                c1765150vvS.LJI = i2;
                c1765150vvS.LIZLLL = -1;
                c1765150vvS.LJ = ReportExperiment.MASK_REPORT;
                c1765150vvS.LIZJ = 10;
                final IAVTransformService.ITransformProgress iTransformProgress2 = iTransformProgress;
                int iConvertVideo2Webp = VEUtils.convertVideo2Webp(c1765150vvS, new InterfaceC1765250vvc() { // from class: X.0vvZ
                    @Override // X.InterfaceC1765250vvc
                    public final void onProgressChanged(int i3) {
                        IAVTransformService.ITransformProgress iTransformProgress3 = iTransformProgress2;
                        if (iTransformProgress3 != null) {
                            iTransformProgress3.update(i3);
                        }
                    }
                });
                IAVTransformService.ITransformCallback<Integer> iTransformCallback2 = iTransformCallback;
                if (iTransformCallback2 != null) {
                    iTransformCallback2.finish(Integer.valueOf(iConvertVideo2Webp));
                }
                return Unit.INSTANCE;
            }
        };
        internalTask.LIZ = new ALambdaS866S0100000_35(iTransformCallback, (IAVTransformService.ITransformCallback<MusicWaveBean>) 258);
        internalTask.LIZ();
    }
}
