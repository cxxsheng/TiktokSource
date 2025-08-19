package kotlin.jvm.internal;

import X.C1HPL;
import X.C2269391DlO;
import X.C2283011EHo;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.ECTransferInterceptorEvent;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.SchemaFromDolphinInNative;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductCard;
import com.ss.android.ugc.aweme.feed.model.productcard.ProductPrice;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class ALambdaS52S0200100_49 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0200100_49 aLambdaS52S0200100_49, Object obj) throws JSONException {
        Long lValueOf;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = (JSONObject) obj;
        ECTransferInterceptorEvent eCTransferInterceptorEventLIZLLL = ((SchemaFromDolphinInNative) aLambdaS52S0200100_49.l1).LIZLLL();
        if (jSONObject != null) {
            lValueOf = Long.valueOf(jSONObject.optLong("status_code"));
        } else {
            lValueOf = null;
        }
        eCTransferInterceptorEventLIZLLL.LIZLLL = lValueOf;
        ECTransferInterceptorEvent eCTransferInterceptorEventLIZLLL2 = ((SchemaFromDolphinInNative) aLambdaS52S0200100_49.l1).LIZLLL();
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) == null || (strOptString = jSONObjectOptJSONObject.optString("logid")) == null) {
            strOptString = "";
        }
        eCTransferInterceptorEventLIZLLL2.getClass();
        eCTransferInterceptorEventLIZLLL2.LJ = strOptString;
        if (jSONObject != null) {
            jSONObject.putOpt("net_time", Long.valueOf(System.currentTimeMillis() - aLambdaS52S0200100_49.j2));
            SchemaFromDolphinInNative schemaFromDolphinInNative = (SchemaFromDolphinInNative) aLambdaS52S0200100_49.l1;
            C2269391DlO c2269391DlO = (C2269391DlO) aLambdaS52S0200100_49.l0;
            synchronized (schemaFromDolphinInNative.LJIIJJI) {
                schemaFromDolphinInNative.LJIILIIL = jSONObject;
                schemaFromDolphinInNative.LJIIIZ(c2269391DlO);
            }
            ((SchemaFromDolphinInNative) aLambdaS52S0200100_49.l1).LIZLLL().LJIIJ = Long.valueOf(System.currentTimeMillis() - aLambdaS52S0200100_49.j2);
        } else {
            ((SchemaFromDolphinInNative) aLambdaS52S0200100_49.l1).LJIIJ((C2269391DlO) aLambdaS52S0200100_49.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S0200100_49 aLambdaS52S0200100_49, Object obj) {
        long jLongValue;
        String string;
        Long minPrice;
        Long maxPrice;
        C2283011EHo builder = (C2283011EHo) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LIZJ = aLambdaS52S0200100_49.j2;
        if (Intrinsics.areEqual(((C1HPL) aLambdaS52S0200100_49.l1).j, "2")) {
            builder.LIZ.setTextSize(22.0f);
            builder.LIZIZ = UIUtils.sp2px(((C1HPL) aLambdaS52S0200100_49.l1).b, 22.0f);
            builder.LJII = 1.0f;
            builder.LJ = 0.5454f;
        } else {
            builder.LIZ.setTextSize(18.0f);
            builder.LIZIZ = UIUtils.sp2px(((C1HPL) aLambdaS52S0200100_49.l1).b, 18.0f);
            builder.LJII = 0.8f;
            builder.LJ = 0.666f;
            builder.LJIJJ = 0.666f;
            ProductPrice priceModel = ((ProductCard) aLambdaS52S0200100_49.l0).getPriceModel();
            long jLongValue2 = 0;
            if (priceModel != null && (maxPrice = priceModel.getMaxPrice()) != null) {
                jLongValue = maxPrice.longValue();
            } else {
                jLongValue = 0;
            }
            ProductPrice priceModel2 = ((ProductCard) aLambdaS52S0200100_49.l0).getPriceModel();
            if (priceModel2 != null && (minPrice = priceModel2.getMinPrice()) != null) {
                jLongValue2 = minPrice.longValue();
            }
            if (jLongValue > jLongValue2) {
                string = ((C1HPL) aLambdaS52S0200100_49.l1).b.getString(R.string.__res_0x7f111a91);
            } else {
                string = "";
            }
            builder.LJIJ = string;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0200100_49(long j, C1HPL c1hpl, ProductCard productCard, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c1hpl;
        this.l0 = productCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0200100_49(SchemaFromDolphinInNative schemaFromDolphinInNative, long j, C2269391DlO c2269391DlO, int i) {
        super(1);
        this.$t = i;
        this.l1 = schemaFromDolphinInNative;
        this.j2 = j;
        this.l0 = c2269391DlO;
    }
}
