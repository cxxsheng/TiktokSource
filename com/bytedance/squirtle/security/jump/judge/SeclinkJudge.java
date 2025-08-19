package com.bytedance.squirtle.security.jump.judge;

import X.C1236660iB3;
import X.InterfaceC1236670iB4;
import com.bytedance.squirtle.security.jump.api.JudgeType;

/* loaded from: classes21.dex */
public final class SeclinkJudge implements InterfaceC1236670iB4 {
    public final C1236660iB3 LIZ;

    @Override // X.InterfaceC1236670iB4
    public final boolean LIZ(int i) {
        if (i != 0) {
            return 100 <= i && 899 >= i;
        }
        return true;
    }

    @Override // X.InterfaceC1236670iB4
    public final JudgeType LIZIZ() {
        return JudgeType.TYPE_SECLINK_CHECK;
    }

    public SeclinkJudge(C1236660iB3 c1236660iB3) {
        this.LIZ = c1236660iB3;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    @Override // X.InterfaceC1236670iB4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1236410iAe LIZJ(java.util.Map<java.lang.String, java.lang.String> r16) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.jump.judge.SeclinkJudge.LIZJ(java.util.Map):X.0iAe");
    }
}
