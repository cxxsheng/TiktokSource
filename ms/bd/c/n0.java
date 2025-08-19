package ms.bd.c;

import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes48.dex */
public final class n0 {
    public int d;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public boolean e = false;
    public boolean f = false;

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "914889", new byte[]{12, 60, 82, 117, 14, 32, 22, 25, 115, 109});
    }

    public n0() throws NumberFormatException {
        this.d = 0;
        g();
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ea9ebb", new byte[]{80, 108, 95, 40, 84, 123, 74, 73, 126, 48});
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4691a9", new byte[]{22, 49, 94, 81, 87, 32, 48, 4, 40, 114, 49, 53, 94, 80, 77, 116, 119, 82, 123});
        if (this.f) {
            this.d = this.a - this.b;
        }
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean f() {
        return this.f;
    }

    public final boolean e() {
        if (this.f && this.b == this.a) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return String.format(Locale.US, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4148d8", new byte[]{32, 33, 85, 22, 30, 60, 43, 21, 107, 105, 39, 63, 66, 72, 1, 106, 36, 12, 32, 108, 105, 118, 67, 0, 30, 43}), Boolean.valueOf(this.e), Boolean.valueOf(this.f), Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    private void g() throws NumberFormatException {
        int i;
        String str = (String) com.bytedance.mobsec.matrix.a.a(16777224, 0, 0L, null, null);
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "044158", new byte[]{14, 36, 78, 66, 3, 33, 50, 25, 37, 98, 46, 56, 65, 76, 13, 117, 115, 80, 118});
        if (TextUtils.isEmpty(str)) {
            this.e = true;
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bddae8", new byte[]{67, 103, 5, 6, 95, 111, 98, 74, 59, 55, 122, 97, 87, 19, 91, 38, 109, 64, 49, 113, 124, 116, 87, 1, 82, 42, 33, 70, 58, 63, 117, 111, 16, 85, 77, 46, 114, 5, 59, 62, 103, 38, 4, 16, 78, 97});
            return;
        }
        String[] strArrSplit = str.split((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b5b99c", new byte[]{79, 43}));
        if (strArrSplit.length != 3) {
            this.e = true;
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d06a77", new byte[]{86, 61, 75, 19, 1, 39, 39, 6, 102, 34, 53, 59, 75, 85, 28, 40, 98, 81, 112, 35, 122, 60, 66, 85, 14, 47, 117, 28, 102, 37, 59});
            return;
        }
        this.a = Integer.parseInt(strArrSplit[0]);
        this.b = Integer.parseInt(strArrSplit[1]);
        int i2 = Integer.parseInt(strArrSplit[2]);
        this.c = i2;
        int i3 = this.a;
        if (i3 >= 0 && (i = this.b) >= 0 && i3 >= i && i2 != 0) {
            if (this.b == 0 && i3 == 0) {
                com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "40347c", new byte[]{6, 61, 78, 70, 1, 115, 119, 6, 99, 119, 101, 33, 69, 84, 72, 112, 62, 2, 99, 102, 41, 55, 68, 14});
                return;
            } else {
                this.f = true;
                return;
            }
        }
        this.e = true;
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "265d71", new byte[]{0, 59, 72, 22, 1, 33, 113, 0, 101, 39, 99, 39, 67, 4, 72, 47, 63, 87, 112, 60, 38, 116, 81, 2, 7, 40, 54, 87, 115, 53, 58, 122});
    }
}
