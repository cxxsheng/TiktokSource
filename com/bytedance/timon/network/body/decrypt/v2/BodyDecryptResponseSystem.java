package com.bytedance.timon.network.body.decrypt.v2;

import X.C1242550iKY;
import X.C1243250iLg;
import X.C1243270iLi;
import X.InterfaceC1242780iKv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.network.body.decrypt.config.DownLinkEncryptionConfigManager;
import com.bytedance.timon.network.body.decrypt.exception.TimonDecryptFailedError;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BodyDecryptResponseSystem implements ITimonSystem {
    public static volatile BodyDecryptResponseSystem LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(304));

    public static BodyDecryptResponseSystem LJI() {
        if (LIZIZ == null) {
            synchronized (BodyDecryptResponseSystem.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BodyDecryptResponseSystem();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "body_decrypt_response";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
        C1243250iLg.LIZ();
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Security;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_NK_RESPONSE;
    }

    public static void LJII(C1243270iLi c1243270iLi) {
        if (!DownLinkEncryptionConfigManager.LIZJ()) {
            return;
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(c1243270iLi, 101));
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        if (!((IWebViewModuleFilterServiceV2) this.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "body_decrypt_response") && Intrinsics.areEqual(c1242550iKY.LIZ.source(), "TTNet")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0133 A[LOOP:0: B:48:0x012d->B:50:0x0133, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019e A[LOOP:1: B:61:0x0198->B:63:0x019e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c1 A[LOOP:2: B:65:0x01bb->B:67:0x01c1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ec  */
    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.timonbase.v2.kit.ITimonSystem.ExecuteResult LIZIZ(X.C1242550iKY<X.InterfaceC1242780iKv<?>> r38) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.body.decrypt.v2.BodyDecryptResponseSystem.LIZIZ(X.0iKY):com.bytedance.timonbase.v2.kit.ITimonSystem$ExecuteResult");
    }

    public static void LJFF(String str, C1243270iLi c1243270iLi) {
        if (str.length() > 0) {
            c1243270iLi.LJII(0L);
            c1243270iLi.LJIIIZ(str);
            c1243270iLi.LIZLLL(String.valueOf(-11004));
            LJII(c1243270iLi);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg:timon decrypt failed because of ");
            sb.append(str);
            sb.append(", error_code:-11004");
            throw new TimonDecryptFailedError(StringBuilderCache.release(sb));
        }
    }
}
