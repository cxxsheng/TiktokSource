package kotlin.jvm.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes46.dex */
public class ALambdaS75S0301000_49 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0301000_49 aLambdaS75S0301000_49) {
        ActivityCompat.startActivityForResult((Activity) aLambdaS75S0301000_49.l0, (Intent) aLambdaS75S0301000_49.l1, aLambdaS75S0301000_49.i3, (Bundle) aLambdaS75S0301000_49.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0301000_49 aLambdaS75S0301000_49) {
        ((Activity) aLambdaS75S0301000_49.l2).startActivityForResult((Intent) aLambdaS75S0301000_49.l0, aLambdaS75S0301000_49.i3, (Bundle) aLambdaS75S0301000_49.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S0301000_49 aLambdaS75S0301000_49) {
        ((Fragment) aLambdaS75S0301000_49.l2).startActivityForResult((Intent) aLambdaS75S0301000_49.l0, aLambdaS75S0301000_49.i3, (Bundle) aLambdaS75S0301000_49.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S0301000_49 aLambdaS75S0301000_49) {
        ((androidx.fragment.app.Fragment) aLambdaS75S0301000_49.l2).startActivityForResult((Intent) aLambdaS75S0301000_49.l0, aLambdaS75S0301000_49.i3, (Bundle) aLambdaS75S0301000_49.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0301000_49(Fragment fragment, Intent intent, int i, Bundle bundle, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fragment;
        this.l0 = intent;
        this.i3 = i;
        this.l1 = bundle;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS75S0301000_49(android.app.Activity r3, android.content.Intent r4, int r5, android.os.Bundle r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.i3 = r5
            r1.l1 = r6
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.i3 = r5
            r1.l2 = r6
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS75S0301000_49.<init>(android.app.Activity, android.content.Intent, int, android.os.Bundle, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0301000_49(androidx.fragment.app.Fragment fragment, Intent intent, int i, Bundle bundle, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = fragment;
        this.l0 = intent;
        this.i3 = i;
        this.l1 = bundle;
    }
}
