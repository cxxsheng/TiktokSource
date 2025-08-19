package kotlin.jvm.internal;

import X.C0V36;
import X.C1306190jzC;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public class ALambdaS22S1101000_28 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S1101000_28 aLambdaS22S1101000_28, Object obj) {
        Throwable th = (Throwable) obj;
        C1306190jzC c1306190jzC = (C1306190jzC) aLambdaS22S1101000_28.l1;
        String str = aLambdaS22S1101000_28.s0;
        Intrinsics.checkNotNull(th);
        c1306190jzC.LIZJ(aLambdaS22S1101000_28.i2, str, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S1101000_28 aLambdaS22S1101000_28, Object obj) {
        String strValueOf;
        int errorCode;
        int i;
        Throwable e = (Throwable) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        String str = ((TeenagerModePresenter) aLambdaS22S1101000_28.l1).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTeenageDid error:");
        sb.append(e.getMessage());
        sb.append("，deviceId=");
        sb.append(DeviceRegisterManager.getDeviceId());
        C0V36.LIZ(str, StringBuilderCache.release(sb));
        if (e instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) e;
            strValueOf = apiServerException.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(strValueOf, "getErrorMsg(...)");
            errorCode = apiServerException.getErrorCode();
        } else {
            strValueOf = String.valueOf(e.getMessage());
            errorCode = -1;
        }
        boolean z = TeenMonitorManager.LIZ;
        if (aLambdaS22S1101000_28.i2 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        TeenMonitorManager.LIZLLL(errorCode, i, 1, strValueOf, aLambdaS22S1101000_28.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1101000_28(TeenagerModePresenter teenagerModePresenter, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = teenagerModePresenter;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S1101000_28(C1306190jzC c1306190jzC, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1306190jzC;
        this.s0 = str;
        this.i2 = i;
    }
}
