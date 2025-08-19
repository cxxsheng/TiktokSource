package kotlin.jvm.internal;

import X.C0OUK;
import X.C2346411GmK;
import X.C617860O5d;
import X.C624470OUo;
import X.InterfaceC1702306eo;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridApiConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.data.network.HybridFetchDefault;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.opt.SaasHomepagePrefetch;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.SingleEmitter;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ALambdaS36S2100000_14 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS36S2100000_14 aLambdaS36S2100000_14, Object obj) {
        ExtraController extraController = (ExtraController) aLambdaS36S2100000_14.l2;
        int i = extraController.e + 1;
        extraController.e = i;
        if (i < 3 && !extraController.c) {
            extraController.LJJJJJ(aLambdaS36S2100000_14.s1, aLambdaS36S2100000_14.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS36S2100000_14 aLambdaS36S2100000_14, Object obj) {
        ExtraController extraController = (ExtraController) aLambdaS36S2100000_14.l2;
        int i = extraController.e + 1;
        extraController.e = i;
        if (((C0OUK) obj).statusCode != 0 && i < 3 && !extraController.c) {
            extraController.LJJJJJ(aLambdaS36S2100000_14.s1, aLambdaS36S2100000_14.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS36S2100000_14 aLambdaS36S2100000_14, Object obj) {
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        ((SingleEmitter) aLambdaS36S2100000_14.l2).tryOnError((Throwable) obj);
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(aLambdaS36S2100000_14.s0, aLambdaS36S2100000_14.s1).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
            value.LJI();
            value.LJIJJLI(false, null, null, null, "101");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS36S2100000_14 aLambdaS36S2100000_14, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("item_id", ((C617860O5d) aLambdaS36S2100000_14.l2).e);
        creativeMobEvent.appendParam("cover_shape", ((C617860O5d) aLambdaS36S2100000_14.l2).n);
        creativeMobEvent.appendParam("is_second_detect", ((C617860O5d) aLambdaS36S2100000_14.l2).o);
        creativeMobEvent.appendParam("detect_result", ((C617860O5d) aLambdaS36S2100000_14.l2).p);
        creativeMobEvent.appendParam("low_quality_num", ((C617860O5d) aLambdaS36S2100000_14.l2).q);
        creativeMobEvent.appendParam("low_quality_detail", ((C617860O5d) aLambdaS36S2100000_14.l2).r);
        String str = aLambdaS36S2100000_14.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("click_area", aLambdaS36S2100000_14.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS36S2100000_14 aLambdaS36S2100000_14, Object obj) {
        String str;
        Object objCreateFailure;
        String queryParameter;
        Map<String, ECHybridNetworkDTO> apiKeyToNetworkDTOMap;
        ECHybridNetworkDTO eCHybridNetworkDTO;
        Response response = (Response) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] bArrProvideBytes = response.provideBytes();
        if (bArrProvideBytes != null) {
            Charset charsetForName = Charset.forName("utf-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            str = new String(bArrProvideBytes, charsetForName);
        } else {
            str = null;
        }
        final SaasHomepagePrefetch saasHomepagePrefetch = (SaasHomepagePrefetch) aLambdaS36S2100000_14.l2;
        String str2 = aLambdaS36S2100000_14.s1;
        String str3 = aLambdaS36S2100000_14.s0;
        try {
            ECHybridConfigDTO eCHybridConfigDTO = (ECHybridConfigDTO) new Gson().fromJson(str, ECHybridConfigDTO.class);
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("homepage");
            ECHybridApiConfigDTO apiConfig = eCHybridConfigDTO.getApiConfig();
            if (apiConfig != null && (apiKeyToNetworkDTOMap = apiConfig.getApiKeyToNetworkDTOMap()) != null && (eCHybridNetworkDTO = apiKeyToNetworkDTOMap.get("homepage")) != null) {
                ((HybridFetchDefault) saasHomepagePrefetch.LIZIZ.getValue()).LJIIIIZZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("homepage", eCHybridNetworkDTO)));
            }
            saasHomepagePrefetch.LJ = true;
            ((HybridFetchDefault) saasHomepagePrefetch.LIZIZ.getValue()).fetchList(listListOf, new ECHybridNetworkTask.Callback() { // from class: X.0Mrl
                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str4, String str5, boolean z) {
                    C582800Mmh.LIZIZ(str4, str5, eCHybridNetworkVO);
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(t2, "t");
                    SaasHomepagePrefetch saasHomepagePrefetch2 = saasHomepagePrefetch;
                    synchronized (saasHomepagePrefetch2.LIZJ) {
                        Function0<Unit> function0 = saasHomepagePrefetch2.LJI;
                        if (function0 != null) {
                            function0.invoke();
                        } else {
                            saasHomepagePrefetch2.LJ = false;
                            saasHomepagePrefetch2.LIZLLL = null;
                        }
                    }
                }

                @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                public final void LIZLLL(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                    SaasHomepagePrefetch saasHomepagePrefetch2 = saasHomepagePrefetch;
                    synchronized (saasHomepagePrefetch2.LIZJ) {
                        if (Intrinsics.areEqual(apiKey, "homepage") && result.length() > 0) {
                            try {
                                HomePageDTO homePageDTO = (HomePageDTO) C591350N1e.LIZJ().fromJson(result, HomePageDTO.class);
                                Unit unit = null;
                                if (homePageDTO != null) {
                                    Function2<? super String, ? super HomePageDTO, Unit> function2 = saasHomepagePrefetch2.LJFF;
                                    if (function2 != null) {
                                        function2.invoke(result, homePageDTO);
                                        saasHomepagePrefetch2.LJFF = null;
                                        saasHomepagePrefetch2.LJI = null;
                                    } else {
                                        saasHomepagePrefetch2.LIZLLL = new Pair<>(result, homePageDTO);
                                    }
                                    unit = Unit.INSTANCE;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.op.SaasHomepagePrefetch$reqeuestCallback$1", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            saasHomepagePrefetch2.LJ = false;
                        }
                    }
                }
            });
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("page_name", saasHomepagePrefetch.LIZ.LIZ);
                jSONObject.putOpt("gyl_request_id", str2);
                if (str3 != null && (queryParameter = Uri.parse(str3).getQueryParameter("url")) != null) {
                    jSONObject.putOpt("url", queryParameter);
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ies_ecommerce_preload_request_gyl", jSONObject, "com.bytedance.android.shopping.mall.feed.opt.SaasHomepagePrefetch", "com.bytedance.android.shopping.mall.feed.opt.SaasHomepagePrefetch$startPrefetch$1", "invoke", "(Lcom/bytedance/forest/model/Response;)V", "0");
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.op.SaasHomepagePrefetch$startPrefetch$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1866constructorimpl(Result.m1865boximpl(objCreateFailure));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ma.f.op.SaasHomepagePrefetch$startPrefetch$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S2100000_14(SaasHomepagePrefetch saasHomepagePrefetch, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = saasHomepagePrefetch;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S2100000_14(C617860O5d c617860O5d, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c617860O5d;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS36S2100000_14(ExtraController extraController, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = extraController;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS36S2100000_14(SingleEmitter singleEmitter, SingleEmitter<C624470OUo> singleEmitter2, String str, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = singleEmitter;
        this.s0 = singleEmitter2;
        this.s1 = str;
    }
}
