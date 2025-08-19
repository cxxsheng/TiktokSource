package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class n {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public String f161a = "";

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof n)) {
            n nVar = (n) obj;
            if (!TextUtils.isEmpty(nVar.f161a) && nVar.f161a.equals(this.f161a)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
