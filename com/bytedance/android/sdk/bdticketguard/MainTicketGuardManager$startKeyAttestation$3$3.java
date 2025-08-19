package com.bytedance.android.sdk.bdticketguard;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes13.dex */
public final /* synthetic */ class MainTicketGuardManager$startKeyAttestation$3$3 extends FunctionReference implements Function1<Integer, AttestationResult> {
    public MainTicketGuardManager$startKeyAttestation$3$3(MainTicketGuardManager mainTicketGuardManager) {
        super(1, mainTicketGuardManager);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "doAttestation";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(MainTicketGuardManager.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "doAttestation(I)Lcom/bytedance/android/sdk/bdticketguard/AttestationResult;";
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ AttestationResult invoke(Integer num) {
        return invoke(num.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0448 A[PHI: r8
      0x0448: PHI (r8v2 boolean) = (r8v1 boolean), (r8v8 boolean) binds: [B:173:0x0444, B:66:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x044d A[PHI: r5 r8
      0x044d: PHI (r5v9 boolean) = (r5v8 boolean), (r5v21 boolean) binds: [B:176:0x0449, B:69:0x01c2] A[DONT_GENERATE, DONT_INLINE]
      0x044d: PHI (r8v3 boolean) = (r8v2 boolean), (r8v7 boolean) binds: [B:176:0x0449, B:69:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x049e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024f  */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.sdk.bdticketguard.AttestationResult invoke(int r44) throws org.json.JSONException, java.lang.InterruptedException, java.security.KeyStoreException {
        /*
            Method dump skipped, instructions count: 1439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager$startKeyAttestation$3$3.invoke(int):com.bytedance.android.sdk.bdticketguard.AttestationResult");
    }
}
