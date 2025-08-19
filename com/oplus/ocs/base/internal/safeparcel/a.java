package com.oplus.ocs.base.internal.safeparcel;

import O.O;
import android.os.Parcel;

/* loaded from: classes43.dex */
public final class a {

    /* renamed from: com.oplus.ocs.base.internal.safeparcel.a$a, reason: collision with other inner class name */
    public static class C0188a extends RuntimeException {
        public C0188a(String str) {
            super(str);
        }
    }

    public static int a(Parcel parcel, int i) {
        c(parcel, i);
        return parcel.readInt();
    }

    public static int b(Parcel parcel, int i) {
        if ((i & (-65536)) != -65536) {
            return (i >> 16) & 65535;
        }
        return parcel.readInt();
    }

    public static void c(Parcel parcel, int i) {
        int iB = b(parcel, i);
        if (iB == 4) {
        } else {
            throw new C0188a(O.C("Expected size 4 got ", Integer.valueOf(iB), " (0x", Integer.toHexString(iB), ")"));
        }
    }
}
