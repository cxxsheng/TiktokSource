package kotlin.jvm.internal;

import X.C155P;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.ec.core.address.api.GetAddressResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.services.LazyMiniAppService;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS32S1101000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S1101000_51 aLambdaS32S1101000_51, Object obj) {
        String str = (String) obj;
        HashMap map = new HashMap();
        if (str != null) {
            map.put("preload_degrade_reason", str);
        }
        ((LazyMiniAppService) aLambdaS32S1101000_51.l1).getService().preloadMiniApp(aLambdaS32S1101000_51.s0, aLambdaS32S1101000_51.i2, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S1101000_51 aLambdaS32S1101000_51, Object obj) {
        AddressItemVO addressItemVO;
        JSONObject addressVO;
        GetAddressResponse getAddressResponse = (GetAddressResponse) obj;
        List<AddressItemVO> addressList = getAddressResponse.getAddressList();
        if (addressList != null && (addressItemVO = (AddressItemVO) CollectionsKt___CollectionsKt.firstOrNull((List) addressList)) != null && (addressVO = addressItemVO.getAddressVO()) != null) {
            ((Function2) aLambdaS32S1101000_51.l1).invoke(addressVO, null);
        } else {
            String str = aLambdaS32S1101000_51.s0;
            int i = aLambdaS32S1101000_51.i2;
            Function2 function2 = (Function2) aLambdaS32S1101000_51.l1;
            C155P.LIZIZ("read_address", Integer.valueOf(getAddressResponse.getStatusCode()), getAddressResponse.getLogId(), true);
            AddressSDK addressSDK = AddressSDK.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch address fail id=");
            sb.append(str);
            sb.append(" type=");
            sb.append(i);
            sb.append(" status_code=");
            sb.append(Integer.valueOf(getAddressResponse.getStatusCode()));
            AddressSDK.LJ(StringBuilderCache.release(sb), null, 6);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch 地址为空，status_code=");
            sb2.append(Integer.valueOf(getAddressResponse.getStatusCode()));
            function2.invoke(null, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S1101000_51(LazyMiniAppService lazyMiniAppService, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = lazyMiniAppService;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS32S1101000_51(Function2 function2, Function2<? super JSONObject, ? super String, Unit> function22, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = function2;
        this.s0 = function22;
        this.i2 = str;
    }
}
