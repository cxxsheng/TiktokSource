package com.ss.android.ugc.aweme.school.campus2023.verify;

import X.C1080630e7O;
import X.C1153140g0L;
import X.C1153150g0M;
import X.C535501w6;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.school.api.SchoolParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VerifySchoolManager {
    public static long LIZJ;
    public static final VerifySchoolManager LIZ = new VerifySchoolManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(803));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(573));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(804));

    public static void LIZ(SchoolParams params) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (SystemClock.elapsedRealtime() - LIZJ <= 1000) {
            return;
        }
        LIZJ = jElapsedRealtime;
        String str = params.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = params.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        boolean z = params.LJ;
        String str4 = params.LJFF;
        if (str4 == null) {
            str4 = "确认";
        }
        C1153150g0M c1153150g0M = new C1153150g0M(str, str2, z, params.LJII, str4, new ALambdaS961S0100000_24(params, 67), new ALambdaS908S0100000_24(params, 592));
        C1080630e7O c1080630e7O = SchoolVerifyDialogFragment.Companion;
        Context context = params.LIZJ;
        c1080630e7O.getClass();
        Activity activity = ViewUtils.getActivity(context);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            SchoolVerifyDialogFragment schoolVerifyDialogFragment = new SchoolVerifyDialogFragment();
            C1153140g0L c1153140g0LLIZ = C535501w6.LIZ(fragmentActivity);
            if (c1153140g0LLIZ != null) {
                c1153140g0LLIZ.f = c1153150g0M;
            }
            schoolVerifyDialogFragment.show(fragmentActivity.getSupportFragmentManager(), "VerifySchoolManager");
        }
    }
}
