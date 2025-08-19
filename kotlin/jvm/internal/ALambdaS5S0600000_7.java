package kotlin.jvm.internal;

import X.C0D0C;
import X.C0D0G;
import X.C0DZH;
import X.C336420D0r;
import X.C336480D0x;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.bottom.BuyMeta;
import com.bytedance.android.shopping.anchorv4.dto.ConfigModel;
import com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.slice.action.SchemaUltimateBuyActionHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes53.dex */
public class ALambdaS5S0600000_7 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS5S0600000_7 aLambdaS5S0600000_7) throws JSONException {
        ((SchemaUltimateBuyActionHandler) aLambdaS5S0600000_7.l5).LIZIZ((ActionContext) aLambdaS5S0600000_7.l1, (SlcCommonAction) aLambdaS5S0600000_7.l0, (C336420D0r) aLambdaS5S0600000_7.l2, (ActionUIContext) aLambdaS5S0600000_7.l3, (ExecuteContext) aLambdaS5S0600000_7.l4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S0600000_7 aLambdaS5S0600000_7) {
        IECBuyNowService buyNowService;
        C336480D0x schemaUnion;
        SchemaUltimateBuyActionHandler schemaUltimateBuyActionHandler = (SchemaUltimateBuyActionHandler) aLambdaS5S0600000_7.l5;
        ActionContext actionContext = (ActionContext) aLambdaS5S0600000_7.l1;
        SlcCommonAction slcCommonAction = (SlcCommonAction) aLambdaS5S0600000_7.l0;
        C336420D0r c336420D0r = (C336420D0r) aLambdaS5S0600000_7.l2;
        ActionUIContext actionUIContext = (ActionUIContext) aLambdaS5S0600000_7.l3;
        ExecuteContext executeContext = (ExecuteContext) aLambdaS5S0600000_7.l4;
        schemaUltimateBuyActionHandler.getClass();
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        String strLIZJ = null;
        if (iEShoppingService != null) {
            buyNowService = iEShoppingService.getBuyNowService();
        } else {
            buyNowService = null;
        }
        CommonMeta commonMetaBl1 = schemaUltimateBuyActionHandler.a.bl1();
        if (commonMetaBl1 != null && (schemaUnion = commonMetaBl1.getSchemaUnion()) != null) {
            strLIZJ = schemaUnion.LIZJ();
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strLIZJ);
        if (strTakeIfNotEmpty == null) {
            CommonActionHandler.reportActionError$default(schemaUltimateBuyActionHandler, "ultimateBuy schema is nil", actionContext, slcCommonAction, actionUIContext, executeContext, null, null, 96, null);
        } else {
            IOrderSchema iOrderSchemaLIZ = schemaUltimateBuyActionHandler.LIZ(strTakeIfNotEmpty, c336420D0r, actionUIContext);
            if (iOrderSchemaLIZ != null) {
                if (buyNowService != null) {
                    buyNowService.prefetchOnProductDetail(iOrderSchemaLIZ);
                }
            } else {
                CommonActionHandler.reportActionError$default(schemaUltimateBuyActionHandler, "create order schema failed", actionContext, slcCommonAction, actionUIContext, executeContext, null, null, 96, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S0600000_7 aLambdaS5S0600000_7) {
        while (((JsonReader) aLambdaS5S0600000_7.l4).hasNext()) {
            String strNextName = ((JsonReader) aLambdaS5S0600000_7.l4).nextName();
            if (strNextName != null) {
                switch (strNextName.hashCode()) {
                    case -1354792126:
                        if (!strNextName.equals("config")) {
                            break;
                        } else {
                            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS5S0600000_7.l0;
                            PackTypeAdapterHelper packTypeAdapterHelper = (PackTypeAdapterHelper) aLambdaS5S0600000_7.l5;
                            JsonReader jsonReader = (JsonReader) aLambdaS5S0600000_7.l4;
                            packTypeAdapterHelper.getClass();
                            objectRef.element = C0DZH.LJI(jsonReader, new ALambdaS838S0100000_7(jsonReader, 376));
                            break;
                        }
                    case 3347973:
                        if (!strNextName.equals(MetaBox.TYPE)) {
                            break;
                        } else {
                            ((Ref.ObjectRef) aLambdaS5S0600000_7.l3).element = GsonProtectorUtils.fromJson(((PackTypeAdapterHelper) aLambdaS5S0600000_7.l5).LIZ, (JsonReader) aLambdaS5S0600000_7.l4, JsonObject.class);
                            break;
                        }
                    case 1671764162:
                        if (!strNextName.equals("display")) {
                            break;
                        } else {
                            ((Ref.ObjectRef) aLambdaS5S0600000_7.l1).element = GsonProtectorUtils.fromJson(((PackTypeAdapterHelper) aLambdaS5S0600000_7.l5).LIZ, (JsonReader) aLambdaS5S0600000_7.l4, JsonObject.class);
                            break;
                        }
                    case 1714666625:
                        if (!strNextName.equals("display_md5")) {
                            break;
                        } else {
                            ((Ref.ObjectRef) aLambdaS5S0600000_7.l2).element = C0DZH.LJII((JsonReader) aLambdaS5S0600000_7.l4);
                            break;
                        }
                }
            }
            ((JsonReader) aLambdaS5S0600000_7.l4).skipValue();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS5S0600000_7 r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S0600000_7.invoke$0(kotlin.jvm.internal.ALambdaS5S0600000_7):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0600000_7(SchemaUltimateBuyActionHandler schemaUltimateBuyActionHandler, ActionContext actionContext, SlcCommonAction slcCommonAction, C336420D0r c336420D0r, ActionUIContext actionUIContext, ExecuteContext executeContext, int i) {
        super(0);
        this.$t = i;
        this.l5 = schemaUltimateBuyActionHandler;
        this.l1 = actionContext;
        this.l0 = slcCommonAction;
        this.l2 = c336420D0r;
        this.l3 = actionUIContext;
        this.l4 = executeContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS5S0600000_7(JsonReader jsonReader, JsonReader jsonReader2, Ref.ObjectRef<JsonObject> objectRef, PackTypeAdapterHelper packTypeAdapterHelper, Ref.ObjectRef<JsonObject> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<ConfigModel> objectRef4) {
        super(0);
        this.$t = objectRef4;
        this.l4 = jsonReader;
        this.l1 = jsonReader2;
        this.l5 = objectRef;
        this.l3 = packTypeAdapterHelper;
        this.l2 = objectRef2;
        this.l0 = objectRef3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S0600000_7(C0D0G c0d0g, AnchorV4VM anchorV4VM, BuyMeta buyMeta, C0D0C c0d0c, IChainMonitor iChainMonitor, IOrderSchema iOrderSchema, int i) {
        super(0);
        this.$t = i;
        this.l4 = c0d0g;
        this.l0 = anchorV4VM;
        this.l1 = buyMeta;
        this.l2 = c0d0c;
        this.l3 = iChainMonitor;
        this.l5 = iOrderSchema;
    }
}
