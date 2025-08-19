package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I9E;
import X.C757020Tg1;
import X.C757040Tg3;
import X.C757060Tg5;
import X.C757080Tg7;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SourceStageTemplateSceneCutsamePreviewSizeProcessor {
    public final C757040Tg3 LIZ;
    public final String LIZIZ;

    public final C757020Tg1 LIZ() {
        int iIntValue;
        C1I2A c1i2a = new C1I2A(new C757060Tg5(this.LIZIZ));
        c1i2a.LIZIZ(AFLambdaS375S0000000_18.get$arr$(332));
        C757080Tg7 c757080Tg7 = (C757080Tg7) c1i2a.LIZ();
        C1I9E c1i9e = c757080Tg7.LIZJ;
        KProperty<?>[] kPropertyArr = C757080Tg7.LJI;
        if (c1i9e.getValue(c757080Tg7, kPropertyArr[0]).booleanValue()) {
            iIntValue = c757080Tg7.LIZLLL.getValue(c757080Tg7, kPropertyArr[1]).intValue();
        } else {
            iIntValue = OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        C757040Tg3 c757040Tg3 = this.LIZ;
        int i = c757040Tg3.LIZ;
        int i2 = c757040Tg3.LIZIZ;
        double d = (i2 * 1.0d) / i;
        if (i2 >= i) {
            return new C757020Tg1(iIntValue, (int) (iIntValue * d));
        }
        return new C757020Tg1((int) (iIntValue / d), iIntValue);
    }

    public SourceStageTemplateSceneCutsamePreviewSizeProcessor(C757040Tg3 initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:TemplateScene:CutsamePreviewSize";
    }
}
