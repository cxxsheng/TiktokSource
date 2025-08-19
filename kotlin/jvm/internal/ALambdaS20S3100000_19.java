package kotlin.jvm.internal;

import X.C801630VPy;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.saas.depend.LogoutParam;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes13.dex */
public class ALambdaS20S3100000_19 extends Lambda implements Function2 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S3100000_19 aLambdaS20S3100000_19, Object obj, Object obj2) throws Throwable {
        Integer numValueOf;
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        AccountMobHelper.LJIIL(aLambdaS20S3100000_19.s0, aLambdaS20S3100000_19.s1);
        LogoutDialogActivity logoutDialogActivity = (LogoutDialogActivity) aLambdaS20S3100000_19.l3;
        LogoutParam logoutParam = logoutDialogActivity.e;
        if (logoutParam != null) {
            numValueOf = Integer.valueOf(logoutParam.getProtocolType());
        } else {
            C801630VPy c801630VPy = logoutDialogActivity.g;
            if (c801630VPy != null) {
                numValueOf = Integer.valueOf(c801630VPy.LIZJ);
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf == null || numValueOf.intValue() != 801 || !TextUtils.equals(aLambdaS20S3100000_19.s2, LogoutManager.inst().curLogoutUid)) {
            ((LogoutDialogActivity) aLambdaS20S3100000_19.l3).X3(false);
        }
        d.dismiss();
        ((LogoutDialogActivity) aLambdaS20S3100000_19.l3).finish();
        ((LogoutDialogActivity) aLambdaS20S3100000_19.l3).overridePendingTransition(0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S3100000_19 aLambdaS20S3100000_19, Object obj, Object obj2) throws Throwable {
        Integer numValueOf;
        DialogInterface d = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(d, "d");
        AccountMobHelper.LJIIL(aLambdaS20S3100000_19.s0, aLambdaS20S3100000_19.s1);
        LogoutDialogActivity logoutDialogActivity = (LogoutDialogActivity) aLambdaS20S3100000_19.l3;
        LogoutParam logoutParam = logoutDialogActivity.e;
        if (logoutParam != null) {
            numValueOf = Integer.valueOf(logoutParam.getProtocolType());
        } else {
            C801630VPy c801630VPy = logoutDialogActivity.g;
            if (c801630VPy != null) {
                numValueOf = Integer.valueOf(c801630VPy.LIZJ);
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf == null || numValueOf.intValue() != 801 || !TextUtils.equals(aLambdaS20S3100000_19.s2, LogoutManager.inst().curLogoutUid)) {
            ((LogoutDialogActivity) aLambdaS20S3100000_19.l3).X3(false);
        }
        d.dismiss();
        ((LogoutDialogActivity) aLambdaS20S3100000_19.l3).finish();
        ((LogoutDialogActivity) aLambdaS20S3100000_19.l3).overridePendingTransition(0, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S3100000_19(String str, String str2, LogoutDialogActivity logoutDialogActivity, String str3, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = logoutDialogActivity;
        this.s2 = str3;
    }
}
