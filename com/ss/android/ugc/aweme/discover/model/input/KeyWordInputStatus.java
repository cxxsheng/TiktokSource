package com.ss.android.ugc.aweme.discover.model.input;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class KeyWordInputStatus {
    public String inputStatus = "type_normal_input";
    public long inputTimeStamp = 0;
    public String lastInputStatus = "type_normal_input";

    public final String LIZ() {
        return this.inputStatus;
    }

    public final long LIZIZ() {
        return this.inputTimeStamp;
    }

    public final void LIZJ() {
        this.inputStatus = "type_normal_input";
        this.inputTimeStamp = 0L;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyWordInputStatus(inputStatus='");
        sb.append(this.inputStatus);
        sb.append("', inputTimeStamp=");
        sb.append(this.inputTimeStamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(long j) {
        this.inputTimeStamp = j;
    }

    public final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inputStatus = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            java.lang.String r0 = "prevText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "curText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r3.inputTimeStamp = r0
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            java.lang.String r2 = "type_normal_input"
            if (r0 == 0) goto L1a
            r3.lastInputStatus = r2
        L1a:
            java.lang.String r1 = "type_pasted_modify"
            if (r6 == 0) goto L31
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L39
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L39
            java.lang.String r2 = "type_pasted_no_modify"
        L2c:
            r3.inputStatus = r2
            r3.lastInputStatus = r2
            return
        L31:
            java.lang.String r0 = r3.lastInputStatus
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L2c
        L39:
            r2 = r1
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.input.KeyWordInputStatus.LJFF(java.lang.String, java.lang.String, boolean):void");
    }
}
