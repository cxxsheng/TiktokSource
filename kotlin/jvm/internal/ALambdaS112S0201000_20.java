package kotlin.jvm.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS112S0201000_20 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S0201000_20 aLambdaS112S0201000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) aLambdaS112S0201000_20.l1, (Intent) aLambdaS112S0201000_20.l0, aLambdaS112S0201000_20.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S0201000_20 aLambdaS112S0201000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity((Activity) aLambdaS112S0201000_20.l1, (String[]) aLambdaS112S0201000_20.l0, aLambdaS112S0201000_20.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS112S0201000_20 aLambdaS112S0201000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment((Fragment) aLambdaS112S0201000_20.l1, (String[]) aLambdaS112S0201000_20.l0, aLambdaS112S0201000_20.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS112S0201000_20 aLambdaS112S0201000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions((androidx.fragment.app.Fragment) aLambdaS112S0201000_20.l1, (String[]) aLambdaS112S0201000_20.l0, aLambdaS112S0201000_20.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS112S0201000_20 aLambdaS112S0201000_20) {
        ActivityCompat.requestPermissions((Activity) aLambdaS112S0201000_20.l0, (String[]) aLambdaS112S0201000_20.l1, aLambdaS112S0201000_20.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0201000_20(Fragment fragment, String[] strArr, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = fragment;
        this.l0 = strArr;
        this.i2 = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS112S0201000_20(android.app.Activity r3, java.lang.String[] r4, int r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 1 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.i2 = r5
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.i2 = r5
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS112S0201000_20.<init>(android.app.Activity, java.lang.String[], int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0201000_20(androidx.fragment.app.Fragment fragment, String[] strArr, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = fragment;
        this.l0 = strArr;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S0201000_20(Activity activity, Intent intent, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = activity;
        this.l0 = intent;
        this.i2 = i;
    }
}
