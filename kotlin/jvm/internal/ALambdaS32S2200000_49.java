package kotlin.jvm.internal;

import X.C1EGO;
import X.C2282571EFw;
import X.C2282731EGm;
import X.InterfaceC2282851EGy;
import com.bytedance.android.blender.base.core.preload.BlenderLynxTemplateService;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS32S2200000_49 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S2200000_49 aLambdaS32S2200000_49, Object obj) throws JSONException {
        String str = Logger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[framework][main lynx] load template res: state = error , [forest load error] error: ");
        sb.append(((Throwable) obj).getMessage());
        Logger.LJ(StringBuilderCache.release(sb), "DecodeTemplateError");
        C1EGO c1egoLJJLIIIJILLIZJL = ((BlenderLynxTemplateService) aLambdaS32S2200000_49.l3).LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJIJLIJ();
        }
        JSONObject jSONObject = (JSONObject) aLambdaS32S2200000_49.l2;
        jSONObject.put("forest_load_template_end_time", String.valueOf(System.currentTimeMillis()));
        jSONObject.put("load_template_result", "0");
        BlenderLynxTemplateService blenderLynxTemplateService = (BlenderLynxTemplateService) aLambdaS32S2200000_49.l3;
        JSONObject jSONObject2 = (JSONObject) aLambdaS32S2200000_49.l2;
        blenderLynxTemplateService.getClass();
        ECEventService.INSTANCE.logV3("blender_extra_performance_log", jSONObject2);
        String str2 = aLambdaS32S2200000_49.s0;
        if (str2 == null) {
            str2 = "";
        }
        C2282571EFw.LIZIZ(new C2282731EGm(str2, null, null, aLambdaS32S2200000_49.s1, false, 0L, System.currentTimeMillis()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S2200000_49 aLambdaS32S2200000_49, Object obj) throws JSONException {
        Object objCreateFailure;
        byte[] bArr;
        long j;
        Pair pair = (Pair) obj;
        C1EGO c1egoLJJLIIIJILLIZJL = ((BlenderLynxTemplateService) aLambdaS32S2200000_49.l3).LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJIJLIJ();
        }
        byte[] bArr2 = (byte[]) pair.getFirst();
        Response response = (Response) pair.getSecond();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String lowerCase = String.valueOf(response.getFrom()).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JSONObject jSONObject = (JSONObject) aLambdaS32S2200000_49.l2;
        jSONObject.put("main_lynx_resource_type", lowerCase);
        jSONObject.put("forest_load_template_end_time", String.valueOf(System.currentTimeMillis()));
        jSONObject.put("load_template_result", ProfileManager.VERSION);
        C1EGO c1egoLJJLIIIJILLIZJL2 = ((BlenderLynxTemplateService) aLambdaS32S2200000_49.l3).LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL2 != null) {
            String lowerCase2 = String.valueOf(response.getFrom()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            c1egoLJJLIIIJILLIZJL2.LJIJI("main_lynx_resource_type", lowerCase2);
        }
        BlenderLynxTemplateService blenderLynxTemplateService = (BlenderLynxTemplateService) aLambdaS32S2200000_49.l3;
        JSONObject jSONObject2 = (JSONObject) aLambdaS32S2200000_49.l2;
        try {
            C1EGO c1egoLJJLIIIJILLIZJL3 = blenderLynxTemplateService.LJJLIIIJILLIZJL();
            if (c1egoLJJLIIIJILLIZJL3 != null) {
                c1egoLJJLIIIJILLIZJL3.LJIIIZ();
            }
            jSONObject2.put("decode_template_start_time", String.valueOf(System.currentTimeMillis()));
            objCreateFailure = TemplateBundle.fromTemplate(bArr2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pre1.BlenderLynxTemplateService$preloadLynxTemplate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        BlenderLynxTemplateService blenderLynxTemplateService2 = (BlenderLynxTemplateService) aLambdaS32S2200000_49.l3;
        JSONObject jSONObject3 = (JSONObject) aLambdaS32S2200000_49.l2;
        String str = aLambdaS32S2200000_49.s0;
        String str2 = aLambdaS32S2200000_49.s1;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String str3 = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[framework][main lynx] load template res: state = error , [decode templateBundle error] error: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            sb.append(", resource_type: ");
            sb.append(response.getFrom());
            Logger.LJ(StringBuilderCache.release(sb), "DecodeTemplateError");
            C1EGO c1egoLJJLIIIJILLIZJL4 = blenderLynxTemplateService2.LJJLIIIJILLIZJL();
            if (c1egoLJJLIIIJILLIZJL4 != null) {
                c1egoLJJLIIIJILLIZJL4.LJJJJL();
            }
            jSONObject3.put("decode_template_end_time", String.valueOf(System.currentTimeMillis()));
            jSONObject3.put("decode_template_result", "0");
            ECEventService.INSTANCE.logV3("blender_extra_performance_log", jSONObject3);
            if (str == null) {
                str = "";
            }
            bArr = bArr2;
            j = jCurrentTimeMillis;
            C2282571EFw.LIZIZ(new C2282731EGm(str, bArr2, null, str2, false, jCurrentTimeMillis, System.currentTimeMillis()));
        } else {
            bArr = bArr2;
            j = jCurrentTimeMillis;
        }
        BlenderLynxTemplateService blenderLynxTemplateService3 = (BlenderLynxTemplateService) aLambdaS32S2200000_49.l3;
        JSONObject jSONObject4 = (JSONObject) aLambdaS32S2200000_49.l2;
        String str4 = aLambdaS32S2200000_49.s0;
        String str5 = aLambdaS32S2200000_49.s1;
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            TemplateBundle templateBundle = (TemplateBundle) objCreateFailure;
            String str6 = Logger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[framework][main lynx] load template res: state = success , resource_type: ");
            sb2.append(response.getFrom());
            Logger.LJ(StringBuilderCache.release(sb2), "DecodeTemplateSuccess");
            C1EGO c1egoLJJLIIIJILLIZJL5 = blenderLynxTemplateService3.LJJLIIIJILLIZJL();
            if (c1egoLJJLIIIJILLIZJL5 != null) {
                c1egoLJJLIIIJILLIZJL5.LJJJJL();
            }
            jSONObject4.put("decode_template_end_time", String.valueOf(System.currentTimeMillis()));
            jSONObject4.put("decode_template_result", ProfileManager.VERSION);
            ECEventService.INSTANCE.logV3("blender_extra_performance_log", jSONObject4);
            if (str4 == null) {
                str4 = "";
            }
            C2282731EGm c2282731EGm = new C2282731EGm(str4, bArr, templateBundle, str5, true, j, System.currentTimeMillis());
            C2282571EFw.LIZIZ(c2282731EGm);
            Iterator<InterfaceC2282851EGy> it = blenderLynxTemplateService3.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(c2282731EGm);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S2200000_49(BlenderLynxTemplateService blenderLynxTemplateService, JSONObject jSONObject, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = blenderLynxTemplateService;
        this.l2 = jSONObject;
        this.s0 = str;
        this.s1 = str2;
    }
}
