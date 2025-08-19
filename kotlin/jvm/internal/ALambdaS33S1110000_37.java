package kotlin.jvm.internal;

import X.C1016670cSE;
import X.C1016680cSF;
import X.C1016710cSI;
import X.C1293620jev;
import X.C1293640jex;
import X.C1903360zWN;
import X.C1903370zWO;
import X.C1903540zWf;
import X.C1908330zeO;
import X.C1908370zeS;
import X.C1910320zhb;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.request.DowngradeReason;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.poi.dito.container.api.DitoContainerApi;
import com.bytedance.locallife.poi.dito.mob.DitoPoiApiMonitorHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.dito.container.api.DitoContainerApi;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLynxView;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS33S1110000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S1110000_37 aLambdaS33S1110000_37) {
        C1908330zeO c1908330zeO = DitoContainerApi.DitoContainerApiRequest.LIZ;
        String uuid = aLambdaS33S1110000_37.s0;
        boolean z = aLambdaS33S1110000_37.z2;
        DitoViewModel ditoViewModel = ((DitoContainerApi) aLambdaS33S1110000_37.l1).LIZ;
        c1908330zeO.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return (DitoContainerApi.DitoContainerApiRequest) HostServiceUtilsKt.LJJIJLIJ().LJIIIIZZ(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), z, DitoContainerApi.DitoContainerApiRequest.class, CollectionsKt__CollectionsKt.listOf((Object[]) new Interceptor[]{new C1903370zWO(uuid), new C1903540zWf(new DitoPoiApiMonitorHandler()), new C1293640jex(new ALambdaS921S0100000_37(ditoViewModel, 264))}), "dito_common_container", new C1293620jev(), uuid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S1110000_37 aLambdaS33S1110000_37) {
        C1908370zeS c1908370zeS = DitoContainerApi.DitoContainerApiRequest.LIZ;
        String uuid = aLambdaS33S1110000_37.s0;
        boolean z = aLambdaS33S1110000_37.z2;
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel = ((com.ss.android.ugc.aweme.dito.container.api.DitoContainerApi) aLambdaS33S1110000_37.l1).LIZ;
        c1908370zeS.getClass();
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        C1016710cSI c1016710cSILIZ = C1016680cSF.LIZ(API_URL_PREFIX_SI, z);
        c1016710cSILIZ.LIZ.addInterceptor(new C1903360zWN(uuid));
        c1016710cSILIZ.LIZ.addInterceptor(new PoiConnectMonitorInterceptor());
        final ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(ditoViewModel, 329);
        c1016710cSILIZ.LIZ.addInterceptor(new Interceptor(aLambdaS921S0100000_37) { // from class: X.0jf1
            public static final boolean b = AwemeDitoSettings.LIZ().getDitoChunkInterceptorCheckState();
            public final Function1<Throwable, Unit> a;

            {
                this.a = aLambdaS921S0100000_37;
            }

            @Override // com.bytedance.retrofit2.intercept.Interceptor
            public final SsResponse<?> intercept(Interceptor.Chain chain) {
                String str;
                Object next;
                InterfaceC1293700jf3 interfaceC1293700jf3;
                Function1<Throwable, Unit> function1;
                boolean z2;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request request = chain.request();
                Intrinsics.checkNotNullExpressionValue(request, "request(...)");
                if (b) {
                    MutableRequest mutableRequest = new MutableRequest(request);
                    String strLIZJ = mutableRequest.LIZJ.LIZJ("Dito-Use-Chunk");
                    Dito dito = Dito.LIZ;
                    if (Dito.LIZ().LIZ(C1293730jf6.class) != null && ABManager.getInstance().getIntValue(true, "poi_detail_request_chunk", 31744, 0) == 1) {
                        if (strLIZJ == null) {
                            strLIZJ = "-2";
                        }
                    } else {
                        strLIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    String url = request.getUrl();
                    if (url != null && StringsKt__StringsKt.contains((CharSequence) url, (CharSequence) "dito_retry", true)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (C1293720jf5.LIZ >= AwemeDitoSettings.LIZ().getDitoChunkDowngradeThreshold() || !(!z2)) {
                        strLIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    boolean z3 = mutableRequest.LJI;
                    try {
                        boolean zAreEqual = Intrinsics.areEqual(strLIZJ, ProfileManager.VERSION);
                        if (z3 != zAreEqual) {
                            Field declaredField = Request.class.getDeclaredField("responseStreaming");
                            declaredField.setAccessible(true);
                            declaredField.set(request, Boolean.valueOf(zAreEqual));
                            mutableRequest.LJI = zAreEqual;
                        }
                        if (zAreEqual) {
                            mutableRequest.LIZJ.LJFF("Dito-Use-Chunk", strLIZJ);
                        } else {
                            mutableRequest.LIZJ.LJ("Dito-Use-Chunk");
                        }
                        mutableRequest.LIZIZ(C1293690jf2.class, new C1293690jf2(strLIZJ, null));
                        Result.m1866constructorimpl(mutableRequest);
                        objCreateFailure = mutableRequest;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.req1.chu5", "hre", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        mutableRequest.LJI = z3;
                        if (!Intrinsics.areEqual(ProfileManager.VERSION, strLIZJ)) {
                            mutableRequest.LIZJ.LJ("Dito-Use-Chunk");
                        } else {
                            mutableRequest.LIZJ.LJFF("Dito-Use-Chunk", strLIZJ);
                        }
                        mutableRequest.LIZIZ(C1293690jf2.class, new C1293690jf2("-3", thM1869exceptionOrNullimpl));
                    }
                    request = mutableRequest.LIZ();
                }
                SsResponse<?> response = chain.proceed(request);
                String str2 = "";
                if (response != null) {
                    Object objBody = response.body();
                    if ((objBody instanceof InterfaceC1293700jf3) && (interfaceC1293700jf3 = (InterfaceC1293700jf3) objBody) != null) {
                        C1293690jf2 c1293690jf2 = (C1293690jf2) request.tag(C1293690jf2.class);
                        if (c1293690jf2 != null) {
                            interfaceC1293700jf3.getExtra().put("Dito-Use-Chunk", c1293690jf2.LIZ);
                            if (Intrinsics.areEqual(c1293690jf2.LIZ, "-3") && (function1 = this.a) != null) {
                                function1.invoke(c1293690jf2.LIZIZ);
                            }
                        }
                        interfaceC1293700jf3.getExtra().put("content-type", C357780Dtd.LIZ(response, "content-type", false, 6));
                        Map<String, Object> extra = interfaceC1293700jf3.getExtra();
                        String url2 = request.getUrl();
                        if (url2 == null) {
                            url2 = "";
                        }
                        extra.put("url", url2);
                        interfaceC1293700jf3.getExtra().put("x-tt-logid", C357780Dtd.LIZ(response, "x-tt-logid", false, 6));
                        interfaceC1293700jf3.getExtra().put("tt_api_type", C357780Dtd.LIZ(response, "tt_api_type", false, 6));
                        if (Intrinsics.areEqual(interfaceC1293700jf3.getExtra().get("tt_api_type"), "0")) {
                            interfaceC1293700jf3.LIZ(DowngradeReason.SELF_DOWNGRADE);
                        } else if (Intrinsics.areEqual(interfaceC1293700jf3.getExtra().get("tt_api_type"), GeckoXAdapter.INVALID_BUCKET_ID)) {
                            interfaceC1293700jf3.LIZ(DowngradeReason.NOT_OPEN);
                        } else if (!StringsKt__StringsJVMKt.equals("STREAM_FORECAST", C357780Dtd.LIZ(response, "tt_api_type", true, 2), true)) {
                            interfaceC1293700jf3.LIZ(DowngradeReason.RESPONSE_NOT_SUPPORT);
                        } else {
                            interfaceC1293700jf3.enable();
                        }
                    }
                }
                Intrinsics.checkNotNull(response);
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(response, "response");
                C1293690jf2 c1293690jf22 = (C1293690jf2) request.tag(C1293690jf2.class);
                if (c1293690jf22 != null) {
                    str = c1293690jf22.LIZ;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, ProfileManager.VERSION) && request.isResponseStreaming()) {
                    if (!response.isSuccessful()) {
                        C1293720jf5.LIZ++;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String url3 = request.getUrl();
                        if (url3 != null) {
                            str2 = url3;
                        }
                        linkedHashMap.put("url", str2);
                        linkedHashMap.put("count", Integer.valueOf(C1293720jf5.LIZ));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(response.code());
                        sb.append(',');
                        sb.append(response.message());
                        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb));
                        List<Header> listHeaders = response.headers();
                        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                        Iterator<T> it = listHeaders.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (StringsKt__StringsJVMKt.equals("x-tt-logid", ((Header) next).getName(), true)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Header header = (Header) next;
                        if (header != null) {
                            linkedHashMap.put(header.getName(), header.getValue());
                        }
                        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonProvider.CC.get().getGson(), linkedHashMap);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                        C1002310c54.LIZLLL("DitoChunkException", jSONObjectAnyToJSONObject);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("=====================");
                        sb2.append(C1293720jf5.LIZ);
                        sb2.append(",request chunk error.code:");
                        sb2.append(response.code());
                        sb2.append(',');
                        sb2.append(response.message());
                        StringBuilderCache.release(sb2);
                    } else {
                        C1293720jf5.LIZIZ++;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("=====================");
                        sb3.append(C1293720jf5.LIZIZ);
                        sb3.append(",request chunk success");
                        StringBuilderCache.release(sb3);
                        return response;
                    }
                }
                return response;
            }
        });
        c1016710cSILIZ.LIZ();
        return (DitoContainerApi.DitoContainerApiRequest) c1016710cSILIZ.LIZIZ().LIZ(DitoContainerApi.DitoContainerApiRequest.class);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S1110000_37 aLambdaS33S1110000_37) throws JSONException {
        String str;
        long version;
        ResourceInfo resourceInfo;
        C1910320zhb c1910320zhb;
        MutableLiveData mutableLiveDataLJJJJZ = ((PoiDetailLynxView) aLambdaS33S1110000_37.l1).getDataCenter().LJJJJZ(1, "lynx_fmp_live_data");
        JSONObject jSONObject = new JSONObject();
        ?? model = ((PoiDetailLynxView) aLambdaS33S1110000_37.l1).getModel();
        if (model == 0 || (c1910320zhb = model.LIZIZ) == null || (str = c1910320zhb.LIZIZ) == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("viewTag", str).put("isSuccess", ProfileManager.VERSION).put("bundleName", aLambdaS33S1110000_37.s0).put("height", ((PoiDetailLynxView) aLambdaS33S1110000_37.l1).getHeight());
        IPoiLynxKitDelegate iPoiLynxKitDelegate = ((PoiDetailLynxView) aLambdaS33S1110000_37.l1).W;
        if (iPoiLynxKitDelegate != null && (resourceInfo = iPoiLynxKitDelegate.getResourceInfo()) != null) {
            version = resourceInfo.getVersion();
        } else {
            version = -1;
        }
        mutableLiveDataLJJJJZ.setValue(jSONObjectPut.put("geckoId", version).put("fmpInvalid", aLambdaS33S1110000_37.z2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1110000_37(String str, boolean z, com.ss.android.ugc.aweme.dito.container.api.DitoContainerApi ditoContainerApi, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = ditoContainerApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1110000_37(String str, boolean z, com.bytedance.locallife.poi.dito.container.api.DitoContainerApi ditoContainerApi, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = ditoContainerApi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S1110000_37(PoiDetailLynxView poiDetailLynxView, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = poiDetailLynxView;
        this.s0 = str;
        this.z2 = z;
    }
}
