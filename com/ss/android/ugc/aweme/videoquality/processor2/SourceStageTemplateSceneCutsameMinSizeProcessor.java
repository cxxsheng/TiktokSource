package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I9E;
import X.C757060Tg5;
import X.C757080Tg7;
import com.ss.android.ugc.cut_ui.player.CutSameVideoConfig;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SourceStageTemplateSceneCutsameMinSizeProcessor {
    public final Object LIZ = new Object();
    public final String LIZIZ = "SourceStage:TemplateScene:CutsameMinSize";

    public final CutSameVideoConfig LIZ() {
        C1I2A c1i2a = new C1I2A(new C757060Tg5(this.LIZIZ));
        c1i2a.LIZIZ(AFLambdaS375S0000000_18.get$arr$(331));
        C757080Tg7 c757080Tg7 = (C757080Tg7) c1i2a.LIZ();
        C1I9E c1i9e = c757080Tg7.LIZJ;
        KProperty<?>[] kPropertyArr = C757080Tg7.LJI;
        if (!c1i9e.getValue(c757080Tg7, kPropertyArr[0]).booleanValue()) {
            return null;
        }
        return new CutSameVideoConfig(c757080Tg7.LIZLLL.getValue(c757080Tg7, kPropertyArr[1]).intValue(), c757080Tg7.LJ.getValue(c757080Tg7, kPropertyArr[2]), c757080Tg7.LJFF.getValue(c757080Tg7, kPropertyArr[3]).booleanValue());
    }
}
