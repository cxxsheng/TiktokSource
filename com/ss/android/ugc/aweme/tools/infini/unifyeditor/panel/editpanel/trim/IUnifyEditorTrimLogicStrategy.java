package com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim;

import X.C1EKF;
import X.C1EKL;
import X.C694510R5y;
import X.C764350Trq;
import X.C767990Txi;
import android.content.Intent;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public interface IUnifyEditorTrimLogicStrategy {
    void LIZ(Function1<? super Integer, Unit> function1);

    void LIZIZ();

    void LIZJ();

    void LIZLLL(Intent intent);

    void LJ();

    void LJFF(int i, String str);

    void LJI();

    C1EKL LJII(C694510R5y<C767990Txi> c694510R5y);

    void LJIIIIZZ();

    void LJIIIZ();

    void LJIIJ(C764350Trq c764350Trq);

    void LJIIJJI(int i, int i2);

    MutableStateContainer<C1EKF> LJIIL();

    void LJIILIIL();

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL();

    public static final class DefaultImpls {
        public static void LIZ(IUnifyEditorTrimLogicStrategy iUnifyEditorTrimLogicStrategy, Function1<? super C1EKF, C1EKF> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            iUnifyEditorTrimLogicStrategy.LJIIL().LIZLLL(new ALambdaS902S0100000_18(block, (Function1<? super PublishCheckModel, Unit>) 845));
        }
    }
}
