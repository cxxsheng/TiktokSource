package kotlin.jvm.internal;

import X.C1078430e3q;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS1S4200000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S4200000_24 aLambdaS1S4200000_24, Object obj) {
        C1078430e3q VerifySnackBar = (C1078430e3q) obj;
        Intrinsics.checkNotNullParameter(VerifySnackBar, "$this$VerifySnackBar");
        VerifySnackBar.LIZ = new ALambdaS1S4200000_24((Function0) aLambdaS1S4200000_24.l4, (Context) aLambdaS1S4200000_24.l5, aLambdaS1S4200000_24.s2, aLambdaS1S4200000_24.s3, aLambdaS1S4200000_24.s1, aLambdaS1S4200000_24.s0, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1S4200000_24 r7, java.lang.Object r8) {
        /*
            android.content.Context r8 = (android.content.Context) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l4
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L10
            r0.invoke()
        L10:
            com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager r0 = com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolManager.LIZ
            java.lang.Object r2 = r7.l5
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r6 = r7.s2
            java.lang.String r5 = r7.s3
            java.lang.String r4 = r7.s1
            java.lang.String r3 = r7.s0
            r0.getClass()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.school.detail.SchoolDetailActivityV2
            if (r0 == 0) goto L47
            r0 = r2
            androidx.fragment.app.FragmentActivity r0 = (androidx.fragment.app.FragmentActivity) r0
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.0e3n> r0 = X.C1078400e3n.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0e3n r0 = (X.C1078400e3n) r0
            X.0cR9 r0 = r0.c
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.LIZIZ()
        L3c:
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto L47
        L42:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L45:
            r0 = 0
            goto L3c
        L47:
            java.lang.String r0 = "//schoollife"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r2, r0)
            java.lang.String r0 = "school_id"
            r2.withParam(r0, r6)
            java.lang.String r0 = "school_name"
            r2.withParam(r0, r5)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_toast"
            r2.withParam(r1, r0)
            java.lang.String r0 = "enter_from"
            r2.withParam(r0, r4)
            java.lang.String r0 = "group_id"
            r2.withParam(r0, r3)
            r2.open()
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S4200000_24.invoke$0(kotlin.jvm.internal.ALambdaS1S4200000_24, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1S4200000_24(Function0 function0, Function0<Unit> function02, Context context, String str, String str2, String str3, String str4) {
        super(1);
        this.$t = str4;
        this.l4 = function0;
        this.l5 = function02;
        this.s2 = context;
        this.s3 = str;
        this.s1 = str2;
        this.s0 = str3;
    }
}
