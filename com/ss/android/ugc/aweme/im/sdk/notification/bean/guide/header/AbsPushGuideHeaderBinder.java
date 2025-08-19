package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header;

import X.C0MYV;
import X.C15FB;
import X.C15HF;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.SimplePairImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class AbsPushGuideHeaderBinder {
    public final View LIZ;
    public final C15HF LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public abstract void LJFF(int i);

    public final SmartImageView LIZIZ() {
        return (SmartImageView) this.LIZJ.getValue();
    }

    public final SimplePairImageView LIZJ() {
        return (SimplePairImageView) this.LJ.getValue();
    }

    public final DmtTextView LIZLLL() {
        return (DmtTextView) this.LJI.getValue();
    }

    public final DmtTextView LJ() {
        return (DmtTextView) this.LJFF.getValue();
    }

    public final void LJI() {
        DmtTextView dmtTextViewLJ = LJ();
        if (dmtTextViewLJ != null) {
            C0MYV.LIZJ(dmtTextViewLJ, AFLambdaS392S0000000_34.get$arr$(255));
            dmtTextViewLJ.setBackground(null);
        }
        DmtTextView dmtTextViewLIZLLL = LIZLLL();
        if (dmtTextViewLIZLLL != null) {
            C0MYV.LIZJ(dmtTextViewLIZLLL, AFLambdaS387S0000000_29.get$arr$(100));
            dmtTextViewLIZLLL.setBackground(null);
        }
    }

    public void LIZ(int i) {
        LJI();
        LJFF(i);
    }

    public AbsPushGuideHeaderBinder(PushGuideDialogFragmentHeaderView contentView, C15FB headerContext) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(headerContext, "headerContext");
        this.LIZ = contentView;
        this.LIZIZ = headerContext;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 373));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 377));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 374));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 376));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 375));
    }
}
