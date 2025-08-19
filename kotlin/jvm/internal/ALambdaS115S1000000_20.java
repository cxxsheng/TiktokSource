package kotlin.jvm.internal;

import X.C197347123a;
import X.InterfaceC1146810fq8;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ALambdaS115S1000000_20 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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

    /* renamed from: invoke-d1pmJ48$0, reason: not valid java name */
    public final Object m3119invoked1pmJ48$0() {
        Object objCreateFailure;
        try {
            C197347123a.LIZLLL("FileUtils", "safeDeleteFileBackground, res=" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.s0)));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.ut.FileUtils$safeDeleteFileBackground$action$1", "invoke-d1pmJ48", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C197347123a.LIZ("FileUtils", "delete err = " + thM1869exceptionOrNullimpl);
        }
        return objCreateFailure;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS115S1000000_20 aLambdaS115S1000000_20) {
        return Result.m1865boximpl(aLambdaS115S1000000_20.m3119invoked1pmJ48$0());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS115S1000000_20 aLambdaS115S1000000_20) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("limit_action", "redirect");
        jSONObject.put("component_name", aLambdaS115S1000000_20.s0);
        TMDataCollector.INSTANCE.reportAppLog("timon_process_killer", jSONObject, false, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS115S1000000_20 aLambdaS115S1000000_20) {
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner == null) {
            return null;
        }
        String str = aLambdaS115S1000000_20.s0;
        InterfaceC1146810fq8 homeRouteAbility = ezHomePage.getHomeRouteAbility();
        if (homeRouteAbility == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("tabid", str);
        bundle.putString("route_cid", "ECBackViewMethod_openSchema_had_schema");
        homeRouteAbility.z81(bundle, mainActivityLifecycleOwner);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS115S1000000_20 aLambdaS115S1000000_20) {
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner == null) {
            return null;
        }
        String str = aLambdaS115S1000000_20.s0;
        InterfaceC1146810fq8 homeRouteAbility = ezHomePage.getHomeRouteAbility();
        if (homeRouteAbility == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("tabid", str);
        bundle.putString("route_cid", "ECMallBackView_openSchemaWithStep");
        homeRouteAbility.z81(bundle, mainActivityLifecycleOwner);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS115S1000000_20 aLambdaS115S1000000_20) {
        IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default;
        String str = aLambdaS115S1000000_20.s0;
        if (str != null && (iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), str, null, null, 0, false, null, false, 252, null)) != null) {
            iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS115S1000000_20(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
