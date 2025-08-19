package ms.bd.c;

import ms.bd.c.u0;

/* loaded from: classes3.dex */
public abstract class s0 extends u0.a {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // ms.bd.c.u0.a
    public final Object a(int i, int i2, long j, String str, Object obj) {
        if (!f1.a(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "467a64", new byte[]{36, 58, 64, 7, 6, 42, 51, 89, 118, 52, 55, 57, 77, 6, 26, 42, 56, 25, 40, 24, 11, 0, 97, 39, 39, 6, 3}))) {
            return null;
        }
        switch (i) {
            case 196609:
                Object[] objArr = (Object[]) obj;
                return a(str, (byte[]) objArr[0], (String) objArr[1], (String) objArr[2]);
            case 196610:
                Object[] objArr2 = (Object[]) obj;
                return b(str, (String) objArr2[0], (String) objArr2[1]);
            case 196611:
                Object[] objArr3 = (Object[]) obj;
                return a(str, (String) objArr3[0], (String) objArr3[1]);
            default:
                return super.a(i, i2, j, str, obj);
        }
    }

    public abstract Object[] a(String str, String str2, String str3);

    public abstract Object[] a(String str, byte[] bArr, String str2, String str3);

    public abstract Object[] b(String str, String str2, String str3);
}
