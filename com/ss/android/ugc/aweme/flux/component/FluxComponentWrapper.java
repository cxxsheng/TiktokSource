package com.ss.android.ugc.aweme.flux.component;

import X.C1240920iHv;
import X.C791820Uv3;
import X.InterfaceC791860Uv7;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flux.exp.FluxAvatarInflateFix;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.register.FluxComponentId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FluxComponentWrapper {
    public static final List<String> LJIIJ;
    public final IFluxComponentRegister LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public InterfaceC791860Uv7 LJ;
    public ViewGroup LJFF;
    public View LJI;
    public final C791820Uv3 LJII;
    public final boolean LJIIIIZZ;
    public final Lazy LJIIIZ;

    static {
        ArrayList arrayList = new ArrayList();
        if (((Boolean) FluxAvatarInflateFix.LIZ.getValue()).booleanValue()) {
            arrayList.add(FluxComponentId.AVATAR.getValue());
        }
        LJIIJ = arrayList;
    }

    public final void LIZIZ(int i) {
        View view = this.LJI;
        if (view == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("visibility but component ");
            sb.append(this.LIZ.id());
            sb.append(" view is null");
            C1240920iHv.LIZJ(StringBuilderCache.release(sb), null);
            return;
        }
        view.setVisibility(i);
    }

    public FluxComponentWrapper(IFluxComponentRegister register) {
        String value;
        Intrinsics.checkNotNullParameter(register, "register");
        this.LIZ = register;
        this.LIZIZ = register.id().getValue();
        FluxComponentId fluxComponentIdLIZJ = register.LIZJ();
        if (fluxComponentIdLIZJ != null) {
            value = fluxComponentIdLIZJ.getValue();
        } else {
            value = null;
        }
        this.LIZJ = value;
        this.LIZLLL = register.LJI();
        this.LJII = new C791820Uv3();
        this.LJIIIIZZ = ((Boolean) FluxExp.LJI.getValue()).booleanValue();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(625));
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0107, code lost:
    
        if (r5 == null) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel r14, X.C791750Uuw r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper.LIZ(com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel, X.0Uuw, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
