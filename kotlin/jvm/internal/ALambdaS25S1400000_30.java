package kotlin.jvm.internal;

import X.C1429510nC6;
import X.C1429770nCW;
import X.C1470640oGR;
import X.InterfaceC1430280nDL;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.live.browser.jsbridge.ApiHookImpl;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.impl.interceptor.RequestInterceptorConstants;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;

/* loaded from: classes25.dex */
public class ALambdaS25S1400000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS25S1400000_30 aLambdaS25S1400000_30, Object obj) {
        String url = (String) obj;
        Intrinsics.checkNotNullParameter(url, "url");
        ExplainCardSettingContextService explainCardSettingContextService = (ExplainCardSettingContextService) aLambdaS25S1400000_30.l4;
        ShelfInfo shelfInfo = (ShelfInfo) aLambdaS25S1400000_30.l3;
        ShelfCardInfo shelfCardInfo = (ShelfCardInfo) aLambdaS25S1400000_30.l1;
        Intrinsics.checkNotNull(shelfCardInfo);
        explainCardSettingContextService.LJII(ShelfInfo.LIZ(shelfInfo, null, CollectionsKt__CollectionsKt.mutableListOf(ShelfCardInfo.LJFF(shelfCardInfo, null, null, url, null, false, null, 0L, 0, null, null, null, 0, null, null, url, aLambdaS25S1400000_30.s0, null, 0, 0, 1073741807, 7)), false, null, null, null, 1048573), (C1470640oGR) aLambdaS25S1400000_30.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS25S1400000_30 aLambdaS25S1400000_30, Object obj) throws IOException {
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDL;
        JsonObject jsonObjectLJIIIZ;
        String asString;
        byte[] byteArray;
        String str;
        String asString2;
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDLPost;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FetchTimingSession fetchTimingSession = ((C1429510nC6) aLambdaS25S1400000_30.l4).c;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordNetStartTiming();
        }
        if (it.hashCode() == 3446944 && it.equals("post")) {
            C1429510nC6 c1429510nC6 = (C1429510nC6) aLambdaS25S1400000_30.l4;
            String str2 = aLambdaS25S1400000_30.s0;
            JsonObject jsonObject = (JsonObject) aLambdaS25S1400000_30.l1;
            JsonObject jsonObject2 = (JsonObject) ((Ref.ObjectRef) aLambdaS25S1400000_30.l3).element;
            JsonObject jsonObject3 = (JsonObject) aLambdaS25S1400000_30.l2;
            c1429510nC6.getClass();
            JsonObject jsonObjectLIZ = RequestInterceptorConstants.LIZ(jsonObject3);
            JsonElement jsonElement = jsonObject.get("Content-Type");
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            if (Intrinsics.areEqual(asString, "application/json")) {
                String string = jsonObjectLIZ.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                byteArray = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(byteArray, "getBytes(...)");
                str = "application/json; charset=UTF-8";
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObjectLIZ.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
                    JsonElement jsonElement2 = (JsonElement) entry.getValue();
                    if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                        asString2 = "";
                    }
                    String strEncode2 = URLEncoder.encode(asString2, "UTF-8");
                    Intrinsics.checkNotNull(strEncode);
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    byte[] bytes = strEncode.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byteArrayOutputStream.write(bytes);
                    byteArrayOutputStream.write(61);
                    Intrinsics.checkNotNull(strEncode2);
                    Charset charsetForName2 = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
                    byte[] bytes2 = strEncode2.getBytes(charsetForName2);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byteArrayOutputStream.write(bytes2);
                }
                byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                str = "application/x-www-form-urlencoded; charset=UTF-8";
            }
            if (C1429770nCW.LIZ.getValue().booleanValue()) {
                interfaceC1430280nDLPost = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).post(ApiHookImpl.LIZ(c1429510nC6.LJIIIIZZ(jsonObject2, str2)), c1429510nC6.LJIIJ(jsonObject), str, byteArray);
            } else {
                interfaceC1430280nDLPost = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).post(ApiHookImpl.LIZ(c1429510nC6.LJIIIIZZ(jsonObject2, str2)), c1429510nC6.LJIIJ(jsonObject), str, byteArray);
            }
            HttpResponse httpResponseLIZ = interfaceC1430280nDLPost.LIZ();
            Intrinsics.checkNotNull(httpResponseLIZ);
            jsonObjectLJIIIZ = C1429510nC6.LJIIIZ(httpResponseLIZ);
        } else {
            C1429510nC6 c1429510nC62 = (C1429510nC6) aLambdaS25S1400000_30.l4;
            String str3 = aLambdaS25S1400000_30.s0;
            JsonObject jsonObject4 = (JsonObject) aLambdaS25S1400000_30.l1;
            JsonObject jsonObject5 = (JsonObject) ((Ref.ObjectRef) aLambdaS25S1400000_30.l3).element;
            c1429510nC62.getClass();
            if (C1429770nCW.LIZ.getValue().booleanValue()) {
                interfaceC1430280nDL = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).get(ApiHookImpl.LIZ(c1429510nC62.LJIIIIZZ(jsonObject5, str3)), c1429510nC62.LJIIJ(jsonObject4));
            } else {
                interfaceC1430280nDL = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).get(ApiHookImpl.LIZ(c1429510nC62.LJIIIIZZ(jsonObject5, str3)), c1429510nC62.LJIIJ(jsonObject4));
            }
            HttpResponse httpResponseLIZ2 = interfaceC1430280nDL.LIZ();
            Intrinsics.checkNotNull(httpResponseLIZ2);
            jsonObjectLJIIIZ = C1429510nC6.LJIIIZ(httpResponseLIZ2);
        }
        FetchTimingSession fetchTimingSession2 = ((C1429510nC6) aLambdaS25S1400000_30.l4).c;
        if (fetchTimingSession2 != null) {
            fetchTimingSession2.recordNetEndTiming();
        }
        return jsonObjectLJIIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS25S1400000_30(C1429510nC6 c1429510nC6, C1429510nC6 c1429510nC62, String str, JsonObject jsonObject, Ref.ObjectRef<JsonObject> objectRef, JsonObject jsonObject2) {
        super(1);
        this.$t = jsonObject2;
        this.l4 = c1429510nC6;
        this.s0 = c1429510nC62;
        this.l1 = str;
        this.l3 = jsonObject;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS25S1400000_30(ExplainCardSettingContextService explainCardSettingContextService, ShelfInfo shelfInfo, ShelfCardInfo shelfCardInfo, String str, C1470640oGR c1470640oGR, int i) {
        super(1);
        this.$t = i;
        this.l4 = explainCardSettingContextService;
        this.l3 = shelfInfo;
        this.l1 = shelfCardInfo;
        this.s0 = str;
        this.l2 = c1470640oGR;
    }
}
