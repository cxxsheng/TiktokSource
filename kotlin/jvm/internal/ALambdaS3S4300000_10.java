package kotlin.jvm.internal;

import X.C0H6U;
import X.C1110190et4;
import com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppAuthorizeType;
import com.bytedance.android.ug.legacy.shortcut.IShortcutListener;
import com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS3S4300000_10 extends Lambda implements Function0 {
    public final int $t;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S4300000_10 aLambdaS3S4300000_10) {
        ((UgShortCutHelper) aLambdaS3S4300000_10.l6).LIZIZ(aLambdaS3S4300000_10.s1, aLambdaS3S4300000_10.s0, aLambdaS3S4300000_10.s2, aLambdaS3S4300000_10.s3, (Map) aLambdaS3S4300000_10.l4, (IShortcutListener) aLambdaS3S4300000_10.l5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S4300000_10 aLambdaS3S4300000_10) throws Throwable {
        String type;
        int iLJ = C0H6U.LJ(AppContextManager.INSTANCE.getApplicationContext());
        if (iLJ != 0) {
            if (iLJ != 1) {
                type = DesktopAppAuthorizeType.UNKNOWN.getType();
            } else {
                type = DesktopAppAuthorizeType.ON.getType();
            }
        } else {
            type = DesktopAppAuthorizeType.OFF.getType();
        }
        C1110190et4.LIZJ(type);
        ((UgShortCutHelper) aLambdaS3S4300000_10.l6).LIZIZ(aLambdaS3S4300000_10.s1, aLambdaS3S4300000_10.s0, aLambdaS3S4300000_10.s2, aLambdaS3S4300000_10.s3, (Map) aLambdaS3S4300000_10.l4, (IShortcutListener) aLambdaS3S4300000_10.l5);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S4300000_10(UgShortCutHelper ugShortCutHelper, UgShortCutHelper ugShortCutHelper2, String str, String str2, String str3, String str4, Map<String, String> map, IShortcutListener iShortcutListener) {
        super(0);
        this.$t = iShortcutListener;
        this.l6 = ugShortCutHelper;
        this.s1 = ugShortCutHelper2;
        this.s0 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.l4 = str4;
        this.l5 = map;
    }
}
