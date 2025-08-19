package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter;

import X.C02RB;
import X.C0LRQ;
import X.C1209290hSu;
import android.content.Context;
import com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class AiTextTypingPresenter {
    public static final Lazy<ITypeWriterService> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(392));
    public static final Lazy<Integer> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(391));
    public static final Lazy<Boolean> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(390));
    public final C0LRQ LIZ;
    public final Function0<Unit> LIZIZ;
    public C1209290hSu LIZJ;
    public String LIZLLL;
    public int LJ;
    public Job LJFF;
    public boolean LJI;

    public final String LIZ() {
        String str;
        C1209290hSu c1209290hSu = this.LIZJ;
        if (c1209290hSu == null || (str = c1209290hSu.a) == null) {
            return "";
        }
        return str;
    }

    public AiTextTypingPresenter(Context context, C0LRQ c0lrq) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c0lrq;
        this.LIZIZ = C02RB.LIZ(new ALambdaS844S0100000_13(this, 681));
        this.LIZLLL = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextTypingPresenter.LIZIZ(int, boolean):void");
    }
}
