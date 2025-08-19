package kotlin.jvm.internal;

import X.C1415940mqD;
import X.C1415970mqG;
import X.C941030aUE;
import X.InterfaceC1408120mdb;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.verify.api.VerifyResponBean;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ALambdaS3S1311000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S1311000_30 aLambdaS3S1311000_30, Object obj) throws JSONException {
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        VerifyResponBean verifyResponBean = (VerifyResponBean) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) response.data, VerifyResponBean.class);
        if (verifyResponBean != null) {
            C1415940mqD c1415940mqD = (C1415940mqD) aLambdaS3S1311000_30.l3;
            boolean z = verifyResponBean.isVerified;
            JsonObject jsonObject = (JsonObject) response.data;
            int i = response.statusCode;
            int i2 = aLambdaS3S1311000_30.i5;
            String str = aLambdaS3S1311000_30.s0;
            c1415940mqD.getClass();
            HashMap mapLIZIZ = C1415940mqD.LIZIZ(jsonObject, i, i2, str, false, "");
            InterfaceC1408120mdb interfaceC1408120mdb = (InterfaceC1408120mdb) aLambdaS3S1311000_30.l2;
            if (interfaceC1408120mdb != null) {
                interfaceC1408120mdb.onVerify(z, mapLIZIZ);
            }
            C1415940mqD c1415940mqD2 = (C1415940mqD) aLambdaS3S1311000_30.l3;
            int i3 = !verifyResponBean.isVerified ? 1 : 0;
            boolean z2 = aLambdaS3S1311000_30.z4;
            int i4 = aLambdaS3S1311000_30.i5;
            C1415970mqG c1415970mqG = (C1415970mqG) aLambdaS3S1311000_30.l1;
            c1415940mqD2.getClass();
            C1415940mqD.LIZLLL(i3, z2, i4, c1415970mqG, "querySelfDetectServerStatus-> success");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S1311000_30 aLambdaS3S1311000_30, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        C1415940mqD c1415940mqD = (C1415940mqD) aLambdaS3S1311000_30.l3;
        JsonObject jsonObject = new JsonObject();
        int i = aLambdaS3S1311000_30.i5;
        String str = aLambdaS3S1311000_30.s0;
        String strValueOf = String.valueOf(th.getMessage());
        c1415940mqD.getClass();
        HashMap mapLIZIZ = C1415940mqD.LIZIZ(jsonObject, -1, i, str, true, strValueOf);
        InterfaceC1408120mdb interfaceC1408120mdb = (InterfaceC1408120mdb) aLambdaS3S1311000_30.l2;
        if (interfaceC1408120mdb != null) {
            interfaceC1408120mdb.onVerify(false, mapLIZIZ);
        }
        C1415940mqD c1415940mqD2 = (C1415940mqD) aLambdaS3S1311000_30.l3;
        boolean z = aLambdaS3S1311000_30.z4;
        int i2 = aLambdaS3S1311000_30.i5;
        C1415970mqG c1415970mqG = (C1415970mqG) aLambdaS3S1311000_30.l1;
        String message = th.getMessage();
        c1415940mqD2.getClass();
        C1415940mqD.LIZLLL(2, z, i2, c1415970mqG, message);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S1311000_30 aLambdaS3S1311000_30, Object obj) throws JSONException {
        C941030aUE response = (C941030aUE) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        VerifyResponBean verifyResponBean = (VerifyResponBean) GsonProtectorUtils.fromJson(GsonHelper.get(), (JsonElement) response.data, VerifyResponBean.class);
        if (verifyResponBean != null) {
            C1415940mqD c1415940mqD = (C1415940mqD) aLambdaS3S1311000_30.l3;
            boolean z = verifyResponBean.isVerified;
            JsonObject jsonObject = (JsonObject) response.data;
            int i = response.statusCode;
            int i2 = aLambdaS3S1311000_30.i5;
            String str = aLambdaS3S1311000_30.s0;
            c1415940mqD.getClass();
            HashMap mapLIZIZ = C1415940mqD.LIZIZ(jsonObject, i, i2, str, false, "");
            InterfaceC1408120mdb interfaceC1408120mdb = (InterfaceC1408120mdb) aLambdaS3S1311000_30.l2;
            if (interfaceC1408120mdb != null) {
                interfaceC1408120mdb.onVerify(z, mapLIZIZ);
            }
            C1415940mqD c1415940mqD2 = (C1415940mqD) aLambdaS3S1311000_30.l3;
            int i3 = !verifyResponBean.isVerified ? 1 : 0;
            boolean z2 = aLambdaS3S1311000_30.z4;
            int i4 = aLambdaS3S1311000_30.i5;
            C1415970mqG c1415970mqG = (C1415970mqG) aLambdaS3S1311000_30.l1;
            c1415940mqD2.getClass();
            C1415940mqD.LIZLLL(i3, z2, i4, c1415970mqG, "querySelfDetectServerStatus-> success");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S1311000_30 aLambdaS3S1311000_30, Object obj) throws JSONException {
        int errorCode;
        Throwable th = (Throwable) obj;
        C1415940mqD c1415940mqD = (C1415940mqD) aLambdaS3S1311000_30.l3;
        JsonObject jsonObject = new JsonObject();
        if (th instanceof CustomApiServerException) {
            errorCode = ((ApiException) th).getErrorCode();
        } else {
            errorCode = -1;
        }
        int i = aLambdaS3S1311000_30.i5;
        String str = aLambdaS3S1311000_30.s0;
        String strValueOf = String.valueOf(th.getMessage());
        c1415940mqD.getClass();
        HashMap mapLIZIZ = C1415940mqD.LIZIZ(jsonObject, errorCode, i, str, true, strValueOf);
        InterfaceC1408120mdb interfaceC1408120mdb = (InterfaceC1408120mdb) aLambdaS3S1311000_30.l2;
        if (interfaceC1408120mdb != null) {
            interfaceC1408120mdb.onVerify(false, mapLIZIZ);
        }
        C1415940mqD c1415940mqD2 = (C1415940mqD) aLambdaS3S1311000_30.l3;
        boolean z = aLambdaS3S1311000_30.z4;
        int i2 = aLambdaS3S1311000_30.i5;
        C1415970mqG c1415970mqG = (C1415970mqG) aLambdaS3S1311000_30.l1;
        String message = th.getMessage();
        c1415940mqD2.getClass();
        C1415940mqD.LIZLLL(2, z, i2, c1415970mqG, message);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S1311000_30(C1415940mqD c1415940mqD, int i, String str, InterfaceC1408120mdb interfaceC1408120mdb, boolean z, C1415970mqG c1415970mqG, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = c1415940mqD;
        this.i5 = i;
        this.s0 = str;
        this.l2 = interfaceC1408120mdb;
        this.z4 = z;
        this.l1 = c1415970mqG;
    }
}
