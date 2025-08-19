package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public final class cn extends cq {
    public String a = "iKey";
    public Context b;
    public boolean d;
    public int e;
    public int f;
    public int g;

    public cn(Context context, boolean z, int i, int i2, String str) {
        a(context, z, i, i2, str, 0);
    }

    public cn(Context context, boolean z, int i, int i2, String str, int i3) {
        a(context, z, i, i2, str, i3);
    }

    private void a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.b = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.a = str;
        this.g = i3;
    }

    @Override // com.loc.cq
    public final void a(int i) {
        if (p.j(this.b) == 1) {
            return;
        }
        String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
        String strA2 = au.a(this.b, this.a);
        if (!TextUtils.isEmpty(strA2)) {
            String[] strArrSplit = strA2.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                au.b(this.b, this.a);
            } else if (strA.equals(strArrSplit[0])) {
                i += Integer.parseInt(strArrSplit[1]);
            }
        }
        au.a(this.b, this.a, strA + "|" + i);
    }

    @Override // com.loc.cq
    public final boolean a() {
        if (p.j(this.b) == 1) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        String strA = au.a(this.b, this.a);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !y.a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f;
        }
        au.b(this.b, this.a);
        return true;
    }

    @Override // com.loc.cq
    public final int b() {
        int i;
        if ((p.j(this.b) == 1 || (i = this.e) <= 0) && ((i = this.g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        cq cqVar = this.c;
        return cqVar != null ? Math.max(i, cqVar.b()) : i;
    }
}
