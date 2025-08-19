package kotlin.jvm.internal;

import android.view.View;
import android.view.Window;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDKV2;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ui.UserActionConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS0S0201004_20 extends Lambda implements Function0 {
    public final int $t;
    public float f3;
    public float f4;
    public float f5;
    public float f6;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0201004_20 aLambdaS0S0201004_20) {
        UserActionConsumer userActionConsumer = DialogMonitorSDK.LIZIZ;
        if (userActionConsumer != null) {
            userActionConsumer.onTouchEvent(aLambdaS0S0201004_20.f5, aLambdaS0S0201004_20.f6, (Window) aLambdaS0S0201004_20.l1, (View) aLambdaS0S0201004_20.l0, aLambdaS0S0201004_20.i2, aLambdaS0S0201004_20.f3, aLambdaS0S0201004_20.f4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0201004_20 aLambdaS0S0201004_20) {
        UserActionConsumer userActionConsumer = DialogMonitorSDKV2.LIZIZ;
        if (userActionConsumer != null) {
            userActionConsumer.onTouchEvent(aLambdaS0S0201004_20.f5, aLambdaS0S0201004_20.f6, (Window) aLambdaS0S0201004_20.l1, (View) aLambdaS0S0201004_20.l0, aLambdaS0S0201004_20.i2, aLambdaS0S0201004_20.f3, aLambdaS0S0201004_20.f4);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0201004_20(float f, float f2, Window window, View view, int i, float f3, float f4, int i2) {
        super(0);
        this.$t = i2;
        this.f5 = f;
        this.f6 = f2;
        this.l1 = window;
        this.l0 = view;
        this.i2 = i;
        this.f3 = f3;
        this.f4 = f4;
    }
}
