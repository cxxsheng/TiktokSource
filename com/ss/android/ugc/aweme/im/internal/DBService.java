package com.ss.android.ugc.aweme.im.internal;

import X.C20446214sj;
import X.InterfaceC1729870v0Y;
import X.InterfaceC20446414sl;
import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DBService implements IDbService {
    public static volatile DBService LIZ;

    public static DBService LJFF() {
        if (LIZ == null) {
            synchronized (DBService.class) {
                if (LIZ == null) {
                    LIZ = new DBService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    public final InterfaceC20446414sl LIZIZ() {
        InterfaceC20446414sl interfaceC20446414slLJIIIZ = C20446214sj.LIZLLL().LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(interfaceC20446414slLJIIIZ, "startTransaction(...)");
        return interfaceC20446414slLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    public final InterfaceC1729870v0Y LIZ(String str) {
        InterfaceC1729870v0Y interfaceC1729870v0YLJFF = C20446214sj.LIZLLL().LJFF(str);
        Intrinsics.checkNotNullExpressionValue(interfaceC1729870v0YLJFF, "rawQuery(...)");
        return interfaceC1729870v0YLJFF;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    public final void LJ(InterfaceC20446414sl interfaceC20446414sl) {
        C20446214sj.LIZLLL().getClass();
        C20446214sj.LIZIZ(interfaceC20446414sl);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    public final long LIZJ(String str, ContentValues contentValues) {
        return C20446214sj.LIZLLL().LJI(str, contentValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LIZLLL(java.lang.String r22, java.util.List r23) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.internal.DBService.LIZLLL(java.lang.String, java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    public final boolean delete(String str, String str2, String[] strArr) {
        return C20446214sj.LIZLLL().LIZ(str, str2, strArr);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IDbService
    public final int update(ContentValues contentValues, String str, String[] strArr) {
        return C20446214sj.LIZLLL().LJIIJ(contentValues, "FANS_GROUP_MEMBER_TAG_INFO", str, null, strArr);
    }
}
