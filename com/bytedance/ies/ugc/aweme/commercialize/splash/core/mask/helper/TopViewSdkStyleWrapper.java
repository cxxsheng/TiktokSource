package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.C18ZH;
import X.C18ZZ;
import X.InterfaceC21346718Za;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TopViewSdkStyleWrapper {
    public final Aweme LIZ;
    public boolean LIZIZ;
    public Disposable LIZJ;
    public final Lazy LIZLLL;

    public final C18ZZ LIZJ() {
        return LIZIZ().LIZ;
    }

    public final C18ZH LIZIZ() {
        return (C18ZH) this.LIZLLL.getValue();
    }

    public final boolean LIZLLL() {
        C18ZZ c18zz = LIZIZ().LIZ;
        if (c18zz == null || c18zz.LIZIZ == -1) {
            return false;
        }
        return true;
    }

    public TopViewSdkStyleWrapper(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(55));
    }

    public final void LJ(boolean z) {
        InterfaceC21346718Za interfaceC21346718Za;
        InterfaceC21346718Za interfaceC21346718Za2;
        if (z) {
            C18ZZ c18zz = LIZIZ().LIZ;
            if (c18zz != null && (interfaceC21346718Za2 = c18zz.LIZJ) != null) {
                interfaceC21346718Za2.LJFF(1);
                return;
            }
            return;
        }
        C18ZZ c18zz2 = LIZIZ().LIZ;
        if (c18zz2 != null && (interfaceC21346718Za = c18zz2.LIZJ) != null) {
            interfaceC21346718Za.LJFF(0);
        }
        this.LIZIZ = false;
        Disposable disposable = this.LIZJ;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0144  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.18Zm] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZ(final X.C18Y5 r21) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper.LIZ(X.18Y5):android.view.View");
    }
}
