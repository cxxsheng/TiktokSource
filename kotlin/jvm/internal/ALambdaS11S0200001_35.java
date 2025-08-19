package kotlin.jvm.internal;

import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.minigame.merge.appbase.service.protocol.device.ResultCallback;
import com.minigame.merge.miniapp.business.device.DeviceServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS11S0200001_35 extends Lambda implements Function0 {
    public final int $t;
    public float f2;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0200001_35 aLambdaS11S0200001_35) {
        Window window;
        WindowManager.LayoutParams attributes;
        Activity currentActivity = ((DeviceServiceImpl) aLambdaS11S0200001_35.l1).getAppContext().getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.screenBrightness = aLambdaS11S0200001_35.f2;
            window.setAttributes(attributes);
            ((ResultCallback) aLambdaS11S0200001_35.l0).onSucceed();
        } else {
            ((ResultCallback) aLambdaS11S0200001_35.l0).onFailed("Can't get current window.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0200001_35 aLambdaS11S0200001_35) {
        Window window;
        WindowManager.LayoutParams attributes;
        Activity currentActivity = ((com.tt.miniapp.business.device.DeviceServiceImpl) aLambdaS11S0200001_35.l1).getAppContext().getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.screenBrightness = aLambdaS11S0200001_35.f2;
            window.setAttributes(attributes);
            ((com.bytedance.bdp.appbase.service.protocol.device.ResultCallback) aLambdaS11S0200001_35.l0).onSucceed();
        } else {
            ((com.bytedance.bdp.appbase.service.protocol.device.ResultCallback) aLambdaS11S0200001_35.l0).onFailed("Can't get current window.");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0200001_35(com.tt.miniapp.business.device.DeviceServiceImpl deviceServiceImpl, float f, com.bytedance.bdp.appbase.service.protocol.device.ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = deviceServiceImpl;
        this.f2 = f;
        this.l0 = resultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0200001_35(DeviceServiceImpl deviceServiceImpl, float f, ResultCallback resultCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = deviceServiceImpl;
        this.f2 = f;
        this.l0 = resultCallback;
    }
}
