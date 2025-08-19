package kotlin.jvm.internal;

import X.C0RRJ;
import X.C19785612Mp;
import X.C1F00;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import X.InterfaceC2314811FcS;
import com.bytedance.android.btm.api.model.PageFinder;
import com.facebook.common.references.CloseableReference;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.setting.EffectParallelDownloadPanels;
import com.ss.android.ugc.aweme.setting.EpByteBenchExtraParamsAB;
import com.ss.ugc.effectplatform.DownloadABTest;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS4S4100000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S4100000_50 aLambdaS4S4100000_50, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.put("type", aLambdaS4S4100000_50.s3);
        jSONObject.put("finder", C1F00.LIZIZ((PageFinder) aLambdaS4S4100000_50.l4));
        String str = aLambdaS4S4100000_50.s0;
        if (str == null) {
            str = "null";
        }
        jSONObject.put("biz", str);
        jSONObject.put("resumed_btm_page", aLambdaS4S4100000_50.s1);
        jSONObject.put("resumed_page", aLambdaS4S4100000_50.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S4100000_50 aLambdaS4S4100000_50, Object obj) {
        CloseableReference closeableReference = (CloseableReference) obj;
        if (closeableReference != null) {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                interfaceC19606011gV.setImageLoadReason(1, null, null, null, aLambdaS4S4100000_50.s0, aLambdaS4S4100000_50.s3, aLambdaS4S4100000_50.s2);
            }
            ((ImageInterceptor.CompletionHandler) aLambdaS4S4100000_50.l4).imageLoadCompletion(closeableReference, null);
        } else {
            InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV2 != null) {
                interfaceC19606011gV2.setImageLoadReason(2, null, "callback_result_empty", null, aLambdaS4S4100000_50.s1, aLambdaS4S4100000_50.s3, aLambdaS4S4100000_50.s2);
            }
            ((ImageInterceptor.CompletionHandler) aLambdaS4S4100000_50.l4).imageLoadCompletion(null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S4100000_50 aLambdaS4S4100000_50, Object obj) {
        EffectPlatformBuilder effectplatform = (EffectPlatformBuilder) obj;
        Intrinsics.checkNotNullParameter(effectplatform, "$this$effectplatform");
        C19785612Mp c19785612Mp = new C19785612Mp();
        String str = aLambdaS4S4100000_50.s1;
        String str2 = aLambdaS4S4100000_50.s2;
        String str3 = aLambdaS4S4100000_50.s3;
        String str4 = aLambdaS4S4100000_50.s0;
        Function1 function1 = (Function1) aLambdaS4S4100000_50.l4;
        HashMap<String, String> map = new HashMap<>();
        if (str != null) {
            map.put("music_id", str);
        }
        if (str2 != null) {
            map.put("from_prop_id", str2);
        }
        if (str3 != null) {
            map.put("camera_direction", String.valueOf(new C0RRJ().LIZ()));
            map.put("shoot_way", str3);
        }
        if (str4 != null) {
            map.put("creation_id", str4);
        }
        if (function1 != null) {
            function1.invoke(map);
        }
        c19785612Mp.LIZ = map;
        HashMap<String, List<String>> map2 = new HashMap<>();
        map2.put("default", CollectionsKt__CollectionsKt.arrayListOf("/effect/api/panel/info/", "/effect/api/panel/info/v2", "/category/effects", "/effect/api/hoteffects", "/effect/api/panel/tryGetInfo", "/effect/api/panel/infoAndCategoryEffectsPaged", "/effect/api/category/page/effects"));
        c19785612Mp.LIZIZ = map2;
        effectplatform.setEffectNetWorker(c19785612Mp);
        effectplatform.setEffectFetcher(new InterfaceC2314811FcS() { // from class: X.1Fd1
            public final C2314861FcX LIZ = AlgorithmResourceManager.Companion.getInstance().LIZJ();
            public final DownloadABTest LIZIZ = new DownloadABTest(EffectParallelDownloadPanels.INSTANCE.getDefaultValue());

            @Override // X.InterfaceC2314811FcS
            public final C2314901Fcb<C2316131Fea> fetchEffect(C2301681EwN arguments) {
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                TENativeLibsLoader.loadLibrary();
                arguments.LIZLLL = this.LIZIZ;
                return this.LIZ.fetchEffect(arguments);
            }
        });
        effectplatform.setInsertHead(true);
        effectplatform.setInsertHeadPanels(EffectParallelDownloadPanels.INSTANCE.getDefaultValue());
        effectplatform.setByteBenchExtraParams(EpByteBenchExtraParamsAB.isEnabled());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S4100000_50(String str, String str2, String str3, ImageInterceptor.CompletionHandler completionHandler, String str4, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s3 = str2;
        this.s2 = str3;
        this.l4 = completionHandler;
        this.s1 = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S4100000_50(String str, String str2, String str3, String str4, String str5, Function1<? super HashMap<String, String>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s1 = str;
        this.s2 = str2;
        this.s3 = str3;
        this.s0 = str4;
        this.l4 = str5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S4100000_50(String str, PageFinder pageFinder, String str2, String str3, String str4, int i) {
        super(1);
        this.$t = i;
        this.s3 = str;
        this.l4 = pageFinder;
        this.s0 = str2;
        this.s1 = str3;
        this.s2 = str4;
    }
}
