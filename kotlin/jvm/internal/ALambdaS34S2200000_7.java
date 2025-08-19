package kotlin.jvm.internal;

import X.C0E62;
import X.C0E63;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.init.IYataSdkConfig;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.shopping.sku.common.function.SkuCommonPreviewImgFunction;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS34S2200000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS34S2200000_7 aLambdaS34S2200000_7) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        YataSDK.INSTANCE.getClass();
        IYataSdkConfig iYataSdkConfigLIZ = YataSDK.LIZ();
        if (iYataSdkConfigLIZ != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
            jSONObject.put("yata_version", "1.21.0");
            jSONObject.put("biz_code", aLambdaS34S2200000_7.s0);
            jSONObject.put("type", aLambdaS34S2200000_7.s1);
            for (Map.Entry entry : ((Map) aLambdaS34S2200000_7.l3).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            JSONObject jSONObject2 = (JSONObject) aLambdaS34S2200000_7.l2;
            if (jSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            iYataSdkConfigLIZ.LIZ("yata_biz_monitor", jSONObject);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS34S2200000_7 aLambdaS34S2200000_7) {
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke targetSpecItemId:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS34S2200000_7.l2).element);
        SkuCommonLog.LIZJ("SkuCommonPreviewImgFunction", StringBuilderCache.release(sb));
        AbsYataEventCenter absYataEventCenterLJIIJJI = ((SkuCommonPreviewImgFunction) aLambdaS34S2200000_7.l3).LIZLLL.LJIIJJI();
        C0E63 c0e63 = C0E62.LIZIZ;
        YaTaInstance yaTaInstance = ((SkuCommonPreviewImgFunction) aLambdaS34S2200000_7.l3).LIZLLL;
        String str = aLambdaS34S2200000_7.s1;
        String str2 = aLambdaS34S2200000_7.s0;
        Object obj = ((Ref.ObjectRef) aLambdaS34S2200000_7.l2).element;
        if (obj == null) {
            obj = "";
        }
        absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance, null, str, str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("spec_item_id", obj)), "SkuCommonPreviewImgFunction"));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS34S2200000_7(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, SkuCommonPreviewImgFunction skuCommonPreviewImgFunction, String str, String str2) {
        super(0);
        this.$t = str2;
        this.l2 = objectRef;
        this.l3 = objectRef2;
        this.s1 = skuCommonPreviewImgFunction;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS34S2200000_7(String str, String str2, Map map, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = map;
        this.l2 = jSONObject;
    }
}
