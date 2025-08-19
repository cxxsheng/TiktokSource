package com.ss.android.ugc.aweme.sticker.delegate;

import X.C0S10;
import X.C0S9R;
import X.C0SPT;
import X.C1FGI;
import X.C738240Sqp;
import X.InterfaceC732710Shu;
import X.InterfaceC732900SiD;
import X.InterfaceC736620SoD;
import X.InterfaceC737490Spc;
import X.InterfaceC737610Spo;
import X.InterfaceC737880SqF;
import X.InterfaceC738070SqY;
import X.InterfaceC738250Sqq;
import X.InterfaceC740980SvF;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.sticker.delegate.impl.DefaultASVEEditorDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public interface IEditPageEventsDelegate {
    public static final Companion F1 = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<DefaultASVEEditorDelegate> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(159));
        public static final Lazy<C0S10> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(BalanceExecutionNormalLow.ID));
        public static final Lazy<InterfaceC740980SvF> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(158));
        public static final Lazy<C738240Sqp> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(161));
    }

    InterfaceC740980SvF LIZIZ();

    InterfaceC738250Sqq LIZJ();

    IEditDataDelegate LIZLLL();

    C0S9R LJ();

    InterfaceC736620SoD LJFF();

    C1FGI LJI();

    InterfaceC737610Spo LJII();

    InterfaceC738070SqY LJIIIIZZ();

    InterfaceC732710Shu LJIIIZ();

    InterfaceC737490Spc LJIIJ();

    IPreviewApiDelegate LJIIJJI();

    InterfaceC737880SqF LJIIL();

    InterfaceC732900SiD getEditor();

    C0SPT getGestureService();
}
