package kotlin.jvm.internal;

import X.C1233670i6E;
import X.C1235080i8V;
import X.C1235250i8m;
import X.C1235280i8p;
import X.C1235290i8q;
import X.C1243490iM4;
import X.C1243780iMX;
import X.C1244160iN9;
import X.C1244170iNA;
import X.C1244220iNF;
import X.C1244330iNQ;
import X.C1246500iQv;
import X.InterfaceC1244280iNL;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.sfw.scene.SceneIdentifyHelper;
import com.bytedance.timon.bpea.IBPEADomainModule;
import com.bytedance.timon.bpea.impl.TimonBPEAService;
import com.bytedance.timon.bpea.impl.monitor.PerfReport;
import com.bytedance.timon.bpea.impl.util.AppLogReportUtil;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.deeplink.route.ShareCommandRoute;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class ALambdaS94S1300000_27 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS94S1300000_27 aLambdaS94S1300000_27) {
        ((ShareCommandRoute) aLambdaS94S1300000_27.l3).open((Context) aLambdaS94S1300000_27.l1, aLambdaS94S1300000_27.s0, (Bundle) aLambdaS94S1300000_27.l2);
        CrashlyticsWrapper.log("ShareCommandRoute", "getIntent Task delay");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS94S1300000_27 aLambdaS94S1300000_27) {
        boolean zLIZ;
        C1235290i8q c1235290i8q;
        Boolean bool = ((C1233670i6E) aLambdaS94S1300000_27.l1).LJFF.get(aLambdaS94S1300000_27.s0);
        if (bool != null) {
            ((Ref.BooleanRef) aLambdaS94S1300000_27.l2).element = true;
            zLIZ = bool.booleanValue();
        } else {
            try {
                C1235080i8V c1235080i8V = ((SceneIdentifyHelper) aLambdaS94S1300000_27.l3).LIZIZ;
                String str = aLambdaS94S1300000_27.s0;
                Map<String, C1235290i8q> map = c1235080i8V.LIZLLL;
                if (map != null) {
                    c1235290i8q = map.get(str);
                } else {
                    c1235290i8q = null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.sf.sce.SceneIdentifyHelper$identifyBySceneName$result$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C1235250i8m.LIZ("SceneIdentifyHelper", "identifyBySceneName", th);
            }
            if (c1235290i8q != null) {
                zLIZ = C1235280i8p.LIZ(c1235290i8q, MapsKt__MapsKt.mapOf(TuplesKt.to("BD", (C1233670i6E) aLambdaS94S1300000_27.l1), TuplesKt.to("NULL", null)));
                ((C1233670i6E) aLambdaS94S1300000_27.l1).LJFF.put(aLambdaS94S1300000_27.s0, Boolean.valueOf(zLIZ));
            } else {
                zLIZ = false;
            }
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS94S1300000_27 aLambdaS94S1300000_27) throws JSONException {
        ((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZ = (Application) aLambdaS94S1300000_27.l2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZJ();
        ((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZJ = SystemClock.elapsedRealtime() - jElapsedRealtime;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        PerfReport perfReport = new PerfReport();
        C1243490iM4.LIZLLL().d("TimonBPEAService", "TimonBPEAService start,debug=false");
        C1244220iNF.LIZ = Intrinsics.areEqual(aLambdaS94S1300000_27.s0, "local_test");
        Application application = ((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZ;
        if (application == null) {
            Intrinsics.throwNpe();
        }
        C1244330iNQ.LIZ = application;
        C1244160iN9 c1244160iN9 = C1244330iNQ.LIZIZ;
        Set<InterfaceC1244280iNL> set = C1244170iNA.LIZ;
        set.remove(c1244160iN9);
        if (!set.contains(c1244160iN9)) {
            set.add(c1244160iN9);
        }
        JsonObject jsonObject = ((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZIZ;
        if (jsonObject != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init --> ");
            sb.append(jsonObject.toString());
            StringBuilderCache.release(sb);
        }
        ServiceManager.get();
        Set<IBPEADomainModule> setCom_bytedance_timon_bpea_IBPEADomainModule = MonsterSingleTon.com_bytedance_timon_bpea_IBPEADomainModule(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_bytedance_timon_bpea_IBPEADomainModule, "ServiceManager.get()\n   …DomainModule::class.java)");
        for (IBPEADomainModule iBPEADomainModule : setCom_bytedance_timon_bpea_IBPEADomainModule) {
            String strLIZJ = iBPEADomainModule.LIZJ();
            ALambdaS301S0300000_27 aLambdaS301S0300000_27 = new ALambdaS301S0300000_27(iBPEADomainModule, aLambdaS94S1300000_27, perfReport, 3);
            Map<String, String> map = C1243780iMX.LIZ;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            aLambdaS301S0300000_27.invoke();
            String str = map.get(strLIZJ);
            if (str != null) {
                perfReport.LIZ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3), str);
            }
        }
        if (((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZ == null) {
            Intrinsics.throwNpe();
        }
        String strLIZ = C1246500iQv.LIZ();
        if (strLIZ != null) {
            perfReport.LIZIZ.put("processName", strLIZ);
        }
        perfReport.LIZ(Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), "bpea_init_cost");
        perfReport.LIZ(Long.valueOf(((TimonBPEAService) aLambdaS94S1300000_27.l3).LIZJ), "bpea_load_config_cost");
        perfReport.LIZIZ();
        ((TimonBPEAService) aLambdaS94S1300000_27.l3).onConfigUpdate();
        AppLogReportUtil.LJFF();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1300000_27(ShareCommandRoute shareCommandRoute, Context context, String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l3 = shareCommandRoute;
        this.l1 = context;
        this.s0 = str;
        this.l2 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1300000_27(TimonBPEAService timonBPEAService, Application application, String str, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l3 = timonBPEAService;
        this.l2 = application;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS94S1300000_27(SceneIdentifyHelper sceneIdentifyHelper, C1233670i6E c1233670i6E, String str, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l3 = sceneIdentifyHelper;
        this.l1 = c1233670i6E;
        this.s0 = str;
        this.l2 = booleanRef;
    }
}
