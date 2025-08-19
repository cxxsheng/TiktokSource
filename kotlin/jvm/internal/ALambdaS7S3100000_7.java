package kotlin.jvm.internal;

import X.C0D0T;
import X.C348120De3;
import com.bytedance.android.ec.common.impl.sku.AddCartDirectlyHelper;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.model.event.CartCountChangeEvent;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS7S3100000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    /* JADX WARN: Removed duplicated region for block: B:28:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS7S3100000_7 r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S3100000_7.invoke$0(kotlin.jvm.internal.ALambdaS7S3100000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S3100000_7 aLambdaS7S3100000_7, Object obj) {
        String str;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        int iOptInt;
        String strOptString2;
        int iOptInt2;
        List list;
        String imageUrl;
        String strOptString3;
        try {
            jSONObject = new JSONObject((String) obj);
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("cart_id");
            } else {
                strOptString = null;
            }
            iOptInt = jSONObject.optInt("status_code");
            strOptString2 = jSONObject.optString("msg");
            iOptInt2 = jSONObject.optInt("cart_num", -1);
            if (iOptInt2 == -1) {
                if (jSONObjectOptJSONObject != null) {
                    iOptInt2 = jSONObjectOptJSONObject.optInt("cart_num");
                } else {
                    iOptInt2 = 0;
                }
            }
            try {
                JsonUtil jsonUtil = JsonUtil.INSTANCE;
                String strOptString4 = jSONObject.optString("cart_num_with_business_line");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                CartNumWithBusinessLine[] cartNumWithBusinessLineArr = (CartNumWithBusinessLine[]) jsonUtil.fromJson(strOptString4, CartNumWithBusinessLine[].class);
                if (cartNumWithBusinessLineArr != null) {
                    list = ArraysKt___ArraysKt.toList(cartNumWithBusinessLineArr);
                } else {
                    list = null;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.SkuViewModel$addShopCartNew$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                list = null;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (iOptInt == 0) {
                EventBus eventBus = EventBus.getDefault();
                SkuItemInfoVO skuItemInfoVONl1 = ((SkuViewModel) aLambdaS7S3100000_7.l3).nl1();
                if (skuItemInfoVONl1 != null) {
                    imageUrl = skuItemInfoVONl1.getImageUrl();
                } else {
                    imageUrl = null;
                }
                Integer numValueOf = Integer.valueOf(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSceneType());
                String productId = ((SkuViewModel) aLambdaS7S3100000_7.l3).b.getProductId();
                if (productId == null) {
                    productId = "";
                }
                String str2 = aLambdaS7S3100000_7.s0;
                String str3 = aLambdaS7S3100000_7.s1;
                if (jSONObjectOptJSONObject != null) {
                    strOptString3 = jSONObjectOptJSONObject.optString("after_add_jump_url");
                } else {
                    strOptString3 = null;
                }
                eventBus.post(new AddShopCartSuccessEvent(iOptInt2, imageUrl, numValueOf, productId, list, str2, str3, null, null, null, null, null, null, null, strOptString3, false, strOptString));
                EventBus.getDefault().post(new CartCountChangeEvent(iOptInt2));
                SkuViewModel skuViewModel = (SkuViewModel) aLambdaS7S3100000_7.l3;
                skuViewModel.Bl1(Integer.valueOf(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSceneType()), aLambdaS7S3100000_7.s2, skuViewModel.b.getProductId(), strOptString);
                if (C348120De3.LIZ(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSkuSessionId())) {
                    AddCartDirectlyHelper.LJ(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSkuSessionId(), jSONObject);
                } else {
                    AddCartDirectlyHelper.LIZLLL(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getProductId(), Integer.valueOf(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSceneType()), ((SkuViewModel) aLambdaS7S3100000_7.l3).b.getPromotionId(), jSONObject);
                }
                if (((SkuViewModel) aLambdaS7S3100000_7.l3).b.getStandardAddCartToastType() == 1) {
                    SkuViewModel skuViewModel2 = (SkuViewModel) aLambdaS7S3100000_7.l3;
                    skuViewModel2.fl1(skuViewModel2.rl1(R.string.__res_0x7f11822b));
                }
                ((SkuViewModel) aLambdaS7S3100000_7.l3).el1(3);
                ECProcessMonitor.LIZ.getClass();
                ECProcessMonitor.LIZJ("ec_sku").LJI();
            } else {
                if (C348120De3.LIZ(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSkuSessionId())) {
                    AddCartDirectlyHelper.LJ(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSkuSessionId(), jSONObject);
                } else {
                    AddCartDirectlyHelper.LIZLLL(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getProductId(), Integer.valueOf(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSceneType()), ((SkuViewModel) aLambdaS7S3100000_7.l3).b.getPromotionId(), jSONObject);
                }
                ((SkuViewModel) aLambdaS7S3100000_7.l3).Cl1(strOptString2);
                ECProcessMonitor.LIZ.getClass();
                C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_sku"), iOptInt, strOptString2, null, null, 12);
            }
        } catch (Exception e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.SkuViewModel$addShopCartNew$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            if (C348120De3.LIZ(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSkuSessionId())) {
                str = null;
                AddCartDirectlyHelper.LJ(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSkuSessionId(), null);
            } else {
                str = null;
                AddCartDirectlyHelper.LIZLLL(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getProductId(), Integer.valueOf(((SkuViewModel) aLambdaS7S3100000_7.l3).b.getSceneType()), ((SkuViewModel) aLambdaS7S3100000_7.l3).b.getPromotionId(), null);
            }
            ((SkuViewModel) aLambdaS7S3100000_7.l3).Cl1(str);
            ECProcessMonitor.LIZ.getClass();
            C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_sku"), -5, str, str, str, 14);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S3100000_7(SkuViewModel skuViewModel, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = skuViewModel;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
