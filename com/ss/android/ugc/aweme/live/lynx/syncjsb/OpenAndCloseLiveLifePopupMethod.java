package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1510510pIk;
import X.C1FZO;
import X.C21285618Bn;
import X.C2321491FnE;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS126S1000000_31;
import kotlin.jvm.internal.ALambdaS150S0400000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public final class OpenAndCloseLiveLifePopupMethod extends AbstractC1510460pIf {
    public String LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        String str = this.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAndCloseLiveLifePopupMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS126S1000000_31(uniqueKey, 10));
    }

    @Override // X.AbstractC1510460pIf
    public final boolean LIZ(String str) {
        this.LIZLLL = str;
        if (!Intrinsics.areEqual(str, "openLiveLifePopup") && !Intrinsics.areEqual(str, "closeLiveLifePopup")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Context context;
        FragmentActivity fragmentActivityLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = this.LIZLLL;
        if (Intrinsics.areEqual(str, "openLiveLifePopup")) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LIZLLL = C1510510pIk.LIZLLL(data, "url");
            objectRef.element = LIZLLL;
            if (LIZLLL != 0 && LIZLLL.length() != 0) {
                C2321491FnE c2321491FnE = this.LIZIZ;
                if (c2321491FnE != null) {
                    context = c2321491FnE.getContext();
                } else {
                    context = null;
                }
                if ((!(context instanceof FragmentActivity) || (fragmentActivityLIZIZ = (FragmentActivity) context) == null) && (fragmentActivityLIZIZ = C21285618Bn.LIZIZ()) == null) {
                    return AbstractC1510460pIf.LIZIZ("context is not FragmentActivity");
                }
                C1FZO.LJII(new ALambdaS150S0400000_31((HashMap) data, (HashMap<String, Object>) this, (OpenAndCloseLiveLifePopupMethod) objectRef, (Ref.ObjectRef<String>) fragmentActivityLIZIZ, (FragmentActivity) 8));
                return AbstractC1510460pIf.LIZLLL(this, null, 3);
            }
            return AbstractC1510460pIf.LIZIZ("url is null or empty");
        }
        if (Intrinsics.areEqual(str, "closeLiveLifePopup")) {
            C1FZO.LJII(new ALambdaS862S0100000_31(this, 395));
            return AbstractC1510460pIf.LIZLLL(this, null, 3);
        }
        return AbstractC1510460pIf.LIZIZ("error method name");
    }
}
