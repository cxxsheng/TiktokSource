package com.ss.android.ugc.aweme.account.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.collect.ImmutableList;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public final class CountryCode {
    public static final CountryCode LJ;
    public static final Lazy<ImmutableList<CountryCode>> LJFF;
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CountryCode) {
            return CheckNpe.checkEqual(((CountryCode) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CountryCode:%s,%s,%s,%s", LIZJ());
    }

    static {
        new CountryCode(R.string.__res_0x7f11b50a, "U", "US", "+1");
        LJ = new CountryCode(R.string.__res_0x7f111367, "C", "CN", "+86");
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(310));
    }

    public final int LIZIZ() {
        try {
            return Integer.parseInt(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(this.LIZLLL, "+", "", false, 4, (Object) null), " ", "", false, 4, (Object) null));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.mo.cou22", "gint3cod", "java/lang/NumberFormatException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return 86;
        }
    }

    public static CountryCode LIZ(CountryCode countryCode) {
        int i = countryCode.LIZ;
        String alpha2 = countryCode.LIZJ;
        String code = countryCode.LIZLLL;
        countryCode.getClass();
        Intrinsics.checkNotNullParameter(alpha2, "alpha2");
        Intrinsics.checkNotNullParameter(code, "code");
        return new CountryCode(i, "", alpha2, code);
    }

    public CountryCode(int i, String nameIndex, String alpha2, String code) {
        Intrinsics.checkNotNullParameter(nameIndex, "nameIndex");
        Intrinsics.checkNotNullParameter(alpha2, "alpha2");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZ = i;
        this.LIZIZ = nameIndex;
        this.LIZJ = alpha2;
        this.LIZLLL = code;
    }
}
