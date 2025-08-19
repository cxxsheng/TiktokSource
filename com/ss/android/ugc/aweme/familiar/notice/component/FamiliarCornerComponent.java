package com.ss.android.ugc.aweme.familiar.notice.component;

import X.C039G;
import X.C0O4K;
import X.C1277010jE8;
import X.C20611715eK;
import X.C20611815eL;
import X.C20611915eM;
import X.C818850VxY;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS873S0100000_42;

/* loaded from: classes38.dex */
public final class FamiliarCornerComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(1);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "FamiliarCornerComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    public static void LLFZ() {
        boolean z;
        C20611715eK c20611715eK = C20611715eK.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Keva keva = C20611815eL.LIZ;
            C20611915eM.LIZ.getClass();
            if (C20611915eM.LIZIZ != null) {
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        C20611815eL.LIZ.storeBoolean("is_main_page_corner_view_attached", ((Boolean) callScope.getCallResult().value).booleanValue());
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (NunkiOptAB.LIZ()) {
                ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 189);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    C1277010jE8.LIZLLL(aLambdaS873S0100000_42, new ALambdaS209S1100000_33("enable_mainpage_corner_view_degrade", aLambdaS873S0100000_42, 7));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS873S0100000_42.invoke();
                return;
            }
            if (BizDegradeStrategy.LIZ("enable_mainpage_corner_view_degrade")) {
                return;
            }
            LLFZ();
        }
    }
}
