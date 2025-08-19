package kotlin.jvm.internal;

import X.AnonymousClass1199;
import X.C1546850qFM;
import X.C819660Vyr;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.monitorV2.entity.UnifyErrorDomain;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS18S3100000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S3100000_31 aLambdaS18S3100000_31) {
        String str = SmartPhoneSDKHelper.LIZ;
        SmartPhoneSDKHelper smartPhoneSDKHelper = AnonymousClass1199.LIZ;
        String str2 = ((C819660Vyr) aLambdaS18S3100000_31.l3).LIZ;
        String str3 = aLambdaS18S3100000_31.s0;
        String str4 = aLambdaS18S3100000_31.s1;
        String str5 = aLambdaS18S3100000_31.s2;
        smartPhoneSDKHelper.getClass();
        SmartPhoneSDKHelper.LIZJ(str2, str3, str4, str5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S3100000_31 aLambdaS18S3100000_31) {
        Map<String, C1546850qFM> map = MonitorManager.LJIIJ;
        String str = aLambdaS18S3100000_31.s2;
        C1546850qFM c1546850qFM = new C1546850qFM();
        AbsBulletMonitorCallback.ErrStage errStage = (AbsBulletMonitorCallback.ErrStage) aLambdaS18S3100000_31.l3;
        String str2 = aLambdaS18S3100000_31.s1;
        c1546850qFM.LIZJ = "fail";
        c1546850qFM.LJI = UnifyErrorDomain.AnnieXUnifyErrorDomainContainerInit.getErrorDomain();
        MonitorManager monitorManager = MonitorManager.LIZ;
        monitorManager.getClass();
        String strLIZJ = MonitorManager.LIZJ(errStage);
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        c1546850qFM.LJ = strLIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c1546850qFM.LJFF = str2;
        map.put(str, c1546850qFM);
        MonitorManager.LJJJJZI(monitorManager, aLambdaS18S3100000_31.s2, null, 4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S3100000_31(C819660Vyr c819660Vyr, String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.l3 = c819660Vyr;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S3100000_31(String str, String str2, AbsBulletMonitorCallback.ErrStage errStage, String str3, int i) {
        super(0);
        this.$t = i;
        this.s2 = str;
        this.s0 = str2;
        this.l3 = errStage;
        this.s1 = str3;
    }
}
