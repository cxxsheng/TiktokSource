package com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb;

import X.InterfaceC1729870v0Y;
import android.database.Cursor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;

/* loaded from: classes36.dex */
public final class CursorImpl implements InterfaceC1729870v0Y {
    public final Lazy LIZ;

    public final Cursor LIZIZ() {
        return (Cursor) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1729870v0Y
    public final void close() {
        Cursor cursorLIZIZ = LIZIZ();
        if (cursorLIZIZ != null) {
            cursorLIZIZ.close();
        }
    }

    public final Integer LIZ() {
        Cursor cursorLIZIZ = LIZIZ();
        if (cursorLIZIZ != null) {
            return Integer.valueOf(cursorLIZIZ.getCount());
        }
        return null;
    }

    @Override // X.InterfaceC1729870v0Y
    public final Boolean moveToNext() {
        Cursor cursorLIZIZ = LIZIZ();
        if (cursorLIZIZ != null) {
            return Boolean.valueOf(cursorLIZIZ.moveToNext());
        }
        return null;
    }

    @Override // X.InterfaceC1729870v0Y
    public final String getString(int i) {
        Cursor cursorLIZIZ = LIZIZ();
        if (cursorLIZIZ != null) {
            return cursorLIZIZ.getString(i);
        }
        return null;
    }

    public CursorImpl(Cursor cursor) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(cursor, 167));
    }

    @Override // X.InterfaceC1729870v0Y
    public final Integer getInt(int i) {
        Cursor cursorLIZIZ = LIZIZ();
        if (cursorLIZIZ != null) {
            return Integer.valueOf(cursorLIZIZ.getInt(i));
        }
        return null;
    }

    @Override // X.InterfaceC1729870v0Y
    public final Long getLong(int i) {
        Cursor cursorLIZIZ = LIZIZ();
        if (cursorLIZIZ != null) {
            return Long.valueOf(cursorLIZIZ.getLong(i));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    @Override // X.InterfaceC1729870v0Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer getColumnIndex(java.lang.String r12) {
        /*
            r11 = this;
            android.database.Cursor r6 = r11.LIZIZ()
            if (r6 == 0) goto L73
            r2 = 104503(0x19837, float:1.4644E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L6e
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r1 = 0
            r7[r1] = r12
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6e
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r9.<init>(r1, r0)
            r0 = 1232738275(0x497a17e3, float:1024382.2)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 104503(0x19837, float:1.4644E-40)
            java.lang.String r4 = "android/database/Cursor"
            java.lang.String r5 = "getColumnIndex"
            java.lang.String r8 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5d
            java.lang.String r4 = "android/database/Cursor"
            java.lang.String r5 = "getColumnIndex"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L58:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L5d:
            int r0 = r6.getColumnIndex(r12)
            java.lang.String r4 = "android/database/Cursor"
            java.lang.String r5 = "getColumnIndex"
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L58
        L6e:
            int r0 = r6.getColumnIndex(r12)
            goto L58
        L73:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.storage.db.wcdb.CursorImpl.getColumnIndex(java.lang.String):java.lang.Integer");
    }
}
