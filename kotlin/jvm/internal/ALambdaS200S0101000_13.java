package kotlin.jvm.internal;

import X.C562580LvB;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ALambdaS200S0101000_13 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S0101000_13(int i, IMDBRepairActivityV2 iMDBRepairActivityV2, int i2) {
        super(2);
        this.$t = i2;
        this.i1 = i;
        this.l0 = iMDBRepairActivityV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS200S0101000_13(IMDBRepairActivityV2 iMDBRepairActivityV2, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = iMDBRepairActivityV2;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS200S0101000_13 aLambdaS200S0101000_13, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).cleanAppCache();
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        int i = aLambdaS200S0101000_13.i1;
        int leaveStatus = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS200S0101000_13 aLambdaS200S0101000_13, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).openStoragePage();
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        int i = aLambdaS200S0101000_13.i1;
        int leaveStatus = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS200S0101000_13 aLambdaS200S0101000_13, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).cleanAppCache();
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        int i = aLambdaS200S0101000_13.i1;
        int leaveStatus = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i, leaveStatus, jSONObject);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS200S0101000_13 aLambdaS200S0101000_13, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        int i = aLambdaS200S0101000_13.i1;
        int leaveStatus = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(4, i, leaveStatus, jSONObject);
        dialog.dismiss();
        ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).openStoragePage();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS200S0101000_13 aLambdaS200S0101000_13, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C562580LvB c562580LvB = IMDBRepairActivityV2.Companion;
        int i = aLambdaS200S0101000_13.i1;
        int leaveStatus = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).getLeaveStatus();
        JSONObject jSONObject = ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).eventParametersJSON;
        c562580LvB.getClass();
        C562580LvB.LIZ(5, i, leaveStatus, jSONObject);
        ((IMDBRepairActivityV2) aLambdaS200S0101000_13.l0).openStoragePage();
        return Unit.INSTANCE;
    }
}
